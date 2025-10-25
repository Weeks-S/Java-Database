import java.sql.*;

public class DatabaseTransaction {
    public static void main(String[] args) {
        String username = "postgres";
        String password = "spongebob123";
        String url = "jdbc:postgresql://localhost:5432/java_db";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, username, password);
            conn.setAutoCommit(false);

            float amount = 1_500_000.5f;

            String sender = "UPDATE users SET amount = ? WHERE id = ?";
            PreparedStatement pstmtSender = conn.prepareStatement(sender);
            pstmtSender.setFloat(1,  amount);
            pstmtSender.setInt(2, 3);

            String receiver = "UPDATE users SET amount = ? WHERE id = ?";
            PreparedStatement pstmtReceiver = conn.prepareStatement(receiver);
            pstmtReceiver.setFloat(1, amount);
            pstmtReceiver.setInt(2, 2);

            pstmtSender.executeUpdate();
            pstmtReceiver.executeUpdate();

            conn.commit();
            System.out.println("Transaction successful!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());

            try {
                if(conn != null) {
                    conn.rollback();
                }
            }catch (SQLException e1) {
                System.out.println(e1.getMessage());
                e1.printStackTrace();
            }
            e.printStackTrace();
        }finally {
            try {
                if(conn != null) {
                    conn.close();
                    System.out.println("Connection closed!");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
