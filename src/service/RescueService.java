package service; import dao.RescueDAO; import java.sql.SQLException;
public class RescueService { private RescueDAO dao=new RescueDAO();
 public void report(String d,String l,String by)throws SQLException{dao.add(d,l,by);} public void list()throws SQLException{dao.list();}
}
