import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        //connect
        String username = "postgres";
        String password = "spongebob123";
        String url = "jdbc:postgresql://localhost:5432/java_db";

        //try with resource to connect with database
        try(Connection connection = DriverManager.getConnection(url, username, password)){
            System.out.println(
                    "Successfully connected to database."
            );
        //create query to read or manipulate data
        //psql -U postgres
        //enter password
        // '\l' for database list
        // '\c <db_name>' to connect to database
        // '\d' to see table list
        //Enter your query to CREATE, READ, UPDATE, and DELETE
        // native query -> SELECT * FROM users WHERE id = 1;
        // native query can cause SQL Injection
        // to prevent this you can use preparedStatement
        // preparedStatement -> SELECT * FROM users WHERE id = ?, id;

        String insertQuery = "INSERT INTO users (id, name, amount) VALUES (?, ?, ?)";
        String readQuery = "SELECT * FROM users";

        // use try catch statement
        try(
//                PreparedStatement insertPS = connection.prepareStatement(insertQuery);
                PreparedStatement readPS = connection.prepareStatement(readQuery);
//                Scanner  scanner = new Scanner(System.in);
                ){
//            CREATE
//            System.out.println("Insert data:");
//            System.out.println("Insert ID: ");
//            insertPS.setInt(1, scanner.nextInt());
//            System.out.println("Insert Name: ");
//            scanner.nextLine();
//            insertPS.setString(2, scanner.nextLine());
//            System.out.println("Insert Amount: ");
//            insertPS.setFloat(3, scanner.nextFloat());

//            READ
            try(
                    ResultSet resultSet = readPS.executeQuery();
                    ){
                while(resultSet.next()){
                    System.out.println(resultSet.getInt("id") +
                            " | " + resultSet.getString("name") +
                            " | " + resultSet.getFloat("amount")
                    );
                }
            }

            // With executeUpdate -> Return integer -> can be used to get info how many rows have been affected
//            int rowsAffected = insertPS.executeUpdate();
//            System.out.println("Inserted data, " + rowsAffected + " rows affected.");

            // With execute -> return boolean -> can be used in if statement
//            boolean execute = insertPS.execute();
//            if(execute)
//                System.out.println("Successfully executed query.");
//             else
//                 System.out.println("Failed to execute query.");

//            try(ResultSet resultSet = insertPS.executeQuery()){
//                if(resultSet.next()){
//                    System.out.println("Successfully added " +
//                            resultSet.getString("name") +
//                            ", With the Amount: " + resultSet.getFloat("amount") +
//                            " to database.");
//                }
//            }
        } catch (SQLException ex) {
            System.out.println("Error in inserting users: " + ex.getMessage());
        }
        } catch (SQLException e) {
            System.out.println("Connection Failed!" + e.getMessage());
        }
    }
}
