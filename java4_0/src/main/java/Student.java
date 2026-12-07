public class Student {

  private String Name;
  private String Surename;
  private int Age;

  public Student(String name, String surename, int age) {
    Name = name;
    Surename = surename;
    Age = age;
  }

  public String GetName() {return Name;}
  public String GetSurename() {return Surename;}
  public int GetAge() {return Age;}

  public String ToString() {
    return Name + " " + Surename + " " + Integer.toString(Age);
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 3) 
      return new Student("Parse",  "Error", -1);
    return new Student(data[0], data[1], Integer.parseInt(data[2]));
  }
}