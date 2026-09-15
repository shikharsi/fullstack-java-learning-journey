# Shikhar — Week 1 Interview Prep Notes
### Java + Spring Boot + Angular + System Design + DSA + HR
**Days 1–9 | Target: 22-25 LPA | Delhi NCR**

---

## 📦 JAVA CORE

### Streams — 6 Collector Patterns (Bible)

```java
// 1. toList
.collect(Collectors.toList())

// 2. toMap
.collect(Collectors.toMap(
    Employee::getId,       // key
    Employee::getName      // value
))

// 3. toMap with Function.identity (when key = element itself)
.collect(Collectors.toMap(
    Function.identity(),
    url -> Base62.encode(url)
))

// 4. groupingBy simple
.collect(Collectors.groupingBy(Employee::getDepartment))

// 5. groupingBy + counting
.collect(Collectors.groupingBy(
    Employee::getDepartment,
    Collectors.counting()
))

// 6. groupingBy + summingDouble
.collect(Collectors.groupingBy(
    Employee::getDepartment,
    Collectors.summingDouble(Employee::getSalary)
))

// 7. groupingBy + maxBy (highest paid per dept)
.collect(Collectors.groupingBy(
    Employee::getDepartment,
    Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
))

// 8. partitioningBy (always true/false keys)
.collect(Collectors.partitioningBy(e -> e.getSalary() > 50000))
```

### Common Stream Operations
```java
list.stream()
    .filter(e -> e.getAge() > 25)        // intermediate
    .map(Employee::getName)               // intermediate
    .sorted()                             // intermediate
    .distinct()                           // intermediate
    .limit(10)                            // intermediate
    .flatMap(e -> e.getSkills().stream()) // flatten nested lists
    .collect(Collectors.toList());        // terminal — triggers execution

// Other terminals
.count()
.findFirst()           // returns Optional
.findAny()             // parallel streams — faster, no order guarantee
.anyMatch(predicate)
.reduce(0, Integer::sum)
.forEach(System.out::println)
```

### Key Interview Points
- Streams are **LAZY** — intermediate ops don't execute until terminal op is called
- `findFirst()` — preserves order, slower in parallel
- `findAny()` — no order guarantee, faster in parallel
- `flatMap` — transforms AND flattens (use when element contains a collection)
- `map` — transforms only, structure preserved

### Optional
```java
Optional<User> user = repo.findById(id);
user.ifPresent(u -> System.out.println(u.getName()));
String name = user.map(User::getName).orElse("Unknown");
User u = user.orElseThrow(() -> new RuntimeException("Not found"));
```

### Collections Quick Reference
| Type | Implementation | Characteristic |
|---|---|---|
| List | ArrayList | Fast read O(1), ordered, duplicates |
| List | LinkedList | Fast insert/delete, slow random access |
| Map | HashMap | Unordered, O(1) get/put, 1 null key |
| Map | LinkedHashMap | Insertion order preserved |
| Map | TreeMap | Sorted by key |
| Set | HashSet | Unique, unordered |
| Set | TreeSet | Unique, sorted |

### HashMap vs ConcurrentHashMap
- `HashMap` — not thread-safe, allows 1 null key, faster
- `ConcurrentHashMap` — thread-safe, no null keys, uses CAS operations (Java 8+)
- Use `ConcurrentHashMap` for shared in-memory caches in multi-threaded environments

### Exception Handling
```java
// Custom exception
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String msg) { super(msg); }
}

// Try-with-resources
try (BufferedReader br = new BufferedReader(new FileReader(file))) {
    String line = br.readLine();
} catch (IOException e) { e.printStackTrace(); }
```

### CompletableFuture
```java
CompletableFuture.supplyAsync(() -> fetchData())
    .thenApply(data -> transform(data))
    .thenAccept(result -> save(result))
    .exceptionally(ex -> { log(ex); return null; });
```

---

## 🌱 SPRING BOOT

