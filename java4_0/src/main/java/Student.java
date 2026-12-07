public class Student {

  private String Name;
  private String Surename;
  private int Age;
  private String Urodzenie;


  public Student(String name, String surename, int age, String urodzenie) {
    Name = name;
    Surename = surename;
    Age = age;
    Urodzenie = urodzenie;
  }

  public String GetName() {return Name;}
  public String GetSurename() {return Surename;}
  public int GetAge() {return Age;}
  public String GetDate() {return Urodzenie;}

  public String ToString() {
    return Name + " " + Surename + " " + Integer.toString(Age) + " " + Urodzenie;
  }

  public static Student Parse(String str) {
    String[] data = str.split(" ");
    if(data.length != 4) 
      return new Student("Parse",  "Error", -1, "ka");
    return new Student(data[0], data[1], Integer.parseInt(data[2]), data[3]);
  }
}