# Shikhar — Week 5 Interview Prep Notes
### Concurrency + Kafka Advanced + Records/Testing + Binary Search Family + System Design Refresh
**Days 29–35 | Target: 22-25 LPA | Delhi NCR**

---

## 🧵 JAVA CONCURRENCY

### ExecutorService — Pool Types & the Production Gap
```java
Executors.newFixedThreadPool(10)     // predictable, but UNBOUNDED internal queue (LinkedBlockingQueue)
Executors.newCachedThreadPool()       // unbounded thread growth — OOM risk under sustained load
Executors.newSingleThreadExecutor()   // sequential, off calling thread — ALSO unbounded queue
Executors.newScheduledThreadPool(n)   // recurring/delayed tasks — ALSO unbounded queue

// PRODUCTION FIX — none of the Executors.newX() factories solve unbounded queueing.
// Need a custom ThreadPoolExecutor with a BOUNDED queue + rejection policy:
new ThreadPoolExecutor(10, 20, 60L, TimeUnit.SECONDS,
    new ArrayBlockingQueue<>(200),              // bounded — prevents OOM
    new ThreadPoolExecutor.CallerRunsPolicy());  // backpressure when full
```

### CompletableFuture
```java
CompletableFuture.supplyAsync(() -> callApi(), dedicatedExecutor)  // NOT shared ForkJoinPool for I/O
    .orTimeout(3, TimeUnit.SECONDS)      // REQUIRED — no timeout = future hangs forever, no exception
    .exceptionally(ex -> fallback());     // only fires on actual exception — hang ≠ exception
```
- `.handle()` — sees both success/failure, always runs.
- `.exceptionally()` — recovery, failure path only.
- `.whenComplete()` — observe only (logging), doesn't change downstream result.
- **Why not parallel streams for I/O**: shares `ForkJoinPool.commonPool()` (CPU-bound sizing);
  blocked I/O threads starve unrelated parallel work elsewhere in the app. Use dedicated
  `ExecutorService` + `CompletableFuture` for I/O-bound parallel calls instead.

### synchronized vs ReentrantLock
| | synchronized | ReentrantLock |
|---|---|---|
| Release | Automatic (even on exception) | Manual — MUST unlock in `finally` |
| Timeout | No | `tryLock(timeout)` — fail-fast/fallback instead of blocking forever |
| Interruptible | No | `lockInterruptibly()` |
| Fairness | No guarantee | `new ReentrantLock(true)` → **FIFO**, longest-waiting thread first (NOT random) |
| Multiple wait conditions | One implicit wait/notify | Multiple `Condition` objects via `newCondition()` |

Concrete example to have ready: rate-limiter/connection-pool checkout using `tryLock(timeout)` to
fail fast instead of hanging; or a bounded queue needing separate "not full"/"not empty" `Condition`s.

### volatile
- Guarantees **visibility** only, NOT atomicity. `volatile int count; count++;` is still a race
  (read-modify-write = 3 steps). Use `AtomicInteger` for compound/atomic operations.

### Deadlocks — Coffman Conditions (all 4 required simultaneously)
```
1. Mutual Exclusion — resource held by only one thread at a time
2. Hold and Wait     — thread holds one resource while waiting for another
3. No Preemption     — resource can't be forcibly taken, must be voluntarily released
4. Circular Wait     — Thread A holds R1 waits for R2; Thread B holds R2 waits for R1 (cycle)
```
**Primary prevention (textbook expected answer): consistent lock ordering** — e.g. bank transfer
A→B and B→A both acquire the lower account ID's lock first, always — eliminates circular wait
structurally. `tryLock(timeout)` is a valid secondary safety net, not the primary answer.

### ConcurrentHashMap
```
Java 8+: reads near lock-free (volatile reads); writes = fine-grained PER-BUCKET locking
         (synchronized on first node of that bin) — NOT a whole-map lock.
Beats Collections.synchronizedMap() which serializes EVERY call (read+write) on one global lock.
```
**Trap**: individual ops are thread-safe, but compound check-then-act across TWO calls is still a
race (`if(!map.containsKey(k)) map.put(k,v)`). Fix: `putIfAbsent()`, `compute()`, `merge()` — single
atomic operations.

---

## 📨 KAFKA — WEEK 5 ADDITIONS

### Partition Assignment Strategies
| Assignor | Behavior |
|---|---|
| Range (default, older) | Contiguous ranges per topic — can unbalance across multiple topics |
| RoundRobin | Even spread, but ALL partitions reassigned every rebalance (expensive) |
| Sticky | Balanced, minimizes movement vs RoundRobin |
| **CooperativeSticky** (modern default) | Incremental rebalance — only affected partitions pause, not whole group |

```properties
partition.assignment.strategy=org.apache.kafka.clients.consumer.CooperativeStickyAssignor
```

### Log Compaction
```
Normal topic: time-based retention, deletes after N days — for events
Compacted topic: retains only LATEST value per KEY, forever — for "current state" (KTable-style)
Tombstone: publish key with NULL value → deletes that key after retention period
Compaction runs periodically in background — not instant/continuous.
```

