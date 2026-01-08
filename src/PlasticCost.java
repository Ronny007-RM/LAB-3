import java.util.Scanner;

// 2D class
class Sheet2D {
    double length, breadth;
    final int costPerSqFt = 40;

    void getDimensions2D(double l, double b) {
        length = l;
        breadth = b;
    }

    double calculateCost2D() {
        double area = length * breadth;
        return area * costPerSqFt;
    }
}

// 3D class inheriting from 2D
class Box3D extends Sheet2D {
    double height;
    final int costPerCubicFt = 60;

    void getDimensions3D(double l, double b, double h) {
        length = l;
        breadth = b;
        height = h;
    }

    double calculateCost3D() {
        double volume = length * breadth * height;
        return volume * costPerCubicFt;
    }
}

// Main class
public class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter choice:");
        System.out.println("1. 2D Sheet");
        System.out.println("2. 3D Box");
        int choice = sc.nextInt();

        if (choice == 1) {
            Sheet2D sheet = new Sheet2D();
            System.out.print("Enter length (ft): ");
            double l = sc.nextDouble();
            System.out.print("Enter breadth (ft): ");
            double b = sc.nextDouble();

            sheet.getDimensions2D(l, b);
            System.out.println("Cost of plastic sheet = Rs. " + sheet.calculateCost2D());
        }
        else if (choice == 2) {
            Box3D box = new Box3D();
            System.out.print("Enter length (ft): ");
            double l = sc.nextDouble();
            System.out.print("Enter breadth (ft): ");
            double b = sc.nextDouble();
            System.out.print("Enter height (ft): ");
            double h = sc.nextDouble();

            box.getDimensions3D(l, b, h);
            System.out.println("Cost of plastic box = Rs. " + box.calculateCost3D());
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}

