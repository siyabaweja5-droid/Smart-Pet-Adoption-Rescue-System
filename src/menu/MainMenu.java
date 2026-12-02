package menu;
import service.AuthService;import service.PetService;import model.User;import java.sql.SQLException;
public class MainMenu {
 private AuthService auth=new AuthService();
 public void show(){int c;do{
 System.out.println("\n======================================\nSMART PET ADOPTION & RESCUE SYSTEM\n======================================\n1.Register adopter\n2.Login\n3.View pets\n0.Exit");
 c=InputHelper.number("Choice: ");try{switch(c){
 case 1:boolean ok=auth.register(InputHelper.text("Full name: "),InputHelper.text("Email: "),InputHelper.text("Phone: "),InputHelper.text("Username: "),InputHelper.text("Password: "));
 System.out.println(ok?"Registration successful.":"Registration failed.");break;
 case 2:User u=auth.login(InputHelper.text("Username: "),InputHelper.text("Password: "));
 if(u==null)System.out.println("Invalid login.");else if("ADMIN".equals(u.getRole()))new AdminMenu().show();else new UserMenu(u).show();break;
 case 3:new PetService().list();break;case 0:System.out.println("Goodbye.");break;default:System.out.println("Invalid choice.");
 }}catch(SQLException e){System.out.println("Database error: "+e.getMessage()+"\nCheck MySQL, schema and DBConnection credentials.");}}while(c!=0);}
}
