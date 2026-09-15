# Shikhar — Week 3 Interview Prep Notes
### Threads + Caching + Testing + System Design + DSA + HR
**Days 15–21 | Target: 22-25 LPA | Delhi NCR**

---

## ☕ JAVA CORE — THREADS & CONCURRENCY

### Thread Lifecycle
```
NEW → RUNNABLE → BLOCKED/WAITING/TIMED_WAITING → RUNNABLE → TERMINATED
```

### Creating Threads — 3 Ways
```java
// Way 1: Extend Thread (avoid — limits inheritance)
class MyThread extends Thread {
    public void run() { System.out.println("Running"); }
}

// Way 2: Runnable (preferred for simple tasks)
Runnable task = () -> System.out.println("Running");
new Thread(task).start();

// Way 3: ExecutorService (production standard)
ExecutorService executor = Executors.newFixedThreadPool(5);
executor.submit(() -> System.out.println("Running"));
executor.shutdown();
```

### synchronized vs ReentrantLock
```java
// synchronized — simple, automatic release
public synchronized void increment() { count++; }

// ReentrantLock — manual, more control
private final ReentrantLock lock = new ReentrantLock();
public void increment() {
    lock.lock();
    try { count++; }
    finally { lock.unlock(); } // ALWAYS in finally
}
// ReentrantLock advantages: tryLock(timeout), fairness mode, interruptible
```

### volatile vs AtomicInteger
```java
// volatile — visibility only
// Ensures write by one thread is immediately visible to others
// Does NOT guarantee atomicity
private volatile boolean flag = false; // ✅ safe — single write
private volatile int count = 0;
count++; // ❌ NOT safe — 3 operations (read, increment, write)

// AtomicInteger — visibility + atomicity
// Uses CAS (Compare-And-Swap) — single atomic operation
AtomicInteger count = new AtomicInteger(0);
count.incrementAndGet();  // ✅ atomic — thread safe
count.compareAndSet(expected, newValue); // CAS operation

// Rule: volatile for flags/references, Atomic for counters
```

### Deadlock — Prevention
```java
// Deadlock: Thread A holds lock1 wants lock2,
//           Thread B holds lock2 wants lock1

// Prevention: tryLock with timeout
if (lock1.tryLock(1, TimeUnit.SECONDS)) {
    try {
        if (lock2.tryLock(1, TimeUnit.SECONDS)) {
            try { /* do work */ }
            finally { lock2.unlock(); }
        }
    } finally { lock1.unlock(); }
}
// Other prevention: always acquire locks in same order
```

### ExecutorService — Production Pattern
```java
ExecutorService executor = Executors.newFixedThreadPool(10);

Future<String> future = executor.submit(() -> fetchDataFromAPI());
String result = future.get(5, TimeUnit.SECONDS); // blocks, timeout after 5s

executor.shutdown();
executor.awaitTermination(60, TimeUnit.SECONDS);

// Pool types:
Executors.newFixedThreadPool(n)      // fixed threads
Executors.newCachedThreadPool()      // grows/shrinks dynamically
Executors.newSingleThreadExecutor()  // single thread, ordered execution
Executors.newScheduledThreadPool(n)  // scheduled/periodic tasks
```

### CompletableFuture — Most Asked Senior Level
```java
// Sequential async chain
CompletableFuture.supplyAsync(() -> userRepo.findById(1L))
    .thenApply(user -> enrichWithDetails(user))
    .thenApply(user -> addPermissions(user))
    .exceptionally(ex -> { log.error("Failed", ex); return null; });

// Parallel execution — IBM dashboard pattern
CompletableFuture<User> users = CompletableFuture.supplyAsync(() -> fetchUsers());
CompletableFuture<List<Role>> roles = CompletableFuture.supplyAsync(() -> fetchRoles());

CompletableFuture.allOf(users, roles)
    .thenRun(() -> process(users.join(), roles.join()));

// IBM context: used for loading user details + territory + permissions
// simultaneously → reduced dashboard load time significantly
```

