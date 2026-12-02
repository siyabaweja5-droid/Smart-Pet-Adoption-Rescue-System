package model;
public class Donation {
 private int id;
 private String donor;
 private double amount;
 private String date;
 private String purpose;
 public Donation(int id, String donor, double amount, String date, String purpose){this.id=id; this.donor=donor; this.amount=amount; this.date=date; this.purpose=purpose;}
 public int getId(){return id;}
 public String getDonor(){return donor;}
 public double getAmount(){return amount;}
 public String getDate(){return date;}
 public String getPurpose(){return purpose;}
}
