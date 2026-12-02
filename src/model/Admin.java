package model;
public class Admin extends User {
 public Admin(int id,String name,String email,String phone,String username,String password){
  super(id,name,email,phone,username,password,"ADMIN");
 }
}
