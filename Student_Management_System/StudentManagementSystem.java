import java.util.*;
import java.io.*;

public class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "data.txt";

    // Constructor → load data automatically
    public StudentManagementSystem() {
        loadFromFile();
    }

    // Add
    public void addStudent(Student s) {
        students.add(s);
        saveToFile();
        System.out.println("Student added!");
    }

    // View
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search
    public Student searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }
        return null;
    }

    // Delete
    public void deleteStudent(int rollNo) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            students.remove(s);
            saveToFile();
            System.out.println("Student removed!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // 🔥 SAVE TO FILE
    private void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (Student s : students) {
                pw.println(s.getRollNo() + "," + s.getName() + "," + s.getMarks());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // 🔥 LOAD FROM FILE
    private void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                int roll = Integer.parseInt(data[0]);
                String name = data[1];
                double marks = Double.parseDouble(data[2]);

                students.add(new Student(roll, name, marks));
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }
}