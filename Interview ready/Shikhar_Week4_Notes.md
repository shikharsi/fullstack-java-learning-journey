# Shikhar — Week 4 Interview Prep Notes
### Advanced Java + Spring Boot + Kafka + System Reliability + DSA (Intervals/Heaps)
**Days 22–28 | Target: 22-25 LPA | Delhi NCR**

---

## ☕ JAVA CORE — GC, STRING POOL, JAVA 8→17

### Garbage Collection
```
Young Gen (Eden + S0/S1) → short-lived objects → Minor GC (fast, frequent, sub-ms)
Old Gen (Tenured)        → long-lived objects  → Full/Major GC (stop-the-world, longer pauses)

Full GC does NOT clear everything indiscriminately — it cleans Old Gen's actual garbage.
Danger isn't "aggressiveness" — it's PAUSE DURATION (app freezes during stop-the-world).

G1GC = default since Java 9 (Java 8 default = Parallel GC).
Region-based, targets a configurable pause-time goal (-XX:MaxGCPauseMillis).
```
**Only claim the GC/memory-pressure line about your migration if the old code actually
pulled larger result sets into the app layer before the fix — don't state it if unverified.**

### String Pool
```java
String s1 = "abc";            // pool (compile-time literal)
String s2 = "abc";             // s1 == s2 → true
String s3 = new String("abc"); // heap, NOT pool → s1 == s3 → false
s3.intern();                   // forces into pool

// Runtime-created strings (Scanner input, request bodies, concatenation, toString())
// are NOT auto-interned, even if content matches a pooled literal.
```
Immutability reasons: pool safety, hashcode caching (HashMap keys), security (paths/class names).

### Java 8 → 17 — Interview Essentials
| Feature | Since | Why it matters |
|---|---|---|
| `var` | 10 | Compile-time typed, readability only |
| Records | 14/16 | Immutable data carrier, kills POJO boilerplate |
| Sealed classes | 17 | Restrict hierarchy → exhaustive `switch`, compiler-checked |
| Pattern matching `instanceof` | 16 | No manual cast |
| Text blocks | 15 | Multi-line strings |
| Switch expressions | 14 | `->` syntax, returns a value |

**Migration line (LTS framing):** "Java 17 LTS = long-term security patches + newer JVM/G1GC
defaults, not just syntax sugar. Also unlocked records/pattern matching, reducing DTO boilerplate."

---

## 🌐 SPRING BOOT — EXCEPTION HANDLING

```java
@RestControllerAdvice   // = @ControllerAdvice + @ResponseBody auto-applied
public class GlobalExceptionHandler {
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(EmployeeNotFoundException ex) { ... }

    @ExceptionHandler(MethodArgumentNotValidException.class)  // @Valid failures
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) { ... }
}
```
- Most-specific handler wins (subclass over `Exception.class` catch-all).
- **Local `@ExceptionHandler` inside a specific `@RestController` wins over global `@ControllerAdvice`**
  for that controller only — lets one team customize without touching the shared pattern.

**`@Valid` failure — full sequence (memorize exact class name):**
> Request → validation runs BEFORE controller body executes → throws
> `MethodArgumentNotValidException` → caught by `@ExceptionHandler` in `@RestControllerAdvice`
> → extract field errors from `BindingResult` → build `ErrorResponse` → returned as JSON
> (auto via `@RestControllerAdvice`), 400 status.

---

## 🔐 SPRING SECURITY — FILTER CHAIN

```
Request → DispatcherServlet → Security Filter Chain:
  1. SecurityContextPersistenceFilter
  2. Custom JwtAuthenticationFilter (extends OncePerRequestFilter — runs exactly once/request)
  3. ExceptionTranslationFilter (catches Auth/AccessDenied exceptions → 401/403)
  4. FilterSecurityInterceptor (final authorization check)
→ Controller (only if authorized)
```
**Invalid JWT walkthrough (don't confuse with client-side token refresh — that's outside this chain):**
> JwtAuthenticationFilter validates signature/expiry. If invalid → SecurityContext NOT set,
> but `chain.doFilter()` still called (not rejected here) → reaches FilterSecurityInterceptor →
> throws AuthenticationException → ExceptionTranslationFilter converts to 401.

