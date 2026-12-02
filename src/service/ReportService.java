package service; import config.DBConnection; import java.sql.*;
public class ReportService { public void show()throws SQLException{
 String q="SELECT (SELECT COUNT(*) FROM pets),(SELECT COUNT(*) FROM pets WHERE availability='AVAILABLE'),(SELECT COUNT(*) FROM adoption_requests WHERE status='PENDING'),(SELECT COUNT(*) FROM rescue_cases WHERE case_status='OPEN'),(SELECT IFNULL(SUM(amount),0) FROM donations)";
 try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){if(r.next()){
 System.out.println("Total pets: "+r.getInt(1));System.out.println("Available pets: "+r.getInt(2));
 System.out.println("Pending adoption requests: "+r.getInt(3));System.out.println("Open rescue cases: "+r.getInt(4));
 System.out.println("Total donations: Rs. "+r.getDouble(5));}}
}}
