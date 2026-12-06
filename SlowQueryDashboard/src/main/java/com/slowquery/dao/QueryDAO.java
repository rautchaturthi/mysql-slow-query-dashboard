package com.slowquery.dao;

import com.slowquery.connection.DBConnection;
import com.slowquery.model.QueryInfo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class QueryDAO {

    // MySQL server-wide slow query counter since startup or last status reset.
    public long getSlowQueryCount() throws SQLException {
        String sql = "SHOW GLOBAL STATUS LIKE 'Slow_queries'";
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            return rs.next() ? Long.parseLong(rs.getString("Value")) : 0L;
        }
    }

    // Top five statement digests ranked by total accumulated execution time.
    public List<QueryInfo> getTopExpensiveStatements() throws SQLException {
        String sql =
                "SELECT SCHEMA_NAME, " +
                "COALESCE(DIGEST_TEXT, '<statement text unavailable>') AS DIGEST_TEXT, " +
                "COUNT_STAR, AVG_TIMER_WAIT / 1000000000 AS AVG_MS, " +
                "MAX_TIMER_WAIT / 1000000000 AS MAX_MS, " +
                "SUM_TIMER_WAIT / 1000000000 AS TOTAL_MS " +
                "FROM performance_schema.events_statements_summary_by_digest " +
                "WHERE COUNT_STAR > 0 " +
                "ORDER BY SUM_TIMER_WAIT DESC LIMIT 5";

        List<QueryInfo> results = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                results.add(new QueryInfo(
                        rs.getString("SCHEMA_NAME"),
                        rs.getString("DIGEST_TEXT"),
                        rs.getLong("COUNT_STAR"),
                        rs.getDouble("AVG_MS"),
                        rs.getDouble("MAX_MS"),
                        rs.getDouble("TOTAL_MS")
                ));
            }
        }
        return results;
    }
}
