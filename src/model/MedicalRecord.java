package model;
public class MedicalRecord {
 private int id;
 private int petId;
 private String date;
 private String treatment;
 private String vet;
 private String notes;
 public MedicalRecord(int id, int petId, String date, String treatment, String vet, String notes){this.id=id; this.petId=petId; this.date=date; this.treatment=treatment; this.vet=vet; this.notes=notes;}
 public int getId(){return id;}
 public int getPetId(){return petId;}
 public String getDate(){return date;}
 public String getTreatment(){return treatment;}
 public String getVet(){return vet;}
 public String getNotes(){return notes;}
}
