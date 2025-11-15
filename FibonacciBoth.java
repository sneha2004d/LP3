public class FibonacciIterative {
    public static int fibonacci(int n) {
        int a = 0, b = 1, temp;

        for (int i = 0; i < n; i++) {
            temp = a;
            a = b;
            b = temp + b;
        }
        return a;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci (Iterative) = " + fibonacci(n));
    }
}


public class FibonacciSimpleRecursive {
    public static int fibonacci(int n) {
        if (n <= 1)
            return n;       // Base condition
        return fibonacci(n - 1) + fibonacci(n - 2);   // Recursive calls
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci (Recursive) = " + fibonacci(n));
    }
}
