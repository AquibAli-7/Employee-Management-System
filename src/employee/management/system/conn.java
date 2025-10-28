package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {

    Connection connection;
    Statement statement;

    public conn() {
        try{
           // class.forName(className: "com.mysql.cj.jdbc.driver");
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/employeemanagement","root","br01eg0201");
            statement=connection.createStatement(); // creates a Statement object from the connection. createStatement() allows you to execute SQL queries
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