### Key Annotations
| Annotation | Purpose |
|---|---|
| `@SpringBootApplication` | = @Configuration + @EnableAutoConfiguration + @ComponentScan |
| `@RestController` | = @Controller + @ResponseBody |
| `@RequestMapping` | Base path on class |
| `@GetMapping / @PostMapping` | HTTP method mapping |
| `@PathVariable` | From URL — `/users/{id}` |
| `@RequestParam` | From query string — `/users?role=admin` |
| `@RequestBody` | Deserialize JSON body |
| `@Valid` | Trigger Bean Validation |
| `@Service` | Business logic layer |
| `@Repository` | DB layer — also translates DB exceptions to DataAccessException |
| `@Component` | Generic Spring bean |
| `@Autowired` | Inject dependency (prefer constructor injection) |
| `@Transactional` | DB transaction management |
| `@Async` | Run method in separate thread (needs @EnableAsync) |
| `@Scheduled` | Cron-based scheduling |
| `@ControllerAdvice` | Global exception handler |
| `@PreAuthorize` | Method-level security (needs @EnableMethodSecurity) |

### @Component vs @Service vs @Repository
- `@Component` — generic bean, caught by component scan
- `@Service` — semantic for business logic, extends @Component
- `@Repository` — DB layer + translates DB-specific exceptions to Spring's `DataAccessException`

### @Bean vs @Component
- `@Component` — class-level, auto-detected by component scan
- `@Bean` — method-level inside `@Configuration`, manually define object creation. Use for third-party classes you can't annotate.

### Constructor Injection (Always Prefer)
```java
@Service
public class UserService {
    private final UserRepository repo; // final = immutable

    public UserService(UserRepository repo) { // explicit dependency
        this.repo = repo;
    }
    // Benefits: testable, final fields, explicit dependencies
}
```

### @Transactional — Complete Rules
```java
@Transactional                                    // rollback on RuntimeException only
@Transactional(rollbackFor = Exception.class)     // rollback on checked too
@Transactional(noRollbackFor = IllegalArgumentException.class)
```

**Critical gotcha — AOP Proxy:**
- `@Transactional` works via Spring AOP proxy
- Calling `@Transactional` method from **same class** bypasses proxy — no transaction!
- Must call from **different bean** for proxy to intercept
- Same rule applies to `@Async`, `@Cacheable`

### Request Lifecycle
```
Client → Embedded Tomcat → DispatcherServlet → Filter Chain (JWT here)
→ HandlerMapping → HandlerAdapter → @RestController
→ @Service (@Transactional here) → @Repository → DB
→ Jackson JSON serialization → Response
```

### Global Exception Handler
```java
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(404).body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors()
            .stream().map(FieldError::getDefaultMessage).toList();
        return ResponseEntity.badRequest().body(errors);
    }
}
```

### @Async
```java
@SpringBootApplication
@EnableAsync // MUST add this
public class Application { }

@Async
public CompletableFuture<Void> sendEmail(String to) {
    emailClient.send(to);
    return CompletableFuture.completedFuture(null);
}
// Caller returns immediately — email sent in background thread
// Same-class call bypasses proxy — same as @Transactional
```

---

## 🗄️ SPRING DATA JPA

### Entity + Relationships
```java
@Entity
@Table(name = "departments")
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "department",
               cascade = CascadeType.MERGE,  // don't use ALL in financial systems
               fetch = FetchType.LAZY)
    private List<Employee> employees;
}

@Entity
public class Employee {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")  // FK column
    private Department department;
}
```

### Cascade Types
| Type | What cascades |
|---|---|
| PERSIST | Save parent → save new children |
| MERGE | Update parent → update children |
| REMOVE | Delete parent → delete children (DANGEROUS in financial systems) |
| ALL | Everything above — use carefully |

**Never use CascadeType.ALL on financial data** — deleting a parent wipes all history.

### Fetch Types
| | LAZY | EAGER |
|---|---|---|
| Default for | @OneToMany, @ManyToMany | @ManyToOne, @OneToOne |
| Loads | When accessed | Immediately with parent |
| Risk | LazyInitializationException | N+1 problem |

### N+1 Problem + Fix
```java
// Problem — 1 query for departments + N queries for each dept's employees
List<Department> depts = deptRepo.findAll();
for (Department d : depts) {
    d.getEmployees(); // N queries!
}

// Fix 1: JOIN FETCH in JPQL
@Query("SELECT d FROM Department d JOIN FETCH d.employees")
List<Department> findAllWithEmployees();

// Fix 2: @EntityGraph
@EntityGraph(attributePaths = {"employees"})
List<Department> findAll();
```

