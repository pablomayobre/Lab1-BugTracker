import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        Connection c = null;
        /* try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.exit(0);
        } */

        try {
            String url = "jdbc:postgresql://localhost/bugtracker?user=pablo&password=laboratorio1";
            c = DriverManager.getConnection(url);
            c.setAutoCommit(false);
        } catch (SQLException e) {
            e.printStackTrace();
            System.exit(0);
        }

        try {
            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ID: ").append(rs.getInt("id"))
                  .append(", Username: ").append(rs.getString("username"))
                  .append(", First Name: ").append(rs.getString("first_name"))
                  .append(", Last Name: ").append(rs.getString("last_name"))
                  .append(", Email: ").append(rs.getString("email"));
                System.out.println(sb.toString());
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                c.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
