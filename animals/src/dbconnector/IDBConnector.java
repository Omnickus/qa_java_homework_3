package dbconnector;

import java.sql.Connection;
import java.util.List;
import java.util.Map;


public interface IDBConnector {

    public Connection connect();
    public List<Map<String, Object>> executeSelect(String query);
    public void executeInsertOrUpdateOrDelete(String query);
}
