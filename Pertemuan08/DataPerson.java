import java.util.Scanner;
class Person{
    String name = "Nama: ";
    int age = "Umur: ";

    void inputPerson(Scanner input){
        System.out.print("Masukan Nama: ");
        name = input.nextLine();

        System.out.print("Masukan Umur: ");
        age = input.nextInt();
        input.nextLine();
    }
    void displayPerson(){
        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age);
    }
}
class Mahasiswa{
    String NIM
}

public class DataPerson {
    
}
