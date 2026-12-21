public class Student {

  private String AlbumNumber;
  private String Name;
  private String Surname;
  private int Age;
  private String Date;

  public Student(String name, String surname, int age) {
    this("", name, surname, age, "");
  }

  public Student(String name, String surname, int age, String date) {
    this("", name, surname, age, date);
  }

  public Student(String albumNumber, String name, String surname, int age, String date) {
    AlbumNumber = albumNumber;
    Name = name;
    Surname = surname;
    Age = age;
    Date = date;
  }

  public String GetAlbumNumber() {return AlbumNumber;}
  public String GetName() {return Name;}
  public String GetSurname() {return Surname;}
  public String GetSureame() {return Surname;}
  public int GetAge() {return Age;}
  public String GetDate() {return Date;}

  public String ToString() {
    return AlbumNumber + ";" + Name + ";" + Surname + ";" + Integer.toString(Age) + ";" + Date;
  }

  public static Student Parse(String str) {
    String[] data = str.split(";", -1);
    if (data.length != 5)
      return new Student("", "Parse Error", "", -1, "");
    return new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4]);
  }
}