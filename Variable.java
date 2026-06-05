package demo;
class Variable {

    int x = 10; 

    void show() {
        System.out.println("Instance Variable: " + x);
    }

    public static void main(String[] args) {

        Variable obj1 = new Variable();
        Variable obj2 = new Variable();

        obj1.x = 50;  

        obj1.show();  
        obj2.show();  
    }
}