14. Recursive Method to Find GCD (Greatest Common Divisor)

class GCD {
    // Recursive method to find GCD using Euclidean algorithm
    static int findGCD(int a, int b) {
        if (b == 0)
            return a; // Base case
        else
            return findGCD(b, a % b); // Recursive step
    }

    public static void main(String[] args) {
        int num1 = 56, num2 = 98;
        System.out.println("GCD of " + num1 + " and " + num2 + " is " + findGCD(num1, num2));
    }
}

