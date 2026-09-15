# Shikhar — Week 2 Interview Prep Notes
### Advanced Java + JPA + Microservices + System Design + DSA + HR
**Days 10–14 | Target: 22-25 LPA | Delhi NCR**

---

## 🔐 SPRING SECURITY — ADVANCED

### Authentication vs Authorization
- **Authentication** = who are you → validate credentials → issue JWT (happens once at login)
- **Authorization** = what can you do → validate JWT + check role on every request
- Unauthorized = **401**, Wrong role = **403** (never mix these up)

### Filter Chain Order
```
CorsFilter → CsrfFilter (disabled for REST) → JwtFilter (custom)
→ ExceptionTranslationFilter → AuthorizationFilter → Controller
```

### Role Enforcement — Two Ways
```java
// Way 1: Config level
.requestMatchers("/admin/**").hasRole("ADMIN")

// Way 2: Method level (needs @EnableMethodSecurity)
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<Void> deleteUser(@PathVariable Long id) { }

// Way 3: Expression-based
@PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
```

### Why SessionCreationPolicy.STATELESS
> "REST APIs are stateless — every request must carry JWT. STATELESS tells Spring never to create HTTP sessions. Scales horizontally since no session state lives on server. Without it, Spring might grant access via session without re-validating JWT."

---

## 🅰️ ANGULAR — ROUTE GUARDS

### Guard Types
| Guard | Purpose | Use Case |
|---|---|---|
| `CanActivate` | Block entering route | Auth check, role check |
| `CanActivateChild` | Block entering child routes | Section-level auth |
| `CanDeactivate` | Block leaving route | Unsaved form changes |
| `Resolve` | Pre-fetch data before route loads | Load data before component |

### AuthGuard + RoleGuard
```typescript
// AuthGuard — checks if logged in
@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {
    constructor(private auth: AuthService, private router: Router) {}
    canActivate(): boolean {
        if (this.auth.isLoggedIn()) return true;
        this.router.navigate(['/login']);
        return false;
    }
}

// RoleGuard — checks specific role
@Injectable({ providedIn: 'root' })
export class RoleGuard implements CanActivate {
    canActivate(route: ActivatedRouteSnapshot): boolean {
        const requiredRole = route.data['role'];
        if (this.auth.hasRole(requiredRole)) return true;
        this.router.navigate(['/unauthorized']);
        return false;
    }
}

// Route config
{
    path: 'admin',
    loadChildren: () => import('./admin/admin.module').then(m => m.AdminModule),
    canActivate: [AuthGuard, RoleGuard],
    data: { role: 'ADMIN' }
}
```

### CanDeactivate — Unsaved Changes
```typescript
@Injectable({ providedIn: 'root' })
export class UnsavedChangesGuard implements CanDeactivate<EditFormComponent> {
    canDeactivate(component: EditFormComponent): boolean {
        if (component.form.dirty) {
            return confirm('You have unsaved changes. Leave anyway?');
        }
        return true;
    }
}
```

### Promise vs Observable
| | Promise | Observable |
|---|---|---|
| Values | Single value | Multiple values over time |
| Lazy | No — executes immediately | Yes — executes on subscribe |
| Cancellable | No | Yes — unsubscribe() |
| Operators | Limited (.then, .catch) | Rich (map, filter, switchMap) |
| Use case | One-time async (file read) | Streams, HTTP, events |

> "Use Observable for HTTP calls in Angular — they're cancellable (switchMap cancels previous), composable with operators, and lazy. Use Promise only for one-time operations or when integrating with non-RxJS APIs."

---

## 🗄️ JPA ADVANCED

### Optimistic vs Pessimistic Locking
```java
// Optimistic Locking — default choice, no DB lock
@Entity
public class BankAccount {
    @Version  // JPA manages automatically
    private Integer version;
    // JPA generates: UPDATE account SET balance=?, version=2
    //                WHERE id=? AND version=1
    // If version mismatch → throws OptimisticLockException
}

// Pessimistic Locking — DB-level lock, use sparingly
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT e FROM Employee e WHERE e.id = :id")
Employee findByIdWithLock(@Param("id") Long id);
```

**When to use each:**
- Optimistic: low contention, retry is cheap → most cases
- Pessimistic: high contention, financial transactions, retry is expensive

### Interface Projection vs DTO Projection
```java
// Interface Projection (PREFERRED — IBM approach)
public interface EmployeeNameSalary {
    String getName();
    Double getSalary();
}
List<EmployeeNameSalary> findByDepartmentName(String dept);
// JPA auto-generates: SELECT name, salary FROM employee WHERE dept_name = ?
// Benefits: type-safe, no constructor to maintain, easy to extend

// DTO Projection
@Query("SELECT new com.dto.EmployeeDto(e.name, e.salary)
        FROM Employee e WHERE e.department.name = :dept")
List<EmployeeDto> findEmployeeSummary(@Param("dept") String dept);
// Risk: if EmployeeDto constructor changes, query breaks
```

