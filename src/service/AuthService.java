package service; import dao.UserDAO;
import model.User; 
import java.sql.SQLException;
public class AuthService 
{ private UserDAO dao=new UserDAO();
 public boolean register(String n,String e,String ph,String u,String p)throws SQLException{return dao.register(n,e,ph,u,p);}
 public User login(String u,String p)throws SQLException{return dao.login(u,p);}
}
