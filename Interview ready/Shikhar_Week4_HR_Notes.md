# Shikhar — Week 4 HR / Behavioral Answer Bank
### Kept separate from technical notes, per request
**Days 22–28**

---

## Zero Downtime — Technical Mechanism (memorize exact shape)

> "We used OpenShift's rolling deployment strategy — pods were replaced incrementally, one or a
> few at a time, based on our maxSurge/maxUnavailable settings. Each new pod had to pass a
> readiness probe before it received traffic from the service. Old pods kept serving requests
> until their replacement was confirmed healthy, so total capacity never dropped, and if a new
> pod failed its health check, OpenShift automatically paused the rollout instead of taking the
> app down."

Follow-ups to have ready:
- **maxUnavailable** = max number/% of pods allowed down during rollout — controls rollout aggressiveness.
- **Schema conflict mid-rollout** → backward-compatible changes only (additive, nullable columns),
  never a breaking rename/drop until all old pods are gone.
- **Rollback** → `oc rollout undo` reverts to previous ReplicaSet.

DB cutover version (also confirmed correct):
> "We kept both databases live during rollout, validated data/functionality against the new DB
> first, and only decommissioned the old one after validation passed — with backups retained for
> rollback."

---

## Why Hire You Over a Product-Company Candidate (rebuilt, current best version)

> "A product-company candidate likely brings deeper focus on a single system. What I bring is
> breadth under real constraints — I've owned DB architecture, CI/CD automation, and live legacy
> modernization on a system processing 10M+ records with zero tolerance for downtime, because it
> directly drove sales revenue. Also, IBM's CIO organization builds and owns internal products for
> 10,000+ employees, with the same stakeholder cycles as an external product team, so the
> transition isn't as large a jump as it looks on paper. I've also worked hands-on with newer
> tech — RAG pipelines and agentic AI with LangChain/LangGraph — bringing that into a legacy-heavy
> environment. I'd bring that scale-and-reliability mindset into a product environment."

Status: strong, rehearsed twice (Day 23 rebuild, Day 27 mock — scored 8.5/10). Trim slightly
further for a strict 60-second live-round constraint.

---

## Disagreement With Manager

**Primary story (use this one):**
> During migration planning, my manager wanted the team in-office for better visibility. I
> disagreed — in-office time during a migration crunch fragments focused hours. I proposed WFH
> with a dedicated standup slot for status visibility, keeping the rest of the day for uninterrupted
> delivery work. It was accepted.

**Backup story — reframe if used, this is clarification-seeking, not disagreement:**
> Manager gave generic feedback to the broader team on a call; I wasn't sure it applied to my
> specific team, so I messaged him privately afterward to ask for team-level specifics — turned out
> the feedback was generic, not targeted at us.
> *(If asked "did you actually disagree with him in the moment" — honest answer is no, this was
> seeking clarification, not pushback. Don't present it as a disagreement story.)*

---

## Failure Story

**Primary (rated 9.5/10, Week 3 — still the strongest, lead with this):**
> "I built an AI agent to automate requirement updates for another team. When I showed them, I
> learned they did it manually intentionally — business required human intervention for every
> change. Technically impressive, wrong problem. Lesson: validate the problem with stakeholders
> before building the solution."

Follow-up to have ready: *"What did you do differently next time?"*
> "Now, before building anything, I check with the architect/stakeholders to understand the reason
> and benefit first — sometimes there's existing automation to enhance rather than duplicate,
> saving time and avoiding rework."

**Backup story (new, Day 27 — cleaned-up version, use only if asked for a second example):**
> "When I moved to a new team, I assumed requirements were validated before reaching me, since
> that had been true on my previous team. I built and shipped a feature exactly to spec, but the
> requirement itself was wrong — it caused a Sev2 the next day and needed a hotfix. I learned that
> requirement reliability isn't universal across teams — now I ask about a team's
> requirement-validation process before assuming it, especially in my first few weeks somewhere new."

---

## Standing Answer Bank (from Week 3, still current)

- **Tell Me About Yourself (Technical, 90s)** and **(HR, 60s)** — unchanged, solid.
- **Why Leaving IBM** — unchanged.
- **Biggest Weakness** — unchanged.
- **Boredom/Loyalty** — unchanged.
- **Mentoring Story** — unchanged.
- **Influence Without Authority** — unchanged (this remains your teammate-disagreement story;
  keep it distinct from the new manager-disagreement story above — different question, don't merge them).

---

## Mock Score Trend

| Round | Score |
|---|---|
| R1 | 5.5/10 |
| R2 | 7.6/10 |
| R3 | 8.5/10 |
| Day 27 compressed technical+HR mock | ~6.9/10 (pulled down by 2 technical gaps, not HR — Q5/Q6 HR answers scored well) |

**HR-specific note:** across Week 4, HR answers have been consistently strong when rehearsed
(Why Hire You, Failure Story) and weaker when improvised fresh under pressure (first attempt at
Why Hire You on Day 23, first Disagreement answer). Pattern: your prepared material is
interview-ready; freshly-improvised answers need a first pass before they're solid — factor this
into how much new HR content to introduce this late in prep vs. deepening what's rehearsed.

---

*Generated after Day 28 | Week 4: Days 22-28*
*Next update: Day 35 (Week 5 complete)*