---

## 💾 CACHING — COMPLETE PICTURE

### Spring Cache Annotations
```java
@SpringBootApplication
@EnableCaching // MUST add this
public class Application { }

@Cacheable(value = "employees", key = "#deptId")
// Only executes on cache MISS, returns cached on HIT
public List<Employee> findByDepartment(Long deptId) { ... }

@CacheEvict(value = "employees", key = "#employee.departmentId")
// Removes from cache — use on update/delete
public Employee updateEmployee(Employee employee) { ... }

@CachePut(value = "employees", key = "#result.id")
// Always executes AND updates cache — use on create
public Employee createEmployee(Employee employee) { ... }
```

| Annotation | Executes Method? | Updates Cache? | Use Case |
|---|---|---|---|
| `@Cacheable` | Only on miss | On miss | Read |
| `@CacheEvict` | Always | Removes | Delete/Update |
| `@CachePut` | Always | Always | Create/Update |

### Redis Data Structures
```java
// String — simple key-value
redis.setex("user:" + id, 3600, serialize(user)); // with TTL

// Hash — object fields (efficient partial updates)
redis.hset("user:123", "name", "Shikhar");
redis.hget("user:123", "name");

// Sorted Set — leaderboard, rate limiting
redis.zadd("leaderboard", 1500.0, "shikhar");
redis.zrange("leaderboard", 0, 9); // top 10

// List — notification feed, activity stream
redis.lpush("feed:123", "New order");
redis.lrange("feed:123", 0, 9);
```

### Cache Eviction Policies
| Policy | Behavior | Use Case |
|---|---|---|
| `allkeys-lru` | Evict least recently used | General caching |
| `volatile-lru` | LRU but only TTL keys | Mixed cache/persistent |
| `allkeys-lfu` | Evict least frequently used | Frequency-based |
| `noeviction` | Return error when full | Can't afford data loss |

### Redis Sentinel vs Cluster
| | Sentinel | Cluster |
|---|---|---|
| Purpose | HA for single dataset | HA + horizontal scaling |
| Data | One master + replicas | Sharded across masters |
| Slots | N/A | 16384 hash slots |
| Use when | Data fits one machine | Need to scale beyond one machine |

### Cache-Aside Pattern
```java
public User getUser(Long id) {
    String cached = redis.get("user:" + id);
    if (cached != null) return deserialize(cached);  // cache HIT
    User user = userRepo.findById(id).orElseThrow(); // cache MISS
    redis.setex("user:" + id, 3600, serialize(user)); // populate
    return user;
}
public void updateUser(User u) {
    userRepo.save(u);
    redis.del("user:" + u.getId()); // evict — next read repopulates
}
// IBM: 1 hour TTL for user/territory hierarchy
// Explicit evict on territory change
```

---

## 🧪 TESTING STRATEGY

### Testing Pyramid
```
      E2E (few, slow)     ← Selenium/Cypress — daily regression
     Integration (some)   ← @SpringBootTest — critical flows
    Unit Tests (many)     ← JUnit + Mockito — all service logic
```

### @Mock vs @InjectMocks — CRITICAL
```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock UserRepository userRepo;     // FAKE dependency
    @Mock EmailService emailService;   // FAKE dependency
    @InjectMocks UserService service;  // REAL class under test
    // Spring injects mocks into service automatically
}
// RULE: @InjectMocks = class you're testing
//       @Mock = everything it depends on
// NEVER @Mock the class you're testing
```

### Unit Test Pattern
```java
@Test
void shouldCreateUserSuccessfully() {
    // Arrange
    UserRequest request = new UserRequest("Shikhar", "shikhar@ibm.com");
    User savedUser = new User(1L, "Shikhar", "shikhar@ibm.com");
    when(userRepo.save(any(User.class))).thenReturn(savedUser);

    // Act
    User result = service.createUser(request);

    // Assert
    assertNotNull(result);
    assertEquals(1L, result.getId());
    assertEquals("Shikhar", result.getName()); // must match setup data
    verify(userRepo, times(1)).save(any(User.class));
}
```

