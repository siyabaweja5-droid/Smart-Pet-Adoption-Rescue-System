package dao;
import config.DBConnection;import java.sql.*;
public class RescueDAO {
 public void add(String d,String l,String by)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO rescue_cases(animal_description,rescue_location,reported_by,rescue_date,case_status) VALUES(?,?,?,CURDATE(),'OPEN')")){
   p.setString(1,d);p.setString(2,l);p.setString(3,by);p.executeUpdate();System.out.println("Rescue case recorded.");
  }
 }
 public void list()throws SQLException{
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM rescue_cases")){
   while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getString(3)+" | "+r.getDate(5)+" | "+r.getString(6));
  }
 }
}
