10. Class with Static and Instance Variables

class Example {
    static String college = "ABC University"; // static variable (shared)
    String studentName;                      // instance variable (unique per object)

    Example(String name) {
        studentName = name;
    }

    void display() {
        System.out.println(studentName + " studies at " + college);
    }

    public static void main(String[] args) {
        Example s1 = new Example("Ayush");
        Example s2 = new Example("Ravi");

        s1.display();
        s2.display();

        // Changing static variable affects all objects
        Example.college = "XYZ Institute";
        s1.display();
        s2.display();
    }
}
