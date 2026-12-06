# MySQL Slow Query Dashboard

Java 21 + Swing + JDBC desktop dashboard for MySQL Performance Schema.

## Features
- Displays MySQL's server-wide `Slow_queries` status counter.
- Displays the top five statement digests by accumulated execution time.
- Shows execution count, average, maximum, and total execution time.
- Refreshes automatically every 30 seconds; includes manual refresh.
- Builds an executable shaded JAR using Maven.

## Requirements
- JDK 21+
- Maven 3.9+
- MySQL Server 8.0+
- A MySQL account permitted to read Performance Schema and global status.

## Configure credentials
Set environment variables in IntelliJ Run > Edit Configurations > Application > Environment variables:
- `DB_PASSWORD` (required)
- `DB_USER` (optional; defaults to `root`)
- `DB_URL` (optional; defaults to `jdbc:mysql://localhost:3306/performance_schema?serverTimezone=UTC`)

Do not commit passwords to GitHub.

## Run
1. Open this folder as a Maven project in IntelliJ.
2. Reload Maven.
3. Set `DB_PASSWORD` in the Main run configuration.
4. Run `com.slowquery.Main`.

## Build executable JAR
Run `mvn clean package`. The executable JAR is:
`target/slow-query-dashboard.jar`

## Metric definitions
- `Slow_queries` is a server-wide status counter since server startup or its last reset. It is not limited to queries issued by this dashboard.
- `events_statements_summary_by_digest` aggregates statement statistics by schema and digest.
- The top-five table is ranked by `SUM_TIMER_WAIT` (total accumulated execution time), not by maximum single execution time.
- Performance Schema timer values are in picoseconds; dividing by 1,000,000,000 converts them to milliseconds.
- Statement digest rows are aggregated summaries, not a chronological list of individual slow-query log entries.

## Data notes
Performance Schema statement instruments and consumers must be enabled for useful digest data. An idle database may initially show few rows; execute normal SQL workload to populate summaries. The application displays actual MySQL statistics and does not fabricate sample metrics.
