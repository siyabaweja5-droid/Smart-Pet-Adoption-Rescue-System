package service; import dao.PetDAO; import java.sql.SQLException;
public class PetService { private PetDAO dao=new PetDAO();
 public void add(String n,String s,String b,int a,String g,String h,int sh)throws SQLException{dao.add(n,s,b,a,g,h,sh);}
 public void list()throws SQLException{dao.list();} public void search(String k)throws SQLException{dao.search(k);}
 public void update(int id,String st)throws SQLException{dao.status(id,st);} public void delete(int id)throws SQLException{dao.delete(id);}
 public boolean available(int id)throws SQLException{return dao.available(id);}
}
