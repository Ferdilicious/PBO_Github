import java.util.Scanner;

// Super Class
class Fruits {
    String color = "Various Color";
    String taste = "Sweet";
}

// Sub Class
class Banana extends Fruits {
    String bananaColor = "Yellow";
}

class Apple extends Banana {
    String appleColor = "Red";
}

class Mango extends Apple {
    String mangoColor = "Orange";
}

// Main Class
public class buah {
    public static void main(String[] args) {

        Mango E1 = new Mango();

        System.out.println("=== DATA BUAH ===");

        System.out.println("\nFruits");
        System.out.println("Color: " + E1.color);
        System.out.println("Taste: " + E1.taste);

        System.out.println("\nBanana");
        System.out.println("Color: " + E1.bananaColor);

        System.out.println("\nApple");
        System.out.println("Color: " + E1.appleColor);

        System.out.println("\nMango");
        System.out.println("Color: " + E1.mangoColor);
    }
}
