package model;
public class RescueCase {
 private int id;
 private String description;
 private String location;
 private String reporter;
 private String date;
 private String status;
 public RescueCase(int id, String description, String location, String reporter, String date, String status){this.id=id; this.description=description; this.location=location; this.reporter=reporter; this.date=date; this.status=status;}
 public int getId(){return id;}
 public String getDescription(){return description;}
 public String getLocation(){return location;}
 public String getReporter(){return reporter;}
 public String getDate(){return date;}
 public String getStatus(){return status;}
}
