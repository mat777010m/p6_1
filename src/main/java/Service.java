import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Service {

  public void addStudent(Student student) throws IOException {
    if (findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
      throw new IOException("student o numerze albumu " + student.GetAlbumNumber() + " juz istnieje");
    }
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) throws IOException {
    Collection<Student> students = getStudents();
    for(Student current : students) {
        if(current.GetName().equals(name)) {
            return current;
        }
    }
    return null;
  }

  public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
    Collection<Student> students = getStudents();
    for (Student current : students) {
      if (current.GetAlbumNumber().equals(albumNumber)) {
        return current;
      }
    }
    return null;
  }

  public boolean removeStudent(String albumNumber) throws IOException {
    var lines = new ArrayList<String>();
    boolean removed = false;
    try (var reader = new BufferedReader(new FileReader("db.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) {
        String[] data = line.split(";", -1);
        if (!removed && data.length >= 1 && data[0].equals(albumNumber)) {
          removed = true;
        } else {
          lines.add(line);
        }
      }
    }

    try (var writer = new BufferedWriter(new FileWriter("db.txt"))) {
      for (String line : lines) {
        writer.write(line);
        writer.newLine();
      }
    }
    return removed;
  }

  public boolean removeStudent(String name, String surname) throws IOException {
    Collection<Student> students = getStudents();
    for (Student student : students) {
      if (student.GetName().equals(name) && student.GetSurname().equals(surname)) {
        return removeStudent(student.GetAlbumNumber());
      }
    }
    return false;
  }
}