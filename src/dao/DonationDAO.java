package dao;
import config.DBConnection;import java.sql.*;
public class DonationDAO {
 public void add(String donor,double amount,String purpose)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO donations(donor_name,amount,donation_date,purpose) VALUES(?,?,CURDATE(),?)")){
   p.setString(1,donor);p.setDouble(2,amount);p.setString(3,purpose);p.executeUpdate();System.out.println("Donation saved. Thank you!");
  }
 }
 public void list()throws SQLException{
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM donations")){
   while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | Rs."+r.getDouble(3)+" | "+r.getDate(4)+" | "+r.getString(5));
  }
 }
}
