# Beginner extension — CSV processing

## Study first
Path describes a location; Files opens resources; BufferedReader reads one line at a time. A HashSet detects duplicate IDs and EnumMap associates each category with a total. BigDecimal preserves decimal accuracy. Streams reduce values to a single total. Maven manages compilation and test dependencies; JUnit separates test cases.

## Milestones
1. Read samples/expenses.csv. Understand header and restricted CSV contract. Implement read so missing or wrong headers fail rather than silently shifting columns.
2. Parse and validate each row. Reject missing fields, invalid IDs/categories/nonpositive amounts, invalid precision and duplicate valid IDs. Do not consume the ID on a failed row. Continue other rows. Use try-with-resources.
3. Aggregate with Map.merge and write a deterministic report. Test sample: accepted 4, rejected 2, total 28.20. Use exact arithmetic; no doubles for money.
4. Run mvn test. Add cases for an empty file, empty category, blank line and missing file. Debug by stepping through one rejected row.
5. Independent extensions: date column and date-range filter, proper quoted CSV via a library, per-category record counts, atomic output via temporary file, streaming reject file.

## Completion gate
- [ ] Explain Path versus File, buffered reading and try-with-resources.
- [ ] Explain set uniqueness, Map.merge and why BigDecimal is immutable.
- [ ] Produce the sample report and pass tests.
- [ ] Implement one extension without copying main.

Run with synthetic inputs; no real personal information.
