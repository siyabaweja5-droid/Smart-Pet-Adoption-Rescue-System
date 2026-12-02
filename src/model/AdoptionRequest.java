package model;
public class AdoptionRequest {
 private int id;
 private int petId;
 private int adopterId;
 private String date;
 private String status;
 public AdoptionRequest(int id, int petId, int adopterId, String date, String status){this.id=id; this.petId=petId; this.adopterId=adopterId; this.date=date; this.status=status;}
 public int getId(){return id;}
 public int getPetId(){return petId;}
 public int getAdopterId(){return adopterId;}
 public String getDate(){return date;}
 public String getStatus(){return status;}
}
