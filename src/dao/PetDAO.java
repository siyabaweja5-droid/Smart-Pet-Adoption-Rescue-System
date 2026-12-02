package dao;
import config.DBConnection;import java.sql.*;
public class PetDAO {
 public void add(String n,String s,String b,int a,String g,String h,int sh)throws SQLException{
  String q="INSERT INTO pets(pet_name,species,breed,age_years,gender,health_status,availability,shelter_id) VALUES(?,?,?,?,?,?,'AVAILABLE',?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setString(1,n);p.setString(2,s);p.setString(3,b);p.setInt(4,a);p.setString(5,g);p.setString(6,h);
   if(sh==0)p.setNull(7,Types.INTEGER);else p.setInt(7,sh);p.executeUpdate();
  }
 }
 public void list()throws SQLException{
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT pet_id,pet_name,species,breed,age_years,availability FROM pets")){
   System.out.println("ID | Name | Species | Breed | Age | Status");
   while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getString(3)+" | "+r.getString(4)+" | "+r.getInt(5)+" | "+r.getString(6));
  }
 }
 public void search(String k)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT pet_id,pet_name,species,breed,age_years,availability FROM pets WHERE pet_name LIKE ? OR species LIKE ? OR breed LIKE ?")){
   String v="%"+k+"%";p.setString(1,v);p.setString(2,v);p.setString(3,v);
   try(ResultSet r=p.executeQuery()){while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getString(3)+" | "+r.getString(4)+" | "+r.getInt(5)+" | "+r.getString(6));}
  }
 }
 public void status(int id,String status)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE pets SET availability=? WHERE pet_id=?")){
   p.setString(1,status);p.setInt(2,id);System.out.println(p.executeUpdate()==1?"Pet updated.":"Pet not found.");
  }
 }
 public void delete(int id)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM pets WHERE pet_id=?")){
   p.setInt(1,id);System.out.println(p.executeUpdate()==1?"Pet deleted.":"Pet not found.");
  }
 }
 public boolean available(int id)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT pet_id FROM pets WHERE pet_id=? AND availability='AVAILABLE'")){
   p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next();}
  }
 }
}
