package menu;
import java.util.Scanner;
public class InputHelper {
 private static final Scanner in=new Scanner(System.in);
 public static String text(String p){System.out.print(p);return in.nextLine().trim();}
 public static int number(String p){while(true){try{return Integer.parseInt(text(p));}catch(NumberFormatException e){System.out.println("Enter a valid number.");}}}
 public static double amount(String p){while(true){try{return Double.parseDouble(text(p));}catch(NumberFormatException e){System.out.println("Enter a valid amount.");}}}
}
