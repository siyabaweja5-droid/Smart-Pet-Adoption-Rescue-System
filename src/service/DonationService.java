package service; import dao.DonationDAO; 
import java.sql.SQLException;
public class DonationService
{ 
    private DonationDAO dao=new DonationDAO();
 public void add(String d,double a,String p)
 throws SQLException
 {if(a<=0)
    {System.out.println("Amount must be positive.");
 return;
}
 dao.add(d,a,p);
}
 public void list()throws SQLException
 {dao.list();

 }
}