### Repository Patterns
```java
// Derived query
List<Employee> findBySalaryGreaterThanAndDepartmentName(Double salary, String dept);

// JPQL
@Query("SELECT e FROM Employee e WHERE e.department.name = :dept")
List<Employee> findByDept(@Param("dept") String dept);

// Native SQL
@Query(value = "SELECT * FROM employees WHERE salary > :salary", nativeQuery = true)
List<Employee> findHighEarners(@Param("salary") Double salary);

// Pagination
Page<Employee> findByDepartmentName(String dept, Pageable pageable);

// Update query
@Modifying @Transactional
@Query("UPDATE Employee e SET e.active = false WHERE e.id = :id")
void deactivate(@Param("id") Long id);
```

### save() vs saveAndFlush()
- `save()` — persists in persistence context, flushed at transaction commit
- `saveAndFlush()` — immediately writes to DB within same transaction
- Use `saveAndFlush()` when next operation needs the updated data immediately

### Dirty Checking
```java
@Transactional
public void updateSalary(Long empId, Double salary) {
    Employee emp = employeeRepo.findById(empId).orElseThrow();
    emp.setSalary(salary);
    // NO save() needed!
    // JPA snapshots entity on load, compares at commit, auto-generates UPDATE
    // UPDATE employee SET salary = ? WHERE id = ?
}
```

---

## 🔐 SPRING SECURITY + JWT

### JWT Flow
```
1. POST /auth/login { username, password }
2. Server validates → generates JWT (header.payload.signature)
3. Client stores token
4. Every request: Authorization: Bearer <token>
5. JwtFilter extracts → validates → sets SecurityContext
6. Controller executes if authorized
7. Unauthorized → 401, Forbidden (wrong role) → 403
```

### Security Config (Spring Security 6)
```java
@Configuration @EnableWebSecurity @EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }
}
```

### JWT Filter
```java
@Component
public class JwtFilter extends OncePerRequestFilter {
    protected void doFilterInternal(request, response, chain) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            String username = jwtUtil.extractUsername(token);
            if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails ud = userDetailsService.loadUserByUsername(username);
                if (jwtUtil.validateToken(token, ud)) {
                    var authToken = new UsernamePasswordAuthenticationToken(
                        ud, null, ud.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        }
        chain.doFilter(request, response);
    }
}
```

---

## 🏗️ MICROSERVICES + KAFKA

### Microservices Patterns

**API Gateway** — single entry point, handles auth, rate limiting, routing, SSL
**Load Balancer** — distributes traffic across service instances
**Service Discovery** — Eureka (non-K8s) or K8s DNS (built-in)

### Circuit Breaker States
```
CLOSED → normal, requests flow through
  ↓ (50% failure rate in 10 seconds)
OPEN → all fail fast, fallback triggered
  ↓ (after 30 second timeout)
HALF-OPEN → one test request allowed
  ↓ success → CLOSED | failure → OPEN
```

```java
@CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
public PaymentResponse processPayment(PaymentRequest request) {
    return paymentClient.process(request);
}
public PaymentResponse paymentFallback(PaymentRequest request, Exception e) {
    return PaymentResponse.pending("Payment queued");
}
```

### Saga Pattern
**Choreography** (your IBM style — event-driven via Kafka)
- Services publish and react to events independently
- No central controller
- Loosely coupled, hard to visualize overall flow

**Orchestration** (central coordinator)
- One orchestrator calls each service in sequence
- Handles compensation on failure centrally
- Easier to track, more coupled

### Dead Letter Queue (DLT)
```
Message fails → Retry 3 times (3 sec interval)
    → Still failing → Move to Dead Letter Topic
    → Alert developers for manual intervention
    → OR scheduled reprocessing
```

```java
@Bean
public DefaultErrorHandler errorHandler(KafkaTemplate<?, ?> template) {
    return new DefaultErrorHandler(
        new DeadLetterPublishingRecoverer(template),
        new FixedBackOff(1000L, 3) // 1 sec, 3 retries
    );
}
```

