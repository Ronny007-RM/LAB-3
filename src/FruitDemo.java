// Base class
class Fruit {
    void show() {
        System.out.println("This is a fruit");
    }
}

// Derived class 1
class Banana extends Fruit {
    void show() {
        System.out.println("This is a Banana");
    }
}

// Derived class 2
class Cherry extends Fruit {
    void show() {
        System.out.println("This is a Cherry");
    }
}

// Main class
public class FruitDemo {
    public static void main(String[] args) {
        Fruit f = new Fruit();
        Banana b = new Banana();
        Cherry c = new Cherry();

        f.show();   // calls Fruit's show()
        b.show();   // calls Banana's show()
        c.show();   // calls Cherry's show()
    }
}

