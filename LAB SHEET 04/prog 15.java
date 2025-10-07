15. Varargs Method to Accept and Print Strings

class VarargsExample {
    static void printStrings(String... words) {
        System.out.println("Printing provided strings:");
        for (String w : words) {
            System.out.println(w);
        }
    }

    public static void main(String[] args) {
        printStrings("Hello", "World", "Java", "Programming");
        printStrings("Ayush", "Kumar");
    }
}