### @SpringBootTest vs @WebMvcTest vs @DataJpaTest
```java
// @SpringBootTest — full context, slow, integration tests
// Use for: testing complete flow end-to-end
@SpringBootTest
@Transactional // auto-rollback after each test
class PaymentIntegrationTest { }

// @WebMvcTest — web layer only, fast, no DB
// Use for: controller request/response testing
@WebMvcTest(UserController.class)
class UserControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean UserService service; // mock service layer
}

// @DataJpaTest — JPA layer only, H2 in-memory DB
// Use for: repository query testing
@DataJpaTest
class UserRepositoryTest {
    @Autowired UserRepository repo;
    @Autowired TestEntityManager em;
}
```

### Kafka Testing
```java
// Unit test — mock KafkaTemplate
@Mock KafkaTemplate<String, OrderEvent> kafkaTemplate;
verify(kafkaTemplate, times(1)).send(eq("order-created"), any(OrderEvent.class));

// Integration test — embedded Kafka
@SpringBootTest
@EmbeddedKafka(partitions = 1, topics = {"order-created"})
class OrderIntegrationTest {
    // Real Kafka broker in memory for testing
}
```

---

## 🅰️ ANGULAR — SIGNALS + NGRX

### Signals (Angular 16+) — IBM Migration Context
```typescript
// signal() — writable, you control it
const price = signal(100);
price.set(150);              // replace
price.update(p => p + 10);  // update based on current

// computed() — read-only, auto-updates from dependencies
const total = computed(() => price() * quantity());
// Never call total.set() — it derives itself

// effect() — side effects when signals change
effect(() => console.log('Price changed:', price()));

// Service with signals
@Injectable({ providedIn: 'root' })
export class UserStore {
    private userSignal = signal<User>(null);
    user = this.userSignal.asReadonly();
    setUser(user: User) { this.userSignal.set(user); }
}
```

**Why Signals over BehaviorSubject:**
> "Signals are synchronous and fine-grained — only components that depend on changed signal re-render. No subscription management, no takeUntil boilerplate, no memory leaks. IBM is migrating new features to Signals for cleaner code and better performance."

### ViewEncapsulation
| Mode | Behavior | Use Case |
|---|---|---|
| `Emulated` (default) | Angular scopes CSS with unique attributes | Most cases |
| `None` | Styles apply globally | Shared UI libraries |
| `ShadowDom` | Browser native isolation | True web components |

### Angular Pipes
```typescript
// Built-in
{{ price | currency:'INR' }}
{{ date | date:'dd/MM/yyyy' }}
{{ name | uppercase }}
{{ observable$ | async }}  // auto subscribe/unsubscribe

// Custom pipe
@Pipe({ name: 'truncate' })
export class TruncatePipe implements PipeTransform {
    transform(value: string, limit: number = 50): string {
        return value?.length > limit ? value.substring(0, limit) + '...' : value;
    }
}
```

---

## 🏗️ SYSTEM DESIGN — TWITTER FEED

### Core Problem: Fan-out
```
Write: User posts tweet
Read: User loads timeline (tweets from people they follow)

Challenge: Read-heavy (100:1 ratio), must be < 200ms
```

### Three Approaches
```
1. Pull (fan-out on read):
   Timeline load → fetch all followees → get tweets → merge → sort
   Problem: Follow 1000 people → 1000 queries per load

2. Push (fan-out on write):
   Tweet posted → push to all followers' Redis cache
   Problem: Celebrity with 100M followers → 100M writes per tweet

3. Hybrid (Twitter's actual approach): ✅
   Regular users (< 10K followers) → fan-out on write → pre-computed Redis
   Celebrities (> 10K followers) → fan-out on read → merged at request time
```

