import java.util.Scanner;

// Super Class
class Person {
    String name;
    int age;

    void inputPerson(Scanner input) {
        System.out.print("Enter Name: ");
        name = input.nextLine();

        System.out.print("Enter Age: ");
        age = input.nextInt();
        input.nextLine();
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String studentID;

    void inputStudent(Scanner input) {
        inputPerson(input);

        System.out.print("Enter Student ID: ");
        studentID = input.nextLine();
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Student ID: " + studentID);
    }
}

class Teacher extends Person {
    String subject;

    void inputTeacher(Scanner input) {
        inputPerson(input);

        System.out.print("Enter Subject: ");
        subject = input.nextLine();
    }

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject: " + subject);
    }
}

class Lecturer extends Person {
    String university;

    void inputLecturer(Scanner input) {
        inputPerson(input);

        System.out.print("Enter University: ");
        university = input.nextLine();
    }

    void displayLecturer() {
        displayPerson();
        System.out.println("University: " + university);
    }
}

class Employee extends Person {
    String department;

    void inputEmployee(Scanner input) {
        inputPerson(input);

        System.out.print("Enter Department: ");
        department = input.nextLine();
    }

    void displayEmployee() {
        displayPerson();
        System.out.println("Department: " + department);
    }
}

public class orang {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Student S1 = new Student();
        Teacher T1 = new Teacher();
        Lecturer L1 = new Lecturer();
        Employee E1 = new Employee();

        System.out.println("=== INPUT STUDENT ===");
        S1.inputStudent(input);

        System.out.println("\n=== INPUT TEACHER ===");
        T1.inputTeacher(input);

        System.out.println("\n=== INPUT LECTURER ===");
        L1.inputLecturer(input);

        System.out.println("\n=== INPUT EMPLOYEE ===");
        E1.inputEmployee(input);

        // Display Data
        System.out.println("\n===== PERSON INFORMATION =====");

        System.out.println("\nStudent");
        S1.displayStudent();

        System.out.println("\nTeacher");
        T1.displayTeacher();

        System.out.println("\nLecturer");
        L1.displayLecturer();

        System.out.println("\nEmployee");
        E1.displayEmployee();

        input.close();
    }
}
