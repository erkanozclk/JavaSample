package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class DBConnection {


    public static void main(String[] args) {
        // Replace these with your actual database credentials and URL
        String url = "jdbc:mysql://localhost:3306/your_database";
        String user = "your_username";
        String pass = "your_password";

        try (
                Connection connection = DriverManager.getConnection(url, user, pass);
                Statement statement = connection.createStatement(
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY
                );
                ResultSet resultSet = statement.executeQuery("SELECT * FROM countries");
        ) {
            // Move to the last row to get row count
            resultSet.last();
            int rowsCount = resultSet.getRow();
            System.out.println("Number of rows: " + rowsCount);

            // Move cursor before first row to iterate from beginning
            resultSet.beforeFirst();

            // Iterate through the result set and print data
            while (resultSet.next()) {
                System.out.println(
                        resultSet.getString(1) + "-" +
                                resultSet.getString("country_name") + "-" +
                                resultSet.getInt("region_id")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
