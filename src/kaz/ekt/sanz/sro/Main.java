package kaz.ekt.sanz.sro;
import java.util.*;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Жасы 18-ден кем болмауы керек!");
        }
        this.name = name;
        this.age = age;
    }
}

class School {
    List<Student> students = new ArrayList<>();

    void addStudent(String name, int age) {
        try {
            Student s = new Student(name, age);
            students.add(s);
            System.out.println("Студент " + name + " қосылды");
        } catch (InvalidAgeException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    void showStudents() {
        System.out.println("\nСтуденттер тізімі:");
        for (Student s : students) {
            System.out.println(s.name + ", " + s.age + " жас");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        School school = new School();

        System.out.print("Студент саны: ");
        int n = in.nextInt();
        in.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("\nАты: ");
            String name = in.nextLine();
            System.out.print("Жасы: ");
            int age = in.nextInt();
            in.nextLine();

            school.addStudent(name, age);
        }

        school.showStudents();
    }
}

