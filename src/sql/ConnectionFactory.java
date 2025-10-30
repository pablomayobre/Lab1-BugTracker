package sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConnectionFactory {
    private static Connection instance;


    public static Connection getConnection() throws ConnectionException {
        if (instance == null) {
            try {
                Class.forName("org.postgresql.Driver");
            } catch (ClassNotFoundException e) {
                throw new ConnectionException("Error al cargar el driver de PostgreSQL");
            }

            try {
                String url = "jdbc:postgresql://localhost/bugtracker?user=pablo&password=laboratorio1";
                instance = DriverManager.getConnection(url);
                instance.setAutoCommit(true);
            } catch (SQLException e) {
                throw new ConnectionException("Error al conectar a la base de datos");
            }
        } else {
            try {
                if (instance.isValid(10)) {
                    return instance;
                } else {
                    instance.close();
                    instance = null;
                    return getConnection();
                }
            } catch (SQLException e) {
                instance = null;
                return getConnection();
            }
        }
        return instance;
    }
}