### Transactional Outbox Pattern
**Problem:** Service crashes after DB save but before Kafka publish
**Solution:**
```java
@Transactional
public void createOrder(Order order) {
    orderRepo.save(order);                           // business data
    outboxRepo.save(new OutboxEvent("order-created", order.getId())); // same transaction
    // Both atomic — if crash, both rolled back
}

@Scheduled(fixedDelay = 1000)
public void publishOutboxEvents() {
    outboxRepo.findUnpublished().forEach(event -> {
        kafkaTemplate.send(event.getTopic(), event.getPayload());
        outboxRepo.markPublished(event.getId());
    });
}
```

**Idempotency** — always check before retry that operation wasn't already completed

---

## ☁️ DOCKER + KUBERNETES

### Docker
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

- `CMD` — default command, can be overridden at runtime
- `ENTRYPOINT` — fixed command, args can be appended

### Kubernetes Concepts
| Concept | Purpose |
|---|---|
| Pod | Smallest unit — one or more containers |
| Deployment | Manages pods — replicas, rolling updates, rollback |
| Service | Stable network endpoint — pods get new IPs, Service stays consistent |
| ConfigMap | Non-sensitive config (DB URLs, feature flags) |
| Secret | Sensitive config (passwords, API keys) — base64 encoded |

**IBM Answer:** Environment-agnostic Docker images — same image deployed to dev/staging/prod with different ConfigMaps and Secrets injected by OpenShift.

### CI/CD vs GitOps
- **Your IBM setup** — Jenkins push-based: Code → Git → Jenkins → Docker → OpenShift
- **GitOps** — ArgoCD pull-based: Git IS the source of truth, cluster pulls desired state

---

## 🅰️ ANGULAR

### Lifecycle Order
```
Constructor → ngOnChanges → ngOnInit → ngDoCheck →
ngAfterContentInit → ngAfterContentChecked →
ngAfterViewInit → ngAfterViewChecked → ngOnDestroy
```

**Constructor** — DI only, no logic
**ngOnChanges** — fires when @Input() values change, fires BEFORE ngOnInit
**ngOnInit** — API calls, subscriptions, initialization (fires once)
**ngOnDestroy** — unsubscribe, cleanup to prevent memory leaks

### Component Communication
```typescript
// Parent → Child
@Input() userId: number;

// Child → Parent
@Output() userSelected = new EventEmitter<User>();
this.userSelected.emit(user);

// Sibling via Service + BehaviorSubject
private selectedUser$ = new BehaviorSubject<User>(null);

// ViewChild — parent accesses child directly
@ViewChild(UserComponent) userComp: UserComponent;
```

### Memory Leak Prevention
```typescript
// Approach 1: takeUntil + destroy$
private destroy$ = new Subject<void>();
ngOnInit() {
    this.service.getData().pipe(takeUntil(this.destroy$)).subscribe(...);
}
ngOnDestroy() { this.destroy$.next(); this.destroy$.complete(); }

// Approach 2: async pipe (BEST — auto-unsubscribes)
data$ = this.service.getData();
// Template: <div *ngFor="let item of data$ | async">
```

### RxJS Operators
| Operator | Use case |
|---|---|
| `map` | Transform each value |
| `filter` | Filter values |
| `switchMap` | Cancel previous, start new (HTTP search) |
| `mergeMap` | Run all concurrently (parallel requests) |
| `concatMap` | Queue, run one at a time in order |
| `debounceTime(300)` | Wait 300ms after last emission (search input) |
| `distinctUntilChanged` | Skip if same as previous value |
| `catchError` | Handle errors without breaking stream |
| `takeUntil` | Complete when another observable emits |
| `forkJoin` | Wait for multiple to complete, emit all results |
| `combineLatest` | Emit when any source emits (after all emit once) |

### Subject Types
| Type | Initial Value | New Subscriber Gets |
|---|---|---|
| Subject | None | Only future emissions |
| BehaviorSubject | Required | Last emitted value immediately |
| ReplaySubject | None | Last N values |

### Search Pattern (Most Common Interview Code)
```typescript
results$ = this.searchControl.valueChanges.pipe(
    debounceTime(300),
    distinctUntilChanged(),
    filter(term => term.length > 2),
    switchMap(term => this.api.search(term).pipe(catchError(() => of([]))))
);
```

### Reactive Forms
```typescript
form = this.fb.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(8)]]
});
get email() { return this.form.get('email'); }
```

### OnPush Change Detection
```typescript
@Component({ changeDetection: ChangeDetectionStrategy.OnPush })
// Only re-renders when:
// 1. @Input() reference changes (not mutation)
// 2. Observable emits via async pipe
// 3. Manually triggered
// Use on large lists, data-heavy components
```

