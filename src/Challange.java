import java.sql.*;

public class Challange {
    public static void main(String[] args) {
        String username = "postgres";
        String password = "spongebob123";
        String url = "jdbc:postgresql://localhost:5432/cashflow_db";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, username, password);
            conn.setAutoCommit(false);

            readAll(conn);
            try(Statement st = conn.createStatement();) {
                String create = "CREATE  TABLE  cashflow (" +
                        "id INTEGER PRIMARY KEY ," +
                        "type VARCHAR(10) NOT NULL," +
                        "description VARCHAR(255)," +
                        "amount NUMERIC(12, 2) NOT NULL," +
                        "created_at TIMESTAMP DEFAULT  CURRENT_TIMESTAMP)";
                st.executeUpdate(create);
            }catch(SQLException e){
                System.out.println("There was an error trying to create the table");
                System.out.println(e.getMessage());
            }

            //input
            input(conn, 3, "Expense", "Sewa ↄ⅃", 1_000_000);

            readAll(conn);

            try (Statement st = conn.createStatement()){
                String update = "UPDATE cashflow SET amount = 6_500_000 WHERE id = 1";
                st.executeUpdate(update);
            }

            try (Statement st = conn.createStatement();){
            String delete = "DELETE FROM cashflow WHERE id = 3";
            st.executeUpdate(delete);
            }

            readAll(conn);

            conn.commit();
            System.out.println("Transaction successful!");
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                }
            }
            System.out.println("SQLException: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("Connection closed!");
                } catch (SQLException ex) {
                    System.out.println(ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }
    }

    static void readAll(Connection conn) throws SQLException {
        Statement st = conn.createStatement();
        String read = "SELECT * FROM cashflow";
        try (
                ResultSet rs = st.executeQuery(read);
        ) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                String description = rs.getString("description");
                float amount = rs.getFloat("amount");
                String created_at = rs.getString("created_at");
                System.out.println(id + " | " + type + " | " + description + " | " + amount + " | " + created_at);
            }
            System.out.println("All records read!");
            System.out.println("=============================================================================================================");
        } catch (SQLException ex) {
            System.out.println("SQL Error!");
        }
    }

    static void input(Connection conn, int id, String type, String desc, int amount) throws SQLException {
        String input = "INSERT INTO cashflow (id, type, description, amount)" +
                "VALUES (?, ?, ?, ?)";
        try(
                PreparedStatement pstmt = conn.prepareStatement(input);
        ) {

            //Input 1
            pstmt.setInt(1, id);
            pstmt.setString(2, type);
            pstmt.setString(3, desc);
            pstmt.setFloat(4, amount);
            pstmt.executeUpdate();

        } catch(SQLException ex) {
            System.out.println("Data already exists");
        }
    }
}
