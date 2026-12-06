package com.slowquery.service;

import com.slowquery.dao.QueryDAO;
import com.slowquery.model.QueryInfo;

import java.sql.SQLException;
import java.util.List;

public class QueryService {
    private final QueryDAO queryDAO = new QueryDAO();

    public long fetchSlowQueryCount() throws SQLException {
        return queryDAO.getSlowQueryCount();
    }

    public List<QueryInfo> fetchTopExpensiveStatements() throws SQLException {
        return queryDAO.getTopExpensiveStatements();
    }
}
