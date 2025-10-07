6. Class Counter – Count Number of Objects Created

class Counter {
    static int count = 0;  // static variable shared by all objects

    Counter() {
        count++;  // increment when an object is created
    }

    static void displayCount() {
        System.out.println("Total objects created: " + count);
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        Counter.displayCount();
    }
}
