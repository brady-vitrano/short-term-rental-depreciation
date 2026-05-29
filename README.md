# Short-Term Rental Depreciation Calculator

A free calculator for first-year **bonus depreciation** and **accelerated MACRS
depreciation** on short-term rental property, exposed as a small Java + Spring
Boot REST service.

## How this was built

Every artifact in this repository — the specifications, the Spring Boot service,
and its passing test suite — was produced from a **single natural-language
prompt**:

> Create me a new set of spec sets, generate in Java spring and perform
> integration tests on running server. An app to do bonus depreciation and
> accelerated depreciation on short term rentals.

The initial generation produced:

| Metric | Value |
|---|---|
| Prompts written by a human | **1** |
| Structured specifications produced | **17** |
| Java source files generated | **29** (23 main + 6 test) |
| Lines of Java | **936** |
| Tests, all passing | **6** |
| Generation passes to a working, tested server | **1** |
| Model calls | **7** |
| Time to generate (single pass) | **~2 minutes** |
| Tokens consumed (input + output) | **~466K** (~23K of it generated output) |
| Approx. cost to generate | **~$1.50** |

The headline numbers above are that first single-pass generation. The repository
has since gained one more scenario (see **Adding a scenario** below), so it now
contains **18** specifications and **30** Java files (23 main + 7 test) with
**7** passing tests — count them in `specs/` and `app/src/` yourself. The time,
token, and cost figures are from measured runs; the generative step is
non-deterministic, so expect modest run-to-run variance.

## Adding a scenario without rewriting the app

Later, a new case was added: an investor who **elects out** of bonus
depreciation under §168(k)(7), so 0% bonus applies and the full short-life basis
is recovered through accelerated MACRS instead. The only human edit was a single
new specification file
(`specs/no-bonus-election-projection.scenario.nlspec.yaml`); the build was then
re-run, reusing the previous output.

Because the generator diffs against the prior build, it regenerated **only the
one new test**. The four existing scenario tests and every line of service code
were left untouched.

| Metric | Full initial build | Adding one scenario |
|---|---|---|
| Human edits | 1 prompt | 1 spec file |
| Model calls | 7 | **1** |
| Time | ~2 minutes | **~66 seconds** |
| Tokens (input + output) | ~466K | **~77K** |
| Approx. cost | ~$1.50 | **~$0.24** |

Incremental changes cost a fraction of a full rebuild because only the seam that
actually changed is regenerated.

## Worked scenarios

These are the exact inputs and outputs asserted by the test suite
(`app/src/test`). All money values are cent-accurate.

| Scenario | Tax year | Bonus % | Recovery (yrs) | Real-property dep. | Bonus dep. | Accelerated MACRS | **Total first-year** |
|---|---|---|---|---|---|---|---|
| Full bonus | 2026 | 100% | 27.5 | $9,090.91 | $120,000.00 | $0.00 | **$129,090.91** |
| Transient (39-yr) | 2026 | 100% | 39 | $6,410.26 | $120,000.00 | $0.00 | **$126,410.26** |
| 60% election | 2025 | 60% | 27.5 | $9,090.91 | $72,000.00 | $9,600.00 | **$90,690.91** |
| 40% transition | 2025 | 40% | 27.5 | $9,090.91 | $48,000.00 | $14,400.00 | **$71,490.91** |
| Elected out (§168(k)(7)) | 2025 | 0% | 27.5 | $9,090.91 | $0.00 | $24,000.00 | **$33,090.91** |

All five assume a $500,000 real-property basis, a $120,000 qualified short-life
basis, a 0.5 first-year proration, and a 20% first-year MACRS rate on the
short-life basis remaining after bonus.

## How the math works

| Output | Formula |
|---|---|
| Real-property depreciation | `realPropertyBasis / recoveryYears * firstYearProration` |
| Bonus depreciation | `qualifiedShortLifeBasis * bonusPercentage` |
| Remaining short-life basis | `qualifiedShortLifeBasis * (1 - bonusPercentage)` |
| Accelerated MACRS depreciation | `qualifiedShortLifeBasis * (1 - bonusPercentage) * acceleratedMacrsRate` |
| Total first-year depreciation | real-property + bonus + accelerated MACRS |

Recovery period is 27.5 years for residential rental property and 39 years for
transient/nonresidential lodging. The 100% / 60% / 40% bonus percentages
correspond to the IRC §168(k) rates referenced in the spec set (100% for
qualified property acquired after January 19, 2025; a 60% election for certain
longer-production-period property and aircraft; and a 40% transition rate).

## Run it

You do **not** need a JDK installed up front — the Gradle wrapper auto-provisions
JDK 21 on first build. (If you prefer your own, install a Java 21 JDK.)

### Build and test

```bash
cd app
./gradlew test
```

### Start the server

```bash
cd app
./gradlew bootRun
# listens on http://localhost:8080
```

Or with Docker:

```bash
cd app
docker compose up --build
```

### Health check

```bash
curl http://localhost:8080/healthz
# {"status":"UP"}
```

## API

### Calculate a projection

```bash
curl -s -X POST http://localhost:8080/depreciation/short-term-rental-projections \
  -H 'Content-Type: application/json' \
  -d '{
    "projectionId": "str-proj-100",
    "propertyId": "str-cabin-1",
    "taxYear": "2026",
    "realPropertyBasis": "500000.00",
    "realPropertyRecoveryYears": "27.5",
    "firstYearProration": "0.5",
    "qualifiedShortLifeBasis": "120000.00",
    "bonusPercentage": "1.0",
    "acceleratedMacrsRate": "0.2"
  }'
```

Response:

```json
{
  "projectionId": "str-proj-100",
  "propertyId": "str-cabin-1",
  "taxYear": "2026",
  "realPropertyBasis": 500000.00,
  "realPropertyRecoveryYears": 27.5,
  "firstYearProration": 0.5,
  "qualifiedShortLifeBasis": 120000.00,
  "bonusPercentage": 1.0,
  "acceleratedMacrsRate": 0.2,
  "realPropertyDepreciation": 9090.91,
  "bonusDepreciation": 120000.00,
  "remainingShortLifeBasis": 0.00,
  "acceleratedMacrsDepreciation": 0.00,
  "totalFirstYearDepreciation": 129090.91
}
```

### Fetch a saved projection

```bash
curl http://localhost:8080/depreciation/projections/str-proj-100
```

### List a property's projections

```bash
curl http://localhost:8080/depreciation/properties/str-cabin-1/projections
```

> Projections are stored in memory and reset when the server restarts.

## Repository layout

```
specs/   18 structured specifications (the input)
app/     the generated Spring Boot service + tests (the output)
```

## Disclaimer

**This is not legal or tax advice.** This calculator is for educational and
illustrative purposes only. Depreciation rules, bonus-depreciation percentages,
and recovery periods depend on facts specific to your property and on current
tax law, which changes. Consult a qualified tax professional before relying on
any figure produced here.
