package dao;
import config.DBConnection; import java.sql.*;
public class UserDAO {
 public boolean register(String n,String e,String ph,String u,String pw)throws SQLException{
  String q="INSERT INTO users(full_name,email,phone,username,password,role) VALUES(?,?,?,?,?,'ADOPTER')";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setString(1,n);p.setString(2,e);p.setString(3,ph);p.setString(4,u);p.setString(5,pw);return p.executeUpdate()==1;
  }
 }
 public model.User login(String u,String pw)throws SQLException{
  String q="SELECT * FROM users WHERE username=? AND password=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   p.setString(1,u);p.setString(2,pw);try(ResultSet r=p.executeQuery()){
    if(!r.next())return null;
    int id=r.getInt("user_id");String n=r.getString("full_name"),e=r.getString("email"),ph=r.getString("phone");
    String un=r.getString("username"),pass=r.getString("password"),role=r.getString("role");
    if("ADMIN".equals(role))return new model.Admin(id,n,e,ph,un,pass);
    return new model.Adopter(id,n,e,ph,un,pass);
   }
  }
 }
}
