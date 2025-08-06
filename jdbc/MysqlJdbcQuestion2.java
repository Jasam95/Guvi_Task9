package jdbc;
import java.sql.*;
import java.util.Arrays;
import java.util.List;

public class MysqlJdbcQuestion2 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost/w3schools";
        String user = "root";
        String passWord = "2001";
        List<Employee> employeeList = Arrays.asList(
                new Employee(101, "Jenny", 25, 10000),
                new Employee(102, "Jacky", 30, 20000),
                new Employee(103, "Joe", 20, 40000),
                new Employee(104, "John", 40, 80000),
                new Employee(105, "Shameer", 25, 90000)
        );
        //Connection to db}
        try (Connection conn = DriverManager.getConnection(url, user, passWord);) {

            // Prepare SQL insert statement
            String query = "INSERT INTO jdbc_employee_Task VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = conn.prepareStatement(query);

            // Use for-each loop to insert each employee
            for (Employee emp : employeeList) {
                preparedStatement.setInt(1, emp.empCode);
                preparedStatement.setString(2, emp.empName);
                preparedStatement.setInt(3, emp.empAge);
                preparedStatement.setInt(4, emp.eSalary);

            //Insert to db
                preparedStatement.executeUpdate();
            }
            System.out.println("All employee records inserted successfully using for-each loop.");

            // Prepare SQL Display statement
            String displayQuery = "SELECT * FROM  jdbc_employee_Task";
            preparedStatement= conn.prepareStatement(displayQuery);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("\n-----Inserted employee records-----");
            while(resultSet.next()){
                System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2) + " " +
                                   resultSet.getInt(3)+ " " + resultSet.getInt(4));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