### Complete Architecture
```
Write path:
Client → Tweet Service → Cassandra (store tweet)
    → Kafka (tweet-created event)
    → Fan-out Service
        → Regular user: push to all follower Redis caches
        → Celebrity: skip pre-compute

Read path:
Client → Timeline Service
    → Redis (pre-computed cache — regular users' tweets)
    → + Celebrity tweets (fetched separately)
    → Merge + sort by timestamp
    → Return top 20
```

### Key Design Decisions
- **Cassandra** for tweets — write-heavy, time-series, partition by userId+timestamp
- **Redis List** per user — last 800 tweets, LRU eviction for inactive users
- **Snowflake ID** for tweet IDs — contains timestamp, auto-sorted, distributed
- **CDN** for media — images/videos served from edge, not origin

---

## 🏗️ SYSTEM DESIGN — SEARCH AUTOCOMPLETE

```
Trie data structure — each node stores top 5 suggestions pre-computed
Query "jav" → traverse j→a→v → return node.topSuggestions (O(prefix length))

Architecture:
Browser (debounced 300ms) → CDN (cache popular prefixes)
    → Autocomplete Service (Trie in memory)
    → Redis (fallback)

Data pipeline (daily rebuild):
Search logs → Kafka → Spark aggregation → Trie builder → push to all instances

Trending keywords:
Redis sorted set — if term spikes 5x in 1 hour → inject into results
without waiting for daily rebuild (hotspot override)
```

---

## 💻 DSA — WEEK 3 ADDITIONS

### Dijkstra's Algorithm
```java
public int[] dijkstra(int[][] graph, int src) {
    int n = graph.length;
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;

    PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1]-b[1]);
    pq.offer(new int[]{src, 0});

    while (!pq.isEmpty()) {
        int[] curr = pq.poll();
        int node = curr[0], d = curr[1];
        if (d > dist[node]) continue; // outdated entry — skip

        for (int[] neighbor : getNeighbors(node)) {
            int newDist = dist[node] + neighbor[1];
            if (newDist < dist[neighbor[0]]) {
                dist[neighbor[0]] = newDist;
                pq.offer(new int[]{neighbor[0], newDist});
            }
        }
    }
    return dist;
}
// Time: O((V+E) log V) | Use: shortest path, GPS routing
// Doesn't work with negative edges → use Bellman-Ford
```

### Longest Increasing Subsequence
```java
// O(n²) — acceptable in interviews
public int lengthOfLIS(int[] nums) {
    int[] dp = new int[nums.length];
    Arrays.fill(dp, 1);
    int max = 1;
    for (int i = 1; i < nums.length; i++) {
        for (int j = 0; j < i; j++) {
            if (nums[j] < nums[i])
                dp[i] = Math.max(dp[i], dp[j] + 1);
        }
        max = Math.max(max, dp[i]);
    }
    return max;
}
```

### DP Pattern Summary
| Problem | Pattern | Inner Loop Direction |
|---|---|---|
| Coin Change | 1D, unbounded knapsack | Left → Right |
| Partition Subset Sum | 1D, 0/1 knapsack | Right → Left |
| LCS | 2D DP | Forward both |
| LIS | 1D, check all previous | Forward |
| House Robber | 1D, take/skip | Forward or backward |
| Climbing Stairs | 1D, Fibonacci | Forward |

---

## 🌐 SERVICE MESH (CONCEPT)

```
Problem: Every microservice duplicates:
    retries, circuit breaking, mTLS, tracing, load balancing

Solution: Istio/Service Mesh
    Envoy sidecar injected alongside each pod
    All traffic through sidecar — handles cross-cutting concerns
    Your code makes normal HTTP calls, knows nothing about mesh

IBM context: OpenShift Service Mesh provides Istio capabilities
```

---

## 🔐 SECURITY — CSRF

