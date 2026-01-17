package Data;
 
import java.sql.Connection;
import java.sql.DriverManager;
 
public class ViewEmpDB {
    private static Connection conn;
    public static Connection getConnection(){
        try{
            if(conn == null){
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroll_db","root","");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
