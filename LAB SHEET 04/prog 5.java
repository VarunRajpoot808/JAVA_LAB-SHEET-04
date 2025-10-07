5. Class with Private Static Variable and Public Static Methods

class Counter {
    private static int count = 0;

    public static void increment() {
        count++;
    }

    public static void decrement() {
        if (count > 0)
            count--;
    }

    public static int getCount() {
        return count;
    }

    public static void main(String[] args) {
        Counter.increment();
        Counter.increment();
        System.out.println("Current Count: " + Counter.getCount());
        Counter.decrement();
        System.out.println("After Decrement: " + Counter.getCount());
    }
}
