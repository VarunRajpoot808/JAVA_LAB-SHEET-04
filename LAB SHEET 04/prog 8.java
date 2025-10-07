8. Utility Class with Static Methods (MathUtils)

class MathUtils {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b != 0)
            return a / b;
        else {
            System.out.println("Error: Division by zero!");
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("Add: " + MathUtils.add(5, 3));
        System.out.println("Subtract: " + MathUtils.subtract(10, 4));
        System.out.println("Multiply: " + MathUtils.multiply(2, 6));
        System.out.println("Divide: " + MathUtils.divide(10, 2));
    }
}
