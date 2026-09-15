# Shikhar — Week 5 HR / Behavioral Answer Bank
### Kept separate from technical notes, per request
**Days 29–35**

---

## Decision With Incomplete Information — RAG Chunking Story (new, rehearsed)

> "When I built our first RAG chatbot, I didn't have deep experience with chunking strategies or
> how vector embeddings actually behave — I made a reasonable guess on chunk size, tested it with
> a few sample questions, saw good results, and rolled it out to the team. A few days later, we
> got feedback that answers were inaccurate for certain questions. I investigated and found the
> chunk size was too small — it was splitting sentences mid-context, so embeddings didn't capture
> full meaning. I increased the chunk size, reprocessed the data, and re-tested — accuracy
> improved significantly. The lesson: with incomplete information, my initial validation (a
> handful of manual test questions) wasn't representative enough — now I test with a broader,
> more realistic question set before rolling anything out, especially for AI-driven features
> where failure modes aren't always obvious upfront."

Status: rehearsed and delivered cleanly by Day 34/35 — ready to use as-is. Also doubles as a
second failure-story option if the primary (AI-agent-wrong-problem, 9.5/10) has already been used
earlier in the same panel loop — these are different enough in content (technical judgment gap
vs. stakeholder-validation gap) to use both across a multi-round process without repetition.

---

## Reference — Standing Answer Bank (unchanged from Week 3/4, still current)

- **Tell Me About Yourself (Technical 90s / HR 60s)** — unchanged.
- **Why Leaving IBM** — unchanged.
- **Biggest Weakness** — unchanged.
- **Boredom/Loyalty** — unchanged.
- **Mentoring Story** — unchanged.
- **Influence Without Authority** (teammate disagreement) — unchanged; keep distinct from the
  manager-disagreement story (Week 4).
- **Disagreement With Manager** (WFH-during-migration story) — unchanged, primary version.
- **Failure Story — primary** (AI agent, wrong problem, 9.5/10) — unchanged, lead with this one.
- **Failure Story / Incomplete Info — secondary** (RAG chunking, above) — new this week, use as
  second example or specifically for "incomplete information" framed questions.
- **Why Hire You Over Product-Company Candidate** — unchanged, scored 8.5/10 in Day 27 mock.

---

## Delivery Pattern Note (carried forward, still holding true)

Across Weeks 4-5: HR answers are consistently strong once rehearsed at least once, and
noticeably rougher on true first attempts (grammar, structure, missing the "so what"). This is
expected and not a concern this late in prep — the fix has been consistent: rebuild once, say it
out loud 3-5 times, and it locks in cleanly by the next check. Keep applying that same one-pass
rehearsal cycle to any new HR question introduced in Week 6.

---

## Mock Score Trend (updated)

| Round | Score |
|---|---|
| R1 | 5.5/10 |
| R2 | 7.6/10 |
| R3 | 8.5/10 |
| Day 27 compressed technical+HR mock | ~6.9/10 (technical gaps, HR portions scored well) |

No new full mock this week (Week 5 was concept-heavy: concurrency, Kafka advanced, DSA family
completion). **Recommend a full mock round in Week 6** now that concurrency/Kafka-advanced/binary-
search-on-answer are all consolidated — good time to stress-test retention across the full
breadth of material covered so far (Weeks 1-5).

---

*Generated after Day 35 | Week 5: Days 29-35*
*Next update: Day 42 (Week 6 complete)*
