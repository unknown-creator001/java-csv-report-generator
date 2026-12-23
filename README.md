# CSV Report Generator

Beginner extension · import sample expenses, validate and deduplicate rows, aggregate decimal values and write a report.

## Starter branch

Implement the TODOs before consulting the reference. Tests intentionally fail until complete.

## Learning workflow

Use **starter** to implement the commented TODOs independently. **main** is the full reference. Read LEARNING.md and practice each milestone before looking at the solution. The supplied tests compile in starter but intentionally fail until implementation.

Requirements: Java 17+, Maven 3.9 recommended, Git, terminal/IDE.

    git clone https://github.com/unknown-creator001/java-csv-report-generator.git
    cd java-csv-report-generator
    git switch starter
    git switch -c my-learning

    mvn test
    mvn package
    java -cp target/classes learning.csv.App samples/expenses.csv out/report.csv
    cat out/report.csv

The input uses a restricted CSV format: id,category,amount. No quoting or embedded commas.

Use mvn verify to run the automated tests and create a build. GitHub Actions verifies main and compiles starter. Commit each completed milestone on your learning branch.

## Boundaries

No actual financial data. Limited deliberately to unquoted UTF-8 rows and five fixed categories. Full RFC-style CSV and very large files are extensions.

Educational use only, synthetic data only. Never deploy tutorial credentials or unauthenticated services to public networks.
