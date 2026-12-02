package model;
public class Pet {
 private int id;
 private String name;
 private String species;
 private String breed;
 private int age;
 private String gender;
 private String health;
 private String status;
 private int shelterId;
 public Pet(int id, String name, String species, String breed, int age, String gender, String health, String status, int shelterId){this.id=id; this.name=name; this.species=species; this.breed=breed; this.age=age; this.gender=gender; this.health=health; this.status=status; this.shelterId=shelterId;}
 public int getId(){return id;}
 public String getName(){return name;}
 public String getSpecies(){return species;}
 public String getBreed(){return breed;}
 public int getAge(){return age;}
 public String getGender(){return gender;}
 public String getHealth(){return health;}
 public String getStatus(){return status;}
 public int getShelterId(){return shelterId;}
}