### Consumer Lag
```
Lag = latest partition offset − consumer's last committed offset
Monitor via: kafka-consumer-groups.sh --describe, JMX → Prometheus/Instana, records-lag-max metric
Debug checklist: processing time vs production rate → under-provisioned consumers →
                 frequent rebalances → slow downstream dependency
```

### MirrorMaker 2 / Multi-Cluster
- Kafka Connect-based; copies topics/offsets/ACLs across clusters. Async replication → real RPO
  risk on failover (some messages may not have replicated yet). Usually platform-team owned, not
  application-team — be honest about scope if asked.

### Transactions / Exactly-Once (recap from Week 4, reinforced)
- Idempotent PRODUCER (PID + sequence number) solves duplicate writes on **retries** only —
  producer↔broker problem.
- Kafka TRANSACTIONS make consumer-offset-commit + produce-to-next-topic atomic — but only within
  Kafka; **never covers external side effects** (payment API, email) — use Outbox pattern for that.

### Idempotent Consumer Pattern (Day 34 — the practical default for most real flows)
```java
@Transactional  // check-and-mark MUST be in the same transaction as the business write
public void processOrder(OrderEvent event) {
    if (processedEventRepository.existsById(event.getEventId())) return; // safe no-op
    orderRepository.save(new Order(event));
    processedEventRepository.save(new ProcessedEvent(event.getEventId()));
}
// Add a UNIQUE DB CONSTRAINT on event_id as a hard backstop against race windows.
```
- Idempotent producer (retries) vs idempotent consumer (redelivery from ANY cause — crash before
  ack, rebalance replay, etc.) solve **different** problems — need both, not either/or.

### Manual Ack
```properties
spring.kafka.listener.ack-mode=manual
```
Auto-commit can advance the offset before processing finishes → crash = message lost forever.
Manual ack (`ack.acknowledge()` after successful processing) trades this for at-least-once +
possible duplicate — which is exactly why it pairs with idempotent consumer logic.

---

## 📦 RECORDS / PATTERN MATCHING — PRACTICAL USE

```java
public record OrderKey(String region, String productId) {}   // safe HashMap key — no manual equals/hashCode bugs
public record ValidationResult(boolean valid, List<String> errors) {}  // clean multi-value return

public record EmployeeDTO(String name, double salary) {
    public EmployeeDTO {  // compact constructor — validation/normalization
        if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative");
        name = name.trim();
    }
}
```
**Record-as-key, the specific bug it prevents**: mutable key objects can have a field (used in
hashCode) changed AFTER insertion — the map looks in the wrong bucket on lookup, entry becomes
unreachable (not deleted, just lost). Records are immutable → structurally impossible.

**Sealed + exhaustive switch — the real payoff is compiler-enforced exhaustiveness**, not shorter
code: adding a new sealed subtype breaks the build everywhere that switch isn't updated.

**Migration recommendation (if asked "convert all DTOs to records now?")**:
- JPA `@Entity` CANNOT be a record (needs mutable no-arg constructor + setters for the ORM).
- Prefer opportunistic migration (new DTOs as records, convert existing ones when already
  touching that file) over a dedicated mid-project mass-conversion sprint.
- Check for custom equals/hashCode logic on existing DTOs before converting — records auto-generate
  based on ALL fields, which can silently change behavior.

---

## 🧪 SPRING BOOT TESTING

| Annotation | Loads | Use for |
|---|---|---|
| `@Mock` (pure Mockito) | Nothing — no Spring context | Pure unit test, single class logic, fastest |
| `@WebMvcTest` | Web layer only (controllers, filters, advice) | HTTP/JSON contract, error handling shape |
| `@DataJpaTest` | JPA/repository layer only | Actual query behavior |
| `@SpringBootTest` | Full context | End-to-end wiring verification, slowest |

`@Mock` = no Spring involved at all. `@MockBean` = Spring context loads, but THIS bean is swapped
for a mock — everything else wires normally.

**Testcontainers over H2**: H2 ≠ Postgres/DB2 — different SQL dialect, indexing, constraint
behavior. A query passing on H2 can fail or behave differently on real DB2 in production.
Testcontainers runs the actual DB engine in Docker for the test.

**`@EmbeddedKafka`**: Kafka consumption is async — never assert immediately after `send()`.
Use `await().atMost(...).untilAsserted(...)` (Awaitility) or `CountDownLatch`. Skipping this is
a common source of flaky CI-only test failures.

---

## 💻 DSA — BINARY SEARCH FAMILY (Week 5)

### Rotated Sorted Array (no duplicates)
```
At any mid: one half is ALWAYS fully sorted. Check nums[l] <= nums[mid] → left sorted;
check if target falls in that range → search there, else the other half.
```

### Rotated Sorted Array II (WITH duplicates)
```
Ambiguous case: nums[l] == nums[mid] == nums[r] → can't tell which half is sorted.
Fix: l++; r--; continue;  (shrink both ends by one, re-check)
Worst case degrades to O(n) — e.g. all-equal array. STATE THIS PROACTIVELY.
```

