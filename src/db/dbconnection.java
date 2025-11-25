package db;
import java.sql.*;
public class dbconnection{
    private static final String URL="jdbc:mysql://localhost:3306/demo";
    private static final String USER="root";
    private static final String PASS="viknesh2004";
    static{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static Connection getcon() throws Exception{
        return DriverManager.getConnection(URL,USER,PASS);
    }

}