**Why interface projection is better:**
> "Interface projection is safer — no constructor to maintain in sync with the query. If entity changes, the interface adapts naturally. At IBM we standardized on interface projections for dashboard list views and reduced payload size significantly."

### Pagination
```java
@GetMapping("/employees")
public ResponseEntity<Page<Employee>> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "name") String sortBy) {
    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
    return ResponseEntity.ok(employeeService.findAll(pageable));
}
// Response: content[], totalElements, totalPages, currentPage, pageSize
```

---

## 🔄 MICROSERVICES COMMUNICATION

### REST vs gRPC vs Kafka

| | REST | gRPC | Kafka |
|---|---|---|---|
| Type | Synchronous | Synchronous | Asynchronous |
| Protocol | HTTP/1.1, JSON | HTTP/2, Protobuf | TCP, binary |
| Speed | Moderate | Fast | High throughput |
| Browser | ✅ Native | ❌ Needs proxy | ❌ No |
| Coupling | Tight | Tight | Loose |
| Use case | Public APIs | Internal high-perf | Events, long-running |

### Decision Framework
```
Need immediate response?
    → Yes → Synchronous
        Internal + performance critical? → gRPC
        External/browser/simple? → REST
    → No → Asynchronous → Kafka
        Long-running process? → Kafka
        Multiple services need same event? → Kafka (pub-sub)
        Need event history/replay? → Kafka
```

### Slow REST Call — Cascading Failure
```
Problem: Service A calls Service B (10 sec response)
→ Thread pool exhausted (all threads waiting)
→ New requests rejected
→ Service A goes down too = Cascading Failure

Fixes:
1. Timeout — fail fast after 3 sec
2. Circuit Breaker — open after 50% failures
3. WebClient — non-blocking, reactive

// WebClient with timeout
WebClient.create()
    .get().uri("/slow-service")
    .retrieve()
    .bodyToMono(Response.class)
    .timeout(Duration.ofSeconds(3))
    .onErrorReturn(fallbackResponse);
```

---

## 🏗️ SYSTEM DESIGN — RATE LIMITER

### Four Algorithms
| Algorithm | How it works | Problem |
|---|---|---|
| Fixed Window | Counter resets every N seconds | Boundary burst attack |
| Sliding Window Log | Store all request timestamps | Memory heavy |
| Sliding Window Counter | Current + (previous × overlap%) | Best balance |
| Token Bucket | Tokens refill at rate R, consume 1 per request | **Best — used by AWS, Stripe, GitHub** |

### Token Bucket Implementation
```java
// Redis Lua script — atomic check-and-decrement
// Redis is single-threaded → Lua executes atomically
// No two requests can read same token simultaneously
private static final String RATE_LIMIT_SCRIPT =
    "local tokens = tonumber(redis.call('get', KEYS[1]) or ARGV[1])\n" +
    "if tokens > 0 then\n" +
    "  redis.call('set', KEYS[1], tokens - 1, 'EX', ARGV[2])\n" +
    "  return 1\n" +   // allowed
    "else\n" +
    "  return 0\n" +   // rejected → HTTP 429
    "end";
```

### Distributed Rate Limiter (20 data centers)
```
Problem: Central Redis adds 200ms cross-region latency

Solution: Local Counter + Async Sync
- Each region has LOCAL Redis
- Limit per region = global limit / number of regions
  (100/min global → 5/min per region for 20 regions)
- Sync counters across regions asynchronously every few seconds
- Slight over-counting acceptable (eventual consistency)
- Result: <1ms local Redis check ✅

HTTP 429 Too Many Requests + Retry-After header on rejection
```

### Clarifying Questions for Any System Design
Always ask these before designing:
1. Scale — active users, requests per second
2. Geography — regional distribution
3. **Consistency** — eventual vs strong consistency acceptable?
4. **Latency budget** — how much can this add to request?
5. **Failure behavior** — what happens when this component fails?

---

## 💻 DSA — DYNAMIC PROGRAMMING

### The 3-Step DP Pattern (Always)
```
Step 1: Recursive (understand the problem)
Step 2: Memoization (top-down, cache results)
Step 3: Tabulation (bottom-up, optimal)
```

### Coin Change — Unbounded Knapsack
```java
public int coinChange(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1);  // "infinity"
    dp[0] = 0;
    
    for (int i = 1; i <= amount; i++) {
        for (int coin : coins) {
            if (coin <= i) {
                dp[i] = Math.min(dp[i], 1 + dp[i - coin]); // i - coin ✅
            }
        }
    }
    return dp[amount] > amount ? -1 : dp[amount];
}
// Time: O(amount × coins), Space: O(amount)
```

### Longest Common Subsequence — 2D DP
```java
public int longestCommonSubsequence(String s1, String s2) {
    int m = s1.length(), n = s2.length();
    int[][] dp = new int[m + 1][n + 1];
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                dp[i][j] = 1 + dp[i-1][j-1];  // match → diagonal
            } else {
                dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);  // no match → max
            }
        }
    }
    return dp[m][n];
}
// Time: O(m×n), Space: O(m×n)
```