### Find Minimum in Rotated Sorted Array
```
if nums[mid] > nums[r] → min is in right half → l = mid+1
else → min is at mid or left half → r = mid (NOT mid-1, mid could BE the answer)
```

### Binary Search on Answer Space (Koko Eating Bananas, Capacity to Ship, Split Array)
**Same pattern, 3 problems — always state before coding:**
1. **Search range** (l = a valid lower bound e.g. 1 or max single element; r = a valid upper bound
   e.g. max pile or sum of all elements).
2. **Monotonic relationship** — as the candidate answer increases, does the "cost" (hours/days/
   subarray count) increase or decrease? This monotonicity is WHY binary search is valid here.

```java
// Generic shape for all 3:
while (l <= r) {
    int mid = l + (r - l) / 2;
    if (feasible(mid)) { ans = mid; r = mid - 1; }   // try to do better
    else { l = mid + 1; }
}
```
**Recurring bug type to watch**: feasibility-check off-by-one — always check `if (curr + next > mid)`
BEFORE adding, not `if (curr > mid)` after. Trace a small example by hand before declaring done.

**Complexity pattern**: `O(n log(range))` across all three variants.

---

## 🏗️ SYSTEM DESIGN — RETENTION CHECK NOTES

### Rate Limiter — 4 named algorithms (say the NAME first, then mechanic)
1. **Fixed Window Counter** — reset counter every fixed interval. Issue: boundary burst (2x traffic
   at window edge).
2. **Sliding Window Log** — store timestamp of every request, count in trailing window. Issue:
   memory/storage heavy at scale.
3. **Sliding Window Counter** — bucket into small fixed sub-windows, sum recent buckets. Cheaper
   approximation of sliding window without storing every timestamp.
4. **Token Bucket** — bucket refills at fixed rate, request consumes a token, empty bucket = reject.
   Most commonly used in practice.

**Distributed setup — lead with the standard answer first**: centralized store (Redis) holding
token count, atomic decrement (Lua script / INCR-DECR with TTL) so all instances check one shared
counter. Regional-partition-with-async-sync is a valid advanced extension — mention AFTER the
standard answer, not instead of it.

### Notification System — gaps to close before next mock
- **Always open with clarifying questions** (channels, guaranteed vs best-effort delivery, scale,
  priority tiers) — skipping this costs points even with a good architecture.
- Missing components to add: **user preference table** (opt-in/out per channel, quiet hours),
  **template store** (not ad-hoc message construction).
- **Provider-down / rate-limited handling — connect to material already known**:
  - **Circuit breaker** around each channel provider call (SMS/email gateway) — stop hammering a
    failing provider, retry via HALF-OPEN.
  - **Retry topic + DLT pattern** — backoff retries, then dead-letter topic after exhaustion
    instead of silent drop or infinite retry.
  - Idempotent check against notification-status DB before send — prevents double-send on retry.
- **Practice explicitly connecting cross-week concepts** (circuit breaker from Day 22, DLT from
  Day 26) into system design answers — this is what separates a good design from a senior-level one.

---

## 🔁 STATUS TRACKER UPDATE

| Item | Status |
|---|---|
| Circuit breaker, liveness/readiness, parallel streams I/O, Spring profiles (Week 4 repeats) | ✅ Held clean all of Week 5 |
| Kafka transaction scope / idempotent producer mechanism (Day 28 fresh) | ✅ Resolved Day 29 |
| ReentrantLock fairness (was backwards) | ✅ Resolved Day 30/31 |
| Deadlock — lock ordering as PRIMARY answer (was leading with tryLock) | ✅ Resolved Day 31 |
| ConcurrentHashMap compound-op race (was answering performance instead) | ✅ Resolved Day 31/32 |
| Binary-search-on-answer monotonicity — stating it BEFORE code | ✅ Finally automatic by Day 34 |
| DSA off-by-one / operator-precedence bugs (4 occurrences across Days 29-33) | ✅ Self-corrected without prompting by Day 34 |
| Idempotent producer vs consumer — definition wording | ✅ Resolved Day 35 |
| System design — named algorithm vocabulary | 🆕 New focus area — practice before next mock |
| System design — cross-topic linking (circuit breaker/DLT into design answers) | 🆕 New focus area |

**Overall Week 5 pattern**: strong self-correction trend — several bugs/gaps that needed 2 passes
in Weeks 3-4 landed clean on first correction by end of Week 5. DSA mechanical bugs (typos,
off-by-ones) were never conceptual issues — and stopped recurring once "trace before declaring
done" became habit. System design is the one area now needing dedicated reinforcement — strong
structural memory, weak on vocabulary precision and cross-topic linking.

---

*Generated after Day 35 | Week 5: Days 29-35*
*Mock scores: R1 5.5/10 → R2 7.6/10 → R3 8.5/10 → Day 27 compressed mock 6.9/10 (technical gaps, not HR)*
*Next update: Day 42 (Week 6 complete)*
