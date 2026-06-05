package demo;

class Static{

    static int count = 10;

    public static void main(String[] args) {

        Static obj1 = new Static();
        Static obj2 = new Static();

        Static.count = 50;

        System.out.println("obj1 count: " + Static.count);
        System.out.println("obj2 count: " + Static.count);
    }
}
