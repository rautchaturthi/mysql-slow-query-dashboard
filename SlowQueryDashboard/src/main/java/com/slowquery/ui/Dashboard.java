package com.slowquery.ui;

import com.slowquery.model.QueryInfo;
import com.slowquery.service.QueryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Dashboard extends JFrame {
    private final QueryService service = new QueryService();
    private final JLabel slowCountValue = new JLabel("Loading...");
    private final JLabel status = new JLabel("Connecting to MySQL...");
    private final JLabel refreshedAt = new JLabel("Not refreshed yet");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Schema", "SQL statement digest", "Executions",
                    "Average (ms)", "Maximum (ms)", "Total (ms)"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };

    public Dashboard() {
        super("MySQL Slow Query Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JPanel header = new JPanel(new BorderLayout(10, 10));
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 0, 16));
        JLabel title = new JLabel("MySQL Performance Monitor");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        header.add(title, BorderLayout.NORTH);

        JPanel metrics = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        metrics.add(new JLabel("Server slow-query count:"));
        slowCountValue.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        metrics.add(slowCountValue);
        JButton refreshButton = new JButton("Refresh now");
        refreshButton.addActionListener(e -> refreshData());
        metrics.add(refreshButton);
        metrics.add(refreshedAt);
        header.add(metrics, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        JTable table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setRowHeight(24);
        table.getColumnModel().getColumn(0).setPreferredWidth(110);
        table.getColumnModel().getColumn(1).setPreferredWidth(560);
        for (int i = 2; i < 6; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(105);
        }
        add(new JScrollPane(table), BorderLayout.CENTER);

        status.setBorder(BorderFactory.createEmptyBorder(0, 16, 12, 16));
        add(status, BorderLayout.SOUTH);

        refreshData();
        new Timer(30_000, e -> refreshData()).start();
    }

    private void refreshData() {
        status.setText("Refreshing...");
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            private long slowCount;
            private List<QueryInfo> rows;
            private Exception error;

            @Override
            protected Void doInBackground() {
                try {
                    slowCount = service.fetchSlowQueryCount();
                    rows = service.fetchTopExpensiveStatements();
                } catch (SQLException ex) {
                    error = ex;
                }
                return null;
            }

            @Override
            protected void done() {
                if (error != null) {
                    status.setText("Database error: " + error.getMessage());
                    return;
                }
                slowCountValue.setText(Long.toString(slowCount));
                tableModel.setRowCount(0);
                for (QueryInfo q : rows) {
                    tableModel.addRow(new Object[]{
                            q.schema(), q.statement(), q.executions(),
                            format(q.averageMs()), format(q.maximumMs()), format(q.totalMs())
                    });
                }
                refreshedAt.setText("Last refreshed: " +
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                status.setText(rows.isEmpty()
                        ? "Connected. No statement digest data is available yet."
                        : "Connected. Showing five statements with highest total execution time.");
            }
        };
        worker.execute();
    }

    private String format(double value) {
        return String.format("%.3f", value);
    }
}
