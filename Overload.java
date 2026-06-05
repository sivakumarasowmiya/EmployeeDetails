package demo;

class Overload {

    String sum() {
        return "h";
    }

    String sum(String H) {
        return H;
    }

    double sum(double a, double b) {
        return a + b;
    }

    int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Overload obj = new Overload();

        System.out.println(obj.sum());
        System.out.println(obj.sum("Hello"));
        System.out.println(obj.sum(2.5, 3.5));
        System.out.println(obj.sum(12, 13));
    }
}

