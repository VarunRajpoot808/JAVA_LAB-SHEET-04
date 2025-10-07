4. Demonstrate Default (Package-Private) Access

package mypack;

class ExampleA {
    int number = 10;  // default access

    void show() {
        System.out.println("Number: " + number);
    }
}

package mypack;

public class ExampleB {
    public static void main(String[] args) {
        ExampleA obj = new ExampleA();
        obj.show();  // Accessible within same package
    }
}