```java
.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
// JWT carries identity → no server-side session → horizontally scalable across OpenShift pods
```
**`@PreAuthorize` not enforced — debug checklist:**
1. Self-invocation — calling an `@PreAuthorize` method from another method in the SAME class
   bypasses the AOP proxy entirely (proxies only intercept external calls).
2. Check `@EnableMethodSecurity` is present on config.

---

## 📨 KAFKA — WEEK 4 ADDITIONS

### Producer Configs (Day 24)
```properties
acks=all                    # leader + all ISRs ack — strongest durability
enable.idempotence=true     # PID + per-partition sequence numbers — dedupes producer retries
retries=3
max.in.flight.requests.per.connection=5   # safe up to 5 with idempotence, else reordering risk
```
`acks=all` + `enable.idempotence=true` → effectively-once producer-side delivery.

### Topic Design / Partitioning (Day 25)
```
producer.send(topic, key=orderId, value=orderData)
partition = hash(key) % numPartitions
Same key → same partition → guarantees ORDER for that key's events (e.g. order state transitions)
key=null → round robin → better distribution, NO ordering guarantee
```
Partitions ≥ max concurrent consumers you'll ever want (1 partition = 1 consumer/group at a time).

### Consumer Group Rebalancing (Day 23)
```
Triggers: new consumer joins / leaves / crashes / partition count changes
During rebalance: ALL consumers pause, partitions reassigned, then resume
Common cause: processing exceeds max.poll.interval.ms → looks "dead" → unwanted rebalance
Fix: tune max.poll.interval.ms, reduce max.poll.records, or group.instance.id (static membership)
```
Debug checklist: check logs for reason → processing time vs max.poll.interval.ms → restarts/deploys
→ partition count change → network/heartbeat issues.

### DLT / Retry Topics (Day 26)
```java
@RetryableTopic(attempts = "3", backoff = @Backoff(delay = 1000, multiplier = 2), dltTopicSuffix = "-dlt")
@KafkaListener(topics = "orders")
public void processOrder(OrderEvent event) { ... }

@DltHandler
public void handleDlt(OrderEvent event, @Header(KafkaHeaders.EXCEPTION_MESSAGE) String err) { ... }
```
Without DLT, one poison message blocks the whole partition (Kafka guarantees in-order processing
per partition). DLT lets you ack-and-move-on while preserving the failed message for review.

### Schema Evolution / Avro (Day 27)
| Mode | Rule |
|---|---|
| Backward | New schema reads old data |
| Forward | Old schema reads new data |
| Full | Both directions |

Safe: add field WITH a default value. Breaking: rename field, change type, remove field.
Same additive-only discipline applies to REST DTOs/error-response contracts during rollout.

### Transactions / Exactly-Once (Day 28)
```java
spring.kafka.producer.transaction-id-prefix=order-tx-
spring.kafka.consumer.isolation.level=read_committed

@Transactional("kafkaTransactionManager")
public void processAndForward(ConsumerRecord<String,String> record) {
    kafkaTemplate.send("enriched-orders", process(record.value()));
    // consumer offset commit + produce = ONE atomic transaction
}
```
- Idempotence alone ≠ exactly-once. It only stops duplicate producer retries; it does NOT make
  "commit consumer offset" + "produce to next topic" atomic together — transactions close that gap.
- `read_committed` consumers never see aborted/in-flight transactional messages.
- **Kafka transactions only span Kafka operations.** External side effects (payment API calls,
  emails) are NOT covered — a crash mid-flow can still leave an external call unprotected.
  Use the **Outbox pattern** for external-system atomicity, not Kafka transactions.
- Trade-off: transactions add latency (coordination overhead). Use for consistency-critical flows
  (financial/incentive calc); at-least-once + idempotent-consumer check (dedupe by event ID) is
  often the better trade-off for loss-tolerant flows (logs, metrics, notifications).

---

## 📊 ACTUATOR + MONITORING (Day 26)

```properties
management.endpoints.web.exposure.include=health,metrics,info,prometheus
```
```
/actuator/health     → UP/DOWN, custom HealthIndicators
/actuator/prometheus → scraped by Instana/Prometheus → JVM heap, GC pauses, p95/p99 latency
```
**Liveness vs Readiness — locked in after repeat correction, know this cold:**
| | Liveness | Readiness |
|---|---|---|
| Answers | Is the app alive? | Is it ready for traffic NOW? |
| Failure action | Kubernetes **kills + restarts** pod | Pod **removed from traffic**, no restart |
| Independent? | Yes — a pod can be alive but not-ready (e.g. cache warming) simultaneously |

