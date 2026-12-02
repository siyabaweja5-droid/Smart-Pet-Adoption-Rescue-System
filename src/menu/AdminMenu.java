package menu;
import service.*;import dao.*;import java.sql.SQLException;
public class AdminMenu {
 private PetService pets=new PetService();private AdoptionService adoptions=new AdoptionService();private RescueService rescues=new RescueService();
 private DonationService donations=new DonationService();private ReportService reports=new ReportService();
 private ShelterDAO shelters=new ShelterDAO();private MedicalRecordDAO medical=new MedicalRecordDAO();
 public void show(){int c;do{
 System.out.println("\n--- ADMIN MENU ---\n1.Add pet\n2.List pets\n3.Search pets\n4.Update pet status\n5.Delete pet\n6.Add shelter\n7.List shelters\n8.List adoption requests\n9.Update adoption request\n10.List rescue cases\n11.Add medical record\n12.List medical records\n13.Add donation\n14.List donations\n15.Summary report\n0.Logout");
 c=InputHelper.number("Choice: ");try{switch(c){
 case 1:pets.add(InputHelper.text("Name: "),InputHelper.text("Species: "),InputHelper.text("Breed: "),InputHelper.number("Age: "),InputHelper.text("Gender: "),InputHelper.text("Health: "),InputHelper.number("Shelter ID (0 none): "));break;
 case 2:pets.list();break;case 3:pets.search(InputHelper.text("Keyword: "));break;
 case 4:pets.update(InputHelper.number("Pet ID: "),InputHelper.text("Status AVAILABLE/ADOPTED/UNDER_TREATMENT: ").toUpperCase());break;
 case 5:pets.delete(InputHelper.number("Pet ID: "));break;
 case 6:shelters.add(InputHelper.text("Name: "),InputHelper.text("Address: "),InputHelper.text("Phone: "),InputHelper.number("Capacity: "));break;
 case 7:shelters.list();break;case 8:adoptions.list();break;
 case 9:adoptions.update(InputHelper.number("Request ID: "),InputHelper.text("APPROVED/REJECTED: ").toUpperCase());break;
 case 10:rescues.list();break;
 case 11:medical.add(InputHelper.number("Pet ID: "),InputHelper.text("Treatment: "),InputHelper.text("Vet: "),InputHelper.text("Notes: "));break;
 case 12:medical.list();break;case 13:donations.add(InputHelper.text("Donor: "),InputHelper.amount("Amount: "),InputHelper.text("Purpose: "));break;
 case 14:donations.list();break;case 15:reports.show();break;case 0:System.out.println("Logged out.");break;default:System.out.println("Invalid choice.");
 }}catch(SQLException e){System.out.println("Database error: "+e.getMessage());}}while(c!=0);}
}