### Partition Equal Subset Sum — 0/1 Knapsack
```java
public boolean canPartition(int[] nums) {
    int sum = Arrays.stream(nums).sum();
    if (sum % 2 != 0) return false;
    
    int target = sum / 2;
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    
    for (int num : nums) {
        for (int j = target; j >= num; j--) {  // RIGHT TO LEFT — no reuse
            dp[j] = dp[j] || dp[j - num];
        }
    }
    return dp[target];
}
// Key: right-to-left prevents using same element twice (0/1 knapsack)
// Left-to-right = unbounded knapsack (can reuse elements)
```

### House Robber Variants
```java
// Linear — O(n) O(1)
public int rob(int[] nums) {
    int next1 = 0, next = 0;
    for (int i = nums.length - 1; i >= 0; i--) {
        int curr = Math.max(nums[i] + next1, next);
        next1 = next;
        next = curr;
    }
    return next;
}

// Circle — run linear twice, return max
public int robCircle(int[] nums) {
    if (nums.length == 1) return nums[0];
    return Math.max(
        robLinear(nums, 0, nums.length - 2),  // exclude last
        robLinear(nums, 1, nums.length - 1)   // exclude first
    );
}
```

### DP Pattern Recognition
| Problem type | Pattern | Direction |
|---|---|---|
| Fibonacci, stairs | 1D DP, 2 variables | Forward |
| House robber | 1D DP, take/skip | Forward or backward |
| Coin change | 1D DP, unbounded | Forward, left-to-right inner |
| 0/1 Knapsack, subset sum | 1D DP, bounded | Forward outer, RIGHT-TO-LEFT inner |
| LCS, edit distance | 2D DP | Forward both loops |

---

## 🤝 HR — ADDITIONAL ANSWERS

### Why You Over Product Company Candidate
> "Someone with greenfield experience builds things from scratch — valuable. But I've solved a different and arguably harder problem: taking legacy systems that real businesses depend on and making them significantly better without disrupting operations. The 80% performance improvement I delivered wasn't on a clean slate — it was on a 10M record production system with live users who couldn't experience downtime. Constrained problem-solving at enterprise scale is genuinely rare, and it's exactly what most companies actually need when they're scaling."

### Failure Story (9.5/10 — use this)
> "I noticed a team doing lots of manual work updating requirements across multiple places. I built an AI agent that could handle those updates automatically via chat. When I showed them, I learned they did it manually intentionally — business required human intervention for every change. The agent was technically impressive but solved the wrong problem. That day I learned: always validate the problem with stakeholders before building the solution. Sometimes taking a step back to understand the constraint is more valuable than moving fast."

### 30 Days Plan
> "First week — introductions with team members, get all necessary access, understand the codebase structure. Second week — read through git commits with Jira tags to understand how requirements flow into code. Start asking questions about specific decisions. Third and fourth week — contribute to ongoing tasks, share insights where I have relevant experience, and identify one quick win I can deliver to add value early without risk."

### Notice Period
> "IBM's standard is 90 days, but it depends on project status and manager. My current project is winding down and I've already discussed this — realistically 30-45 days. If the role is urgent I'm happy to discuss options."

---

## 📊 MOCK INTERVIEW PROGRESS

| Mock | Date | Score | Status |
|---|---|---|---|
| Round 1 (Day 8) | Week 1 | 5.5/10 | Needs work |
| Round 2 (Day 13) | Week 2 | 7.6/10 | Interview ready |

### Biggest Improvements Week 2
- Live coding: 3/10 → 7.5/10
- Handling follow-up pressure: 5/10 → 8.5/10
- HR storytelling: 6/10 → 8/10
- Technical honesty under pressure: new skill ✅

### Remaining Gaps
- System design distributed concepts
- Clarifying questions habit (ask 4-5, not 2)
- Collectors syntax under pressure (still occasional typos)

---

## 🎯 COLLECTOR BIBLE — Write These Daily

```java
// 1. toList
.collect(Collectors.toList())

// 2. toMap
.collect(Collectors.toMap(Employee::getId, Employee::getName))

// 3. toMap identity
.collect(Collectors.toMap(Function.identity(), url -> Base62.encode(url)))

// 4. groupingBy
.collect(Collectors.groupingBy(Employee::getDepartment))

// 5. groupingBy + counting
.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))

// 6. groupingBy + summingDouble ★
.collect(Collectors.groupingBy(
    Employee::getDepartment,
    Collectors.summingDouble(Employee::getSalary)
))

// 7. groupingBy + maxBy ★ (most missed)
.collect(Collectors.groupingBy(
    Employee::getDepartment,
    Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
))

// 8. Net balance (CREDIT/DEBIT pattern) ★
.collect(Collectors.groupingBy(
    Transaction::getCustomerId,
    Collectors.summingDouble(t ->
        "CREDIT".equalsIgnoreCase(t.getType())
            ? t.getAmount()
            : -t.getAmount()
    )
))
```

---

*Generated after Day 14 | Week 1 notes: Days 1-9 | Week 2 notes: Days 10-14*
*Next update: Day 21 (Week 3 complete)*
