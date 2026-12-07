package util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DBConnector implements AutoCloseable{
    private Connection conn;

    public void connect(String url) throws SQLException {
        conn = DriverManager.getConnection(url);
    }

    public Connection getConnection() {
        return this.conn;
    }

    @Override
    public void close() throws SQLException {
        if (conn != null) {
            conn.close();
        }
    }
}
