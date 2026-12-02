package service; import dao.AdoptionDAO; import java.sql.SQLException;
public class AdoptionService { private AdoptionDAO dao=new AdoptionDAO();
 public void submit(int p,int u)throws SQLException{dao.submit(p,u);} public void list()throws SQLException{dao.list();}
 public void update(int id,String st)throws SQLException{if(!st.equals("APPROVED")&&!st.equals("REJECTED")){System.out.println("Use APPROVED or REJECTED.");return;}dao.update(id,st);}
}
