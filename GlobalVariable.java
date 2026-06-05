package demo;

class GlobalVariableDemo {

    int a = 20;   

    void display() {
        System.out.println("Global Variable: " + a);
    }

    public static void main(String[] args) {
        GlobalVariableDemo obj = new GlobalVariableDemo();
        obj.display();   
    }
}

