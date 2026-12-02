package model;
public class User {
 private int id; private String name,email,phone,username,password,role;
 public User(int id,String name,String email,String phone,String username,String password,String role){
  this.id=id;this.name=name;this.email=email;this.phone=phone;this.username=username;this.password=password;this.role=role;
 }
 public int getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
 public String getPhone(){return phone;} public String getUsername(){return username;}
 public String getPassword(){return password;} public String getRole(){return role;}
}
