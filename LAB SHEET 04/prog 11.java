11. Static Nested Class Example

class Outer {
    static class Inner {
        void display() {
            System.out.println("This is a static nested class inside Outer.");
        }
    }

    public static void main(String[] args) {
        // Instantiate the static nested class directly using Outer.Inner
        Outer.Inner innerObj = new Outer.Inner();
        innerObj.display();
    }
}
