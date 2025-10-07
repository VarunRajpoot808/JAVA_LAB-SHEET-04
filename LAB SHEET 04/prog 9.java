9. Demonstrate Static and Non-Static Method Calls

class Demo {
    static void staticMethod() {
        System.out.println("This is a static method.");
    }

    void nonStaticMethod() {
        System.out.println("This is a non-static (instance) method.");
    }

    public static void main(String[] args) {
        // Call static method directly
        staticMethod();

        // Call non-static method using an object
        Demo obj = new Demo();
        obj.nonStaticMethod();
    }
}