### Lazy Loading + Route Guards
```typescript
{
    path: 'admin',
    loadChildren: () => import('./admin/admin.module').then(m => m.AdminModule),
    canActivate: [AuthGuard]
}
```

### NgRx Component Store → Signals (Your IBM Context)
- Previously used `@ngrx/component-store` for local state
- Migrating to Angular Signals (Angular 17+)
- Signals: fine-grained reactivity, simpler than Observables, no subscription management

---

## 🏗️ SYSTEM DESIGN

### Framework (Use Every Time)
1. **Clarify requirements** — functional + non-functional
2. **Estimate scale** — users, rps, storage
3. **High-level design** — boxes and arrows
4. **Deep dive** — pick 1-2 components
5. **Trade-offs** — always mention why you chose each decision

### URL Shortener Design
```
Write path: Client → API Gateway → URL Service → Cassandra
Read path:  Client → API Gateway → URL Service → Redis Cache → (miss) → Cassandra → 302 redirect
Analytics:  → Kafka (async) → Analytics Service (don't slow the redirect)

Short code: Base62 encoding (62^6 = 56 billion combinations)
DB: Cassandra (NoSQL — pure key-value, no joins, horizontal scale)
Cache: Redis with LRU eviction — top 20% URLs serve 80% traffic (Pareto)
Redirect: 302 (Temporary) not 301 — enables click analytics
```

### Notification System Design
```
Order Service → Kafka (order-status-changed topic)
    ├── Email Consumer → Email Provider (SES/SendGrid)
    ├── SMS Consumer → SMS Provider (Twilio)
    └── Push Consumer → FCM/APNS

At 50K/min peak:
- Kafka partitions handle throughput
- Circuit breaker on provider calls
- Dead Letter Queue for failed messages (retry 3x then DLT)
- Idempotency key to prevent duplicate notifications
```

### Key Design Decisions to Always Mention
- **SQL vs NoSQL** — SQL for complex queries/transactions, NoSQL for scale/simple access patterns
- **Sync vs Async** — async for non-critical operations (notifications), sync for core business
- **Cache strategy** — cache-aside pattern, TTL, LRU eviction
- **301 vs 302** — permanent (browser caches, no analytics) vs temporary (analytics enabled)
- **Soft delete** — never hard delete financial data, use isActive flag

---

## 💻 DSA — Week 1 Patterns

### Arrays & Strings
```java
// Two Sum — HashMap O(n)
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i];
    if (map.containsKey(complement)) return new int[]{map.get(complement), i};
    map.put(nums[i], i);
}

// Best Time to Buy Stock — sliding window O(n)
int minPrice = Integer.MAX_VALUE, maxProfit = 0;
for (int price : prices) {
    minPrice = Math.min(minPrice, price);
    maxProfit = Math.max(maxProfit, price - minPrice);
}
```

### Linked List
```java
// Reverse — O(n)
ListNode prev = null, curr = head;
while (curr != null) {
    ListNode next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
}

// Detect Cycle — Floyd's algorithm O(n) O(1)
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next; fast = fast.next.next;
    if (slow == fast) return true;
}
```

### Trees
```java
// Max Depth — recursion
public int maxDepth(TreeNode root) {
    if (root == null) return 0;
    return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
}

// Level Order — BFS with queue
Queue<TreeNode> q = new LinkedList<>();
q.offer(root);
while (!q.isEmpty()) {
    int size = q.size(); // freeze level size
    List<Integer> level = new ArrayList<>();
    for (int i = 0; i < size; i++) {
        TreeNode node = q.poll();
        level.add(node.val);
        if (node.left != null) q.offer(node.left);
        if (node.right != null) q.offer(node.right);
    }
    result.add(level);
}
```

### Graphs
```java
// Number of Islands — DFS
public int numIslands(char[][] grid) {
    int count = 0;
    boolean[][] visited = new boolean[grid.length][grid[0].length];
    for (int i = 0; i < grid.length; i++)
        for (int j = 0; j < grid[0].length; j++)
            if (grid[i][j] == '1' && !visited[i][j]) {
                dfs(grid, visited, i, j);
                count++;
            }
    return count;
}
private void dfs(char[][] grid, boolean[][] visited, int i, int j) {
    if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length
        || visited[i][j] || grid[i][j] == '0') return;
    visited[i][j] = true;
    dfs(grid, visited, i+1, j); dfs(grid, visited, i-1, j);
    dfs(grid, visited, i, j+1); dfs(grid, visited, i, j-1);
}
```

