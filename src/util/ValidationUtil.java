package util;
import exception.InvalidInputException;
public class ValidationUtil {
 public static String text(String value,String field) throws InvalidInputException {
  if(value==null || value.trim().isEmpty()) throw new InvalidInputException(field+" cannot be empty");
  return value.trim();
 }
 public static int positiveInt(String value,String field) throws InvalidInputException {
  try { int n=Integer.parseInt(value); if(n<1) throw new InvalidInputException(field+" must be positive"); return n; }
  catch(NumberFormatException e){ throw new InvalidInputException(field+" must be a number"); }
 }
}
