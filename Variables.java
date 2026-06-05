package demo;
class Variables {

    // Instance variable (belongs to object)
    int instanceVar = 10;

    // Static variable (belongs to class)
    static String staticVar = "I am static";

    // Final variable (constant)
   final double finalVar = 3.14;

   void display() {
        // Local variable (inside method)
        int localVar = 50;

        System.out.println("Local Variable: " + localVar);
        System.out.println("Instance Variable: " + instanceVar);
        System.out.println("Static Variable: " + staticVar);
        System.out.println("Final Variable: " + finalVar);
    }

    public static void main(String[] args) {

        // Create object to access instance and final variables
        Variables obj1 = new Variables();
        Variables obj2 = new Variables();

        System.out.println("=== Demonstrating Variable Types ===");

        // Calling method to display all variables
       obj1.display();

        // Changing instance variable for obj1 only
        obj1.instanceVar = 99;

        // Changing static variable (affects all objects)
       Variables.staticVar = "Static value changed";

        System.out.println("\n=== After Modifications ===");
        System.out.println("obj1 Instance Variable: " + obj1.instanceVar);
        System.out.println("obj2 Instance Variable: " + obj2.instanceVar); // still 10
        System.out.println("Static Variable via obj1: " + staticVar);
        System.out.println("Static Variable via obj2: " + obj2.staticVar);
    }
}