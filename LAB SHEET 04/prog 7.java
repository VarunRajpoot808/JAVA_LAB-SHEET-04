7. Static Block – Initialize Static Variable and Print Message

class StaticDemo {
    static int number;

    // Static block executes when the class is loaded
    static {
        number = 100;
        System.out.println("Static block executed. Number initialized to " + number);
    }

    public static void main(String[] args) {
        System.out.println("Main method running...");
        System.out.println("Number = " + number);
    }
}
