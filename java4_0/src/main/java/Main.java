import java.io.IOException;
import java.util.*;

class Main {
  public static void main(String[] args) {
    try {
      Scanner scanner = new Scanner(System.in);
      Service s = new Service();
      boolean pentla = true;

      while (pentla) {
        System.out.println("wybierz:");
        System.out.println("1 - dodanie nowego studenta");
        System.out.println("2 - wyświetlenie listy studentów");
        System.out.println("3 - wyjdz");
        System.out.println("4 - szukaj");
        System.out.println("5 - usuniecia");


        int x = scanner.nextInt();

        switch (x) {
          case 1: {
            System.out.println("Podaj Imię Studenta:");
            String a = scanner.next();
            System.out.println("Podaj Nazwisko Studenta:");
            String c = scanner.next();
            System.out.println("Podaj Wiek Studenta:");
            int b = scanner.nextInt();
            System.out.println("Podaj Datę urodzenia");
            String d = scanner.next();
            s.addStudent(new Student(a, c, b, d));
            break;
          }
          case 2: {
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;
          }
          case 3: {
            pentla = false;
            break;
          }
          case 4:{
            System.out.println("Podaj imię studenta do wyszukania:");
            String szukaneImie = scanner.next();
            Map<String, Student> map = new HashMap<>();
            for (Student current : s.getStudents()) {
              map.put(current.GetName(), current); 
            }
            if (map.containsKey(szukaneImie)) {
              Student znaleziony = map.get(szukaneImie);
              System.out.println("Znaleziono: " + znaleziony.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu.");
            }
            break;
          }
          case 5:{
            System.out.println("Podaj imię studenta do usunięcia:");
            String usuwaneImie = scanner.next();
            Map<String, Student> map = new HashMap<>();
            for (Student current : s.getStudents()) {
              map.put(current.GetName(), current);
            }
            if (map.containsKey(usuwaneImie)) {
              Student usuniety = map.remove(usuwaneImie);
              System.out.println("Usunięto: " + usuniety.ToString());
              new java.io.FileWriter("db.txt", false).close();
              for (Student pozostaly : map.values()) {
                s.addStudent(pozostaly);
              }
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu.");
            }
            break;
          }
          default: {
            System.out.println("Nieprawidłowy wybór.");
            break;
          }
        }
      }
      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd pliku: " + e.getMessage());
    }
  }
}