### DP Foundation
```java
// Climbing Stairs — tabulation O(n) O(1)
public int climbStairs(int n) {
    if (n <= 1) return 1;
    int prev2 = 1, prev1 = 1;
    for (int i = 2; i <= n; i++) {
        int curr = prev1 + prev2;
        prev2 = prev1;
        prev1 = curr;
    }
    return prev1;
}
// Pattern: recursion → memoization → tabulation
```

---

## 🤝 HR — Polished Answers

### Tell Me About Yourself (90 seconds)
> "I'm a Senior Software Engineer at IBM's Chief Information Office with 4 years of experience building and modernizing enterprise-scale applications using Java, Spring Boot, and Angular. I've led application modernization initiatives — migrating legacy systems to modern tech stacks without disrupting production operations. One key achievement was delivering an 80% performance improvement on a critical feature through DB partitioning, indexing strategy, and architectural refactoring. I've also worked with Kafka for high-volume async processing and explored Generative AI through RAG pipelines and Agentic AI workflows as part of IBM's modernization initiative. I'm now looking for a Senior Engineer role in a product or MNC environment in Delhi NCR where I can drive technical decisions and take on greenfield challenges."

### Why Leaving IBM
> "I've had a great run at IBM — delivered significant impact and grown technically. After 4 years on the same platform, I'm seeking new challenges and a broader technical environment. I'm also looking to relocate to Delhi NCR to be closer to family, and I see this as the right time to combine both — a new challenge and a location that works for my life."

### Expected CTC
> "Based on my 4 years at IBM, the scale of systems I've worked on, and the technical depth I bring — I'm targeting 22-25 LPA. I've consistently delivered measurable impact and I'm confident I'll bring the same here. I'm open to discussing the package structure."

### Biggest Weakness
> "My honest weakness is system design at scale — I've built and optimized enterprise systems at IBM but haven't designed systems from scratch at 100M+ user scale. I'm actively working on this — studying distributed systems patterns and doing daily design exercises. I've recently designed URL shortener and notification systems end to end and I'm seeing rapid improvement."

### Disagreement Story (STAR — 9.5/10)
> "Situation: We were building a target tracking dashboard and the team planned to handle reportee progress calculations on the Angular frontend. Task: I felt this would be too slow for managers with large teams. Action: I didn't just disagree — I paired with a teammate to benchmark both approaches. The frontend calculation showed a consistent 4-second delay on real data. I built a Spring Boot API that pushed aggregation to the DB layer using optimized JPA queries. Result: Load time dropped from 4 seconds to 400ms. This became our standard pattern for similar dashboards going forward."

### Production Issue Story (STAR)
> "Situation: We received alerts that scheduled triggers weren't firing on time — delays of several hours for certain users. Task: Find root cause without impacting users already in process. Action: We traced through logs and narrowed it down to a timestamp mismatch — one part used Central Time from the app server, another used UTC from DB. Our API was comparing them directly, skipping valid triggers. We aligned everything to DB timestamp as single source of truth and ran a reconciliation script to retrigger all affected users by comparing status and timestamp delta. Result: All affected users processed within 2 hours. We added monitoring alerts for timestamp drift to catch this class of issue early."

### 3 Years Goal
> "In 3 years I see myself as a Technical Lead or Senior Architect — someone who owns end-to-end technical decisions, shapes architecture from day one, and mentors junior engineers. At IBM I've delivered significant technical impact — now I want a role where I'm also driving the strategy. I want to go deeper on distributed systems and AI integration specifically."

---

## 📍 Companies to Target (Delhi NCR, 22-25 LPA, WLB)
**Strong fit:** SAP Labs, Adobe, Oracle, Amadeus, Nagarro, Publicis Sapient, Thoughtworks, Capgemini Engineering
**Product (slight stretch):** MakeMyTrip, Nykaa Tech, PolicyBazaar

---

*Generated after Day 9 | Next update: Day 16 (Week 2 complete)*
