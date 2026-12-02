package dao;
import config.DBConnection;import java.sql.*;
public class AdoptionDAO {
 public void submit(int pet,int adopter)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO adoption_requests(pet_id,adopter_id,request_date,status) VALUES(?,?,CURDATE(),'PENDING')")){
   p.setInt(1,pet);p.setInt(2,adopter);p.executeUpdate();System.out.println("Adoption request submitted.");
  }
 }
 public void list()throws SQLException{
  String q="SELECT a.request_id,p.pet_name,u.full_name,a.request_date,a.status FROM adoption_requests a JOIN pets p ON a.pet_id=p.pet_id JOIN users u ON a.adopter_id=u.user_id";
  try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){
   while(r.next())System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getString(3)+" | "+r.getDate(4)+" | "+r.getString(5));
  }
 }
 public void update(int id,String status)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE adoption_requests SET status=? WHERE request_id=?")){
   p.setString(1,status);p.setInt(2,id);if(p.executeUpdate()==1){
    if("APPROVED".equals(status))try(PreparedStatement x=c.prepareStatement("UPDATE pets SET availability='ADOPTED' WHERE pet_id=(SELECT pet_id FROM adoption_requests WHERE request_id=?)")){
     x.setInt(1,id);x.executeUpdate();
    }System.out.println("Request updated.");
   }else System.out.println("Request not found.");
  }
 }
}
