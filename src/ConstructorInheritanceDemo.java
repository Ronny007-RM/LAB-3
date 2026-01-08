import java.util.Scanner;

// Base class
class Plate {
    double length, width;

    Plate() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of plate: ");
        length = sc.nextDouble();
        System.out.print("Enter width of plate: ");
        width = sc.nextDouble();

        System.out.println("Plate constructor executed");
    }
}

// Intermediate class
class Box extends Plate {
    double height;

    Box() {
        super(); // calls Plate constructor
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height of box: ");
        height = sc.nextDouble();

        System.out.println("Box constructor executed");
    }
}

// Derived class
class WoodBox extends Box {
    double thick;

    WoodBox() {
        super(); // calls Box constructor
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter thickness of wood box: ");
        thick = sc.nextDouble();

        System.out.println("WoodBox constructor executed");
    }
}

// Main class
public class ConstructorInheritanceDemo {
    public static void main(String[] args) {
        WoodBox wb = new WoodBox();
    }
}

