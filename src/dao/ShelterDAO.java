package dao;
import config.DBConnection;import java.sql.*;
public class ShelterDAO {
 public void add(String n,String a,String ph,int cap)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO shelters(shelter_name,address,phone,capacity) VALUES(?,?,?,?)")){
   p.setString(1,n);p.setString(2,a);p.setString(3,ph);p.setInt(4,cap);p.executeUpdate();System.out.println("Shelter added.");
  }
 }
 public void list()throws SQLException{
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM shelters")){
   while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getString(3)+" | Capacity: "+r.getInt(5));
  }
 }
}
