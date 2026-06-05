package demo;

class LocalVariableDemo {

    void display() {
        int a = 20;
        System.out.println("Local Variable: " + a);
    }

    public static void main(String[] args) {
        LocalVariableDemo obj = new LocalVariableDemo();
        obj.display();
    }
}