```
CSRF: Cross-Site Request Forgery
Attack: malicious site tricks logged-in user's browser into making
        requests to your API using their session cookie

Why disable for REST APIs:
    REST APIs use JWT in Authorization header — not cookies
    Attacker can't access JWT from another domain (CORS blocks it)
    No session = no CSRF vulnerability

When NOT to disable:
    Cookie-based sessions (traditional server-rendered apps)
    Any app where auth state lives in cookies
```

---

## 🤝 HR — COMPLETE ANSWER BANK

### Tell Me About Yourself — Technical (90 sec)
> "I'm a Senior Full Stack Developer at IBM's Chief Information Office with 4 years of experience building and modernizing enterprise-scale applications. My core stack is Java, Spring Boot, and Angular — I've worked on everything from REST API design to microservices architecture, event-driven systems with Kafka, and cloud deployment on OpenShift.
>
> My most significant achievement was delivering an 80% performance improvement on a critical sales territory feature — 10 million records causing 10-12 second query times. I redesigned the DB with partitioning, clustering, and views, bringing it to 1-2 seconds with zero downtime on a live system.
>
> I've led application modernization initiatives and recently explored AI integration — RAG pipelines and Agentic AI. I'm now looking for a Senior Engineer role in Delhi NCR where I can drive technical decisions on new challenges."

### Tell Me About Yourself — HR (60 sec)
> "I'm a Senior Developer at IBM with 4 years of experience on enterprise applications used by thousands of IBM employees globally — sales territory management and performance tracking. My biggest achievement was making a critical feature 80% faster without any user downtime. I'm now looking for a new challenge closer to home in Delhi NCR."

### Why Leaving IBM
> "I've had a great run at IBM — delivered significant impact and built strong technical foundations. After 4 years, I'm seeking new challenges and a broader technical environment. I'm also relocating to Delhi NCR to be closer to family. I raised this with my manager before applying — it's a considered decision, not an impulse."

### Biggest Weakness
> "I sometimes go too deep into non-essential details and spend more time than needed. I'm working on this by analyzing requirements first and asking 'what's the minimum needed to solve this well' before diving in."

### Boredom/Loyalty Question
> "I worked on 3 different applications at IBM — each with different challenges. I've never left due to boredom. My first switch was a financial and location decision, this one is about location and growth. Both times I raised concerns internally before applying — you can count on me to communicate rather than disappear."

### Mentoring Story
> "During our legacy migration I worked with two grad hires and an intern — their first enterprise project. I helped them understand not just the technical side but how enterprise decisions get made — how to handle pushback, how to present ideas with data. When their suggestions weren't accepted initially, I helped them refine and re-present. By migration end all three received appreciation for driving key components. Good mentoring isn't just technical — it's helping people navigate the environment."

### Failure Story (9.5/10)
> "I built an AI agent to automate requirement updates for another team. When I showed them, I learned they did it manually intentionally — business required human intervention for every change. Technically impressive, wrong problem. Lesson: validate the problem with stakeholders before building the solution."

### Influence Without Authority
> "Our team was planning heavy frontend calculations for a dashboard. I disagreed but had no authority. Instead of arguing, I benchmarked both approaches with a teammate — 4 seconds frontend vs 400ms backend API. Data made the decision. I've learned: in technical discussions, data beats opinion."

---

## 📋 RESUME IMPROVEMENTS NEEDED

1. Change "4+ years" → "4 years" (Feb 2022 to present = ~3.5 yrs)
2. Remove PHP from frontend skills
3. Add specific project names under IBM role
4. Add: "Led migration of 2 enterprise applications serving 10K+ IBM employees"
5. AI section: rename to "AI & Emerging Tech", add what you actually built
6. Expected CTC: 22-25 LPA (for Naukri profile only)
7. Notice period: 30-45 days (update on Naukri)

---

*Generated after Day 21 | Week 1: Days 1-9 | Week 2: Days 10-14 | Week 3: Days 15-21*
*Next update: Day 28 (Week 4 complete)*
