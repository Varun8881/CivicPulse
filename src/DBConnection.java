import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection{

    private static final String URL=
            "jdbc:mysql://localhost:3306/civicpulse";

    private static final String USER="root";

    private static final String PASSWORD="varun@123";


    public static Connection connect()throws Exception{


        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con=
                DriverManager.getConnection(
                        URL,
                        USER,
                        PASSWORD
                );


        return con;

    }

}