**Critical rule:** never put downstream dependency checks on the LIVENESS probe — only readiness.
A slow (not down) downstream dependency with no timeout on the health check will hang past the
probe's timeout and cause Kubernetes to kill a perfectly healthy pod (restart storm). Fix: add a
bounded timeout to the health check call itself, and keep dependency checks on readiness only.

**Health UP but pods still restarting → liveness probe likely checking something it shouldn't**
(e.g. a downstream dependency) — liveness should only check the app's own process responsiveness.

---

## ⚙️ SPRING CONFIG MANAGEMENT (Day 27)

```java
@Component
@ConfigurationProperties(prefix = "app.kafka")
public class KafkaProperties { private String bootstrapServers; ... }
// Type-safe, grouped, validated as one unit — beats scattered @Value("${...}")
```
- `application.yml` = shared BASE config across all environments.
- `application-{profile}.yml` (dev/prod) = environment-specific OVERRIDES (DB URL, log level).
- Precedence: command-line args > env vars > `application-{profile}.yml` > `application.yml`.
- Secrets: never hardcoded — `${DB_PASSWORD}` from env var, sourced from OpenShift Secrets
  (note: base64-encoded, not encrypted at rest by default — needs vault/extra config for real security).
- **Debugging a Secret that "isn't loading":** don't stop at checking the Secret exists — exec into
  the running pod and confirm the env var actually resolves (`oc rsh <pod> -- printenv VAR`).
  Common real gap: Secret exists in OpenShift but was never wired into the Deployment's env section.

---

## 💻 DSA — WEEK 4 (Interval + Heap Family)

| Problem | Technique | Key Insight |
|---|---|---|
| Merge Intervals | Sort by start, merge if `curr.start <= last.end` | Touching intervals (`[1,4]`,`[4,5]`) DO overlap — use `<=` |
| Insert Interval | 3-phase linear scan (before / overlap-merge / after) | Already sorted → no need to re-sort, O(n) |
| Non-overlapping Intervals | Sort by END, greedy keep-earliest-finisher | Same principle as classic Activity Selection |
| Meeting Rooms II | Sort by start, min-heap of end times | Heap size = peak concurrent overlap |
| Interval List Intersections | Two-pointer on two pre-sorted lists | `start=max(...)`, `end=min(...)`, advance pointer with smaller end |
| Employee Free Time | k-way merge via min-heap (or flatten+sort+merge+find-gaps) | O(n log k) with heap vs O(n log n) flatten — mention both |
| Merge k Sorted Lists | Min-heap of list heads, poll+push next | O(N log k), same k-way merge family as Employee Free Time |

All core interval/heap patterns for DSA are now covered and tested clean.

---

## 🔁 RECURRING WEAK AREAS — STATUS TRACKER

| Item | First flagged | Status |
|---|---|---|
| `Collectors.maxBy` + `Comparator.comparingDouble` syntax | Week 1/2 | ✅ Resolved (Day 22) |
| `@SpringBootApplication` breakdown | Week 1 | ✅ Solid |
| Circuit breaker full state diagram (incl. HALF-OPEN→OPEN) | Day 22, repeated Day 27 | ✅ Resolved (Day 28) |
| Liveness vs Readiness (independent, correct consequences) | Day 26, repeated Day 27 | ✅ Resolved (Day 28) |
| Parallel streams + I/O starvation (ForkJoinPool, not "heap pool") | Day 27 | ✅ Resolved (Day 28) |
| `application.yml` vs profile-specific config | Day 27 (badly wrong) | ✅ Resolved (Day 28) |
| Kafka transactions ≠ covering external side effects | Day 28 | 🆕 New correction — re-drill Day 29 warm-up |
| Idempotent producer mechanism (PID+sequence, not "transaction id") | Day 28 | 🆕 New correction — re-drill Day 29 warm-up |

**Pattern to watch going forward:** several corrections needed 2 passes before sticking (circuit
breaker, liveness/readiness). Build in a "re-check after 2 days" habit for any new correction,
not just same-day repetition.

---

*Generated after Day 28 | Week 4: Days 22-28*
*Mock scores through Week 3: R1 5.5/10 → R2 7.6/10 → R3 8.5/10*
*Next update: Day 35 (Week 5 complete)*
