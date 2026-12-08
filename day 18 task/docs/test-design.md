# Test design table – Loan Rules (sample rules)

| Rule | Positive | Negative | Boundary / edge |
|---|---|---|---|
| Age 21–60 | 30 | 20 / 61 | 21 and 60 |
| Income positive | 50,000 | 0 | smallest positive amount |
| EMI / income ≤ 40% | 20,000 / 50,000 | 20,001 / 50,000 | exactly 40% |
| Credit score 300–900; eligibility ≥650 | 750 | 649; invalid 299/901 | 650, 749, 750 |
| Employed | employed | unemployed | boolean transition |
| Existing loans <3 | 2 | 3 | 0 and 2 |

# Coverage note
Line coverage shows which executable lines ran. It does not prove assertions are meaningful, requirements complete, concurrency safe, or every input combination correct. Branch coverage and mutation testing provide additional evidence.
