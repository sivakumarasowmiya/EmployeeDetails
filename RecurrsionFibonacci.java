package demo;

public class RecurrsionFibonacci {

    int fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
     RecurrsionFibonacci f = new RecurrsionFibonacci();

        int n = 7;
        for (int i = 0; i < n; i++) {
            System.out.print(f.fib(i) + " ");
        }
    }
}

