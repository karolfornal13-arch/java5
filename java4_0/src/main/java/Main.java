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
        System.out.println("6 - edycja");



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
            System.out.println("Podaj imię do usunięcia:");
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
          case 6: {
            System.out.println("Podaj imię studenta do edycji:");
            String nameedit = scanner.next();
            System.out.println("Podaj nazwisko studenta do edycji:");
            String surenameedit = scanner.next();
            String szukanyKlucz = nameedit + " " + surenameedit;
            Map<String, Student> map = new HashMap<>();
            for (Student current : s.getStudents()) {
              String klucz = current.GetName() + " " + current.GetSurename();
              map.put(klucz, current);
            }
            if (map.containsKey(szukanyKlucz)) {
              Student edytowany = map.get(szukanyKlucz);
              System.out.println("Podaj nowy wiek:");
              int nowyWiek = scanner.nextInt();
              Student zaktualizowany = new Student(
                  edytowany.GetName(),
                  edytowany.GetSurename(),
                  nowyWiek,
                  edytowany.GetDate()
              );
              map.put(szukanyKlucz, zaktualizowany);
              System.out.println("Zaktualizowano: " + zaktualizowany.ToString());
              new java.io.FileWriter("db.txt", false).close();
              for (Student student : map.values()) {
                s.addStudent(student);
              }
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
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
