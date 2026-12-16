class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    Vehicle(String regNo, String brand, double rent) {
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
        System.out.println("Vehicle parameterized constructor");
    }

    Vehicle(Vehicle v) {
        this(v.regNo, v.brand, v.rent);
        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        System.out.println("Car default constructor");
    }

    Car(String regNo, String brand, double rent, int seats, boolean ac) {
        super(regNo, brand, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car parameterized constructor");
    }

    Car(Car c) {
        super(c);
        seats = c.seats;
        ac = c.ac;
        System.out.println("Car copy constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;
        if (ac)
            total += total * 0.10;
        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

class Inheritance3 {
    public static void main(String[] args) {
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);
        Car c2 = new Car();
        Car c3 = new Car(c1);

        System.out.println("\nCar Details:");
        c1.display(3);

        System.out.println("\nCopied Car:");
        c3.display(3);

        // Vehicle constructor executes first because Car inherits Vehicle.
    }
}