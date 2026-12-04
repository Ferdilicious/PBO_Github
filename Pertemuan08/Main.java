// Super Class
class Employee {
    int salary = 8000000;
}
class Lecturer extends Employee {
    int benefits = 5000000;
}

class Manager extends Employee {
    int benefits = 7000000;
}

class Programmer extends Employee {
    int benefits = 4000000;
}

class Admin extends Employee {
    int benefits = 3000000;
}

public class Main {
    public static void main(String[] args) {

        Lecturer E1 = new Lecturer();
        Manager E2 = new Manager();
        Programmer E3 = new Programmer();
        Admin E4 = new Admin();

        System.out.println("=== EMPLOYEE UEU ===");

        System.out.println("\nLecturer");
        System.out.println("Salary: " + E1.salary);
        System.out.println("Benefit: " + E1.benefits);

        System.out.println("\nManager");
        System.out.println("Salary: " + E2.salary);
        System.out.println("Benefit: " + E2.benefits);

        System.out.println("\nProgrammer");
        System.out.println("Salary: " + E3.salary);
        System.out.println("Benefit: " + E3.benefits);

        System.out.println("\nAdmin");
        System.out.println("Salary: " + E4.salary);
        System.out.println("Benefit: " + E4.benefits);
    }
}
