package model;
public class Shelter {
 private int id;
 private String name;
 private String address;
 private String phone;
 private int capacity;
 public Shelter(int id, String name, String address, String phone, int capacity){this.id=id; this.name=name; this.address=address; this.phone=phone; this.capacity=capacity;}
 public int getId(){return id;}
 public String getName(){return name;}
 public String getAddress(){return address;}
 public String getPhone(){return phone;}
 public int getCapacity(){return capacity;}
}
