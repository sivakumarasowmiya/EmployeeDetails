package demo;

public class RecurrsionFact {

    int rec(int n) {
        if (n == 0) {
            return 1;
        }
        return n * rec(n - 1);
    }

    public static void main(String[] args) {
        RecurrsionFact m = new RecurrsionFact();
        System.out.print(m.rec(5));
    }
}

