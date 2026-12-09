package activeRecord;

import java.sql.*;
import java.util.Properties;

public class DBConnection {

    private String userName = "root";
    private String password = "root";
    private String serverName = "127.0.0.1";
    private String portNumber = "3306";
    private static String dbName = "testpersonne";
    private String tableName = "personne";

    private static Connection instance;

    private DBConnection() throws SQLException {
            Properties connectionProps = new Properties();
            connectionProps.put("user", userName);
            connectionProps.put("password", password);
            String urlDB = "jdbc:mysql://" + serverName + ":";
            urlDB += portNumber + "/" + dbName;
            this.instance = DriverManager.getConnection(urlDB, connectionProps);
    }

    public Connection getConnection(){
        return this.instance;
    }


    public static synchronized Connection getInstance() throws SQLException {
        if (instance == null) {
            DBConnection newConnection = new DBConnection();
            instance = newConnection.getConnection();
        }
        return instance;
    }

    public static synchronized void setNomDB(String nomDB){
        if(nomDB!=null && nomDB !=dbName){
            dbName = nomDB;
            instance = null;
        }
    }
}
