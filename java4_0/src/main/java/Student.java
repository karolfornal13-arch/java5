public class Student {

  private String Name;
  private String Surename;
  private int Age;
  private String Date;


  public Student(String name, String surename, int age, string data) {
    Name = name;
    Surename = surename;
    Age = age;
    Date = date;
  }

  public String GetName() {return Name;}
  public String GetSurename() {return Surename;}
  public int GetAge() {return Age;}
  public String GetDate() {return Date;}

  public String ToString() {
    return Name + " " + Surename + " " + Integer.toString(Age) + " " + Date;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 4) 
      return new Student("Parse",  "Error", "-", 1);
    return new Student(data[0], data[1], Integer.parseInt(data[2]), data[3]);
  }
}