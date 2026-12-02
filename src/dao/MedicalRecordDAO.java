package dao;
import config.DBConnection;import java.sql.*;
public class MedicalRecordDAO {
 public void add(int pet,String treatment,String vet,String notes)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO medical_records(pet_id,visit_date,treatment,veterinarian,notes) VALUES(?,CURDATE(),?,?,?)")){
   p.setInt(1,pet);p.setString(2,treatment);p.setString(3,vet);p.setString(4,notes);p.executeUpdate();System.out.println("Medical record added.");
  }
 }
 public void list()throws SQLException{
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM medical_records")){
   while(r.next())System.out.println(r.getInt(1)+" | Pet ID "+r.getInt(2)+" | "+r.getDate(3)+" | "+r.getString(4)+" | "+r.getString(5)+" | "+r.getString(6));
  }
 }
}
