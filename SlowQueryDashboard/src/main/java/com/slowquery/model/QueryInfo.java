package com.slowquery.model;

public record QueryInfo(
        String schema,
        String statement,
        long executions,
        double averageMs,
        double maximumMs,
        double totalMs
) { }
