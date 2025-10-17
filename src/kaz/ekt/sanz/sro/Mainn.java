package kaz.ekt.sanz.sro;

import java.util.*;

class InvalidAgeException1 extends Exception {
    public InvalidAgeException1(String msg) {
        super(msg);
    }
}

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

class LowGradeException extends Exception {
    public LowGradeException(String msg) {
        super(msg);
    }
}

class Student1 {
    String name;
    int age;

    Student1(String name, int age) throws InvalidAgeException1 {
        if (age < 18) throw new InvalidAgeException1("Жасы 18-ден төмен!");
        this.name = name;
        this.age = age;
    }
}

class School1 {
    List<Student1> students = new ArrayList<>();
    Map<String, Integer> grades = new HashMap<>();

    void addStudent(String name, int age, int grade) {
        try {
            Student1 s = new Student1(name, age);
            students.add(s);
            grades.put(name, grade);
            System.out.println("Қосылды: " + name);
        } catch (InvalidAgeException1 e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    void findGrade(String name) throws StudentNotFoundException, LowGradeException {
        if (!grades.containsKey(name))
            throw new StudentNotFoundException("Студент табылмады: " + name);

        int grade = grades.get(name);
        if (grade < 50)
            throw new LowGradeException("Баға төмен: " + grade);

        System.out.println(name + " – баға: " + grade);
    }
}

public class Mainn {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        School1 school = new School1();

        System.out.print("Неше студент қосу керек: ");
        int n = in.nextInt();
        in.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Аты: ");
            String name = in.nextLine();
            System.out.print("Жасы: ");
            int age = in.nextInt();
            System.out.print("Баға: ");
            int grade = in.nextInt();
            in.nextLine();

            school.addStudent(name, age, grade);
        }

        while (true) {
            System.out.print("\nБағасын тексеру (stop - шығу): ");
            String name = in.nextLine();
            if (name.equalsIgnoreCase("stop")) break;

            try {
                school.findGrade(name);
            } catch (StudentNotFoundException e) {
                System.out.println("Қате: " + e.getMessage());
            } catch (LowGradeException e) {
                System.out.println("Ескерту: " + e.getMessage());
            }
        }
    }
}
