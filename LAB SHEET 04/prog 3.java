3. Demonstrate Protected Access Modifier

// Parent class
class Vehicle {
    protected String brand = "Honda";

    protected void showBrand() {
        System.out.println("Brand: " + brand);
    }
}

// Child class in same package
class Car extends Vehicle {
    public void display() {
        showBrand(); // Accessing protected member
        System.out.println("Car is a type of Vehicle");
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.display();
    }
}
