// Super Class
class Person {
    String name = "Unknown";
    int age = 20;
}

//Sub Class
class Student extends Person {
    String studentID = "202508001";
}

class Teacher extends Person {
    String subject = "Mathematics";
}

class Lecturer extends Person {
    String university = "Universitas Esa Unggul";
}

class Employee extends Person {
    String department = "Administration";
}

// Main Class
public class Personn {
    public static void main(String[] args) {

        Student S1 = new Student();
        Teacher T1 = new Teacher();
        Lecturer L1 = new Lecturer();
        Employee E1 = new Employee();

        System.out.println("=== PERSON INFORMATION ===");

        System.out.println("\nStudent");
        System.out.println("Name: " + S1.name);
        System.out.println("Age: " + S1.age);
        System.out.println("Student ID: " + S1.studentID);

        System.out.println("\nTeacher");
        System.out.println("Name: " + T1.name);
        System.out.println("Age: " + T1.age);
        System.out.println("Subject: " + T1.subject);

        System.out.println("\nLecturer");
        System.out.println("Name: " + L1.name);
        System.out.println("Age: " + L1.age);
        System.out.println("University: " + L1.university);

        System.out.println("\nEmployee");
        System.out.println("Name: " + E1.name);
        System.out.println("Age: " + E1.age);
        System.out.println("Department: " + E1.department);
    }
}
