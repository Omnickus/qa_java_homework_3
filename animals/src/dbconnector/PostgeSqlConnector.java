package dbconnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostgeSqlConnector implements IDBConnector {

    String jdbcUrl;
    String username;
    String password;

    public PostgeSqlConnector() {
        this.jdbcUrl = "jdbc:postgresql://localhost:5432/animals";
        this.username = "postgres";
        this.password = "postgres";
    }

    public Connection connect() {
        try {
            Connection connection = DriverManager.getConnection(this.jdbcUrl, this.username, this.password);
            return connection;
        } catch (SQLException e) {
            System.err.println("Ошибка при подключении к базе данных: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Map<String, Object>> executeSelect(String query) {
        List<Map<String, Object>> resultList = new ArrayList<>();

        try {
            Connection connection = this.connect();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    Object value = resultSet.getObject(i);
                    row.put(columnName, value);
                }
                resultList.add(row);
            }
            connection.close();
        } catch (SQLException e) {
            System.err.println("Ошибка при выполнении SELECT: " + e.getMessage());
            e.printStackTrace();
        }
        return resultList;
    }

    @Override
    public void executeInsertOrUpdateOrDelete(String query) {
        try {
            Connection connection = this.connect();
            Statement statement = connection.createStatement();
            statement.executeUpdate(query);
            connection.close();
        } catch (SQLException e) {
            System.err.println("Ошибка при выполнении INSERT: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
