package menu;
import model.User;import service.*;import java.sql.SQLException;
public class UserMenu {
 private User user; private PetService pets=new PetService();private AdoptionService adoptions=new AdoptionService();private RescueService rescues=new RescueService();
 public UserMenu(User u){user=u;}
 public void show(){int c;do{
 System.out.println("\n--- ADOPTER MENU ---\n1.View pets\n2.Search pets\n3.Apply for adoption\n4.Report rescue case\n0.Logout");
 c=InputHelper.number("Choice: ");try{switch(c){
 case 1:pets.list();break;case 2:pets.search(InputHelper.text("Search: "));break;
 case 3:int id=InputHelper.number("Pet ID: ");if(pets.available(id))adoptions.submit(id,user.getId());else System.out.println("Pet is unavailable.");
 break;case 4:rescues.report(InputHelper.text("Animal description: "),InputHelper.text("Location: "),user.getName());break;
 case 0:System.out.println("Logged out.");break;default:System.out.println("Invalid choice.");
 }}catch(SQLException e){System.out.println("Database error: "+e.getMessage());}}while(c!=0);}
}
