/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

import java.io.IOException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      Service s = new Service();

      while (true) {
        System.out.print("podaj imie studenta, 'aktualizuj ', 'usun' lub 'wypisz': ");
        String name = scanner.nextLine();
        if (name.equalsIgnoreCase("wypisz")) {
          break;
        }

        if (name.equalsIgnoreCase("usun")) {
          System.out.print("podaj numer albumu studenta do usuniecia: ");
          String albumNumber = scanner.nextLine();
          if (s.removeStudent(albumNumber)) {
            System.out.println("student o numerze albumu " + albumNumber + " usuniety");
          } else {
            System.out.println("nie znaleziono studenta");
          }
          continue;
        }

        if (name.equalsIgnoreCase("aktualizuj")) {
          System.out.print("podaj numer albumu studenta do aktualizacji: ");
          String albumNumber = scanner.nextLine();
          if (s.findStudentByAlbumNumber(albumNumber) != null) {
            System.out.println("student o numerze albumu " + albumNumber + " znaleziony \n Podaj nowe dane studenta:");
            System.out.print("podaj nowy numer albumu: ");
            String newAlbumNumber = scanner.nextLine();
            System.out.print("podaj imie: ");
            String newName = scanner.nextLine();
            System.out.print("podaj nazwisko: ");
            String newSurname = scanner.nextLine();
            System.out.print("podaj wiek: ");
            int newAge;
            try {
              newAge = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
              System.out.println("wiek musi byc liczba calkowita");
              continue;
            }
            System.out.print("podaj date: ");
            String newDate = scanner.nextLine();
            if (!newAlbumNumber.equals(albumNumber) && s.findStudentByAlbumNumber(newAlbumNumber) != null) {
              System.out.println("student o podanym numerze albumu juz istnieje");
              continue;
            }
            s.removeStudent(albumNumber);
            s.addStudent(new Student(newAlbumNumber, newName, newSurname, newAge, newDate));
            System.out.println("student zaktualizowany");
          } else {
            System.out.println("nie znaleziono studenta");
          }
          continue;
        }

        System.out.print("podaj numer albumu: ");
        String albumNumber = scanner.nextLine();
        System.out.print("podaj nazwisko: ");
        String surname = scanner.nextLine();

        System.out.print("podaj wiek: ");
        int age;
        try {
          age = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
          System.out.println("wiek musi byc liczba calkowita");
          continue;
        }

        System.out.print("podaj date: ");
        String date = scanner.nextLine();

        s.addStudent(new Student(albumNumber, name, surname, age, date));
      }

      var students = s.getStudents();
      for (Student current : students) {
        System.out.println(current.ToString());
      }
    } catch (IOException e) {
      System.err.println("wystapil blad z odczytem lub zapisem bazy: " + e.getMessage());
    }
  }
}