import java.util.*;

class Car {
    private String carId;
    private String brand;
    private String model;
    private double pricePerDay;
    private boolean available;

    public Car(String carId, String brand, String model, double pricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    public String getCarId() { return carId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return available; }

    public void rentCar() { available = false; }
    public void returnCar() { available = true; }

    public double calculateTotalPrice(int days) {
        return pricePerDay * days;
    }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
}

class Rental {
    private Car car;
    private Customer customer;
    private int days;
    private double totalPrice;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
        this.totalPrice = car.calculateTotalPrice(days);
    }

    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public int getDays() { return days; }
    public double getTotalPrice() { return totalPrice; }
}

class CarRentalSystem {

    private List<Car> cars = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addCar(Car car) {
        cars.add(car);
    }

    private Car findCarById(String carId) {
        for (Car car : cars) {
            if (car.getCarId().equalsIgnoreCase(carId)) {
                return car;
            }
        }
        return null;
    }

    public void showAvailableCars() {
        System.out.println("\nAvailable Cars:");
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println(car.getCarId() + " - " +
                        car.getBrand() + " " + car.getModel() +
                        " ($" + car.getPricePerDay() + "/day)");
            }
        }
    }

    public void rentCar() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        showAvailableCars();

        System.out.print("Enter Car ID: ");
        String carId = sc.nextLine();

        Car selectedCar = findCarById(carId);

        if (selectedCar == null || !selectedCar.isAvailable()) {
            System.out.println("Car not available or invalid ID.");
            return;
        }

        System.out.print("Enter rental days: ");
        int days = sc.nextInt();
        sc.nextLine();

        if (days <= 0) {
            System.out.println("Invalid number of days.");
            return;
        }

        Customer customer = new Customer("CUS" + (customers.size() + 1), name);
        customers.add(customer);

        Rental rental = new Rental(selectedCar, customer, days);

        selectedCar.rentCar();
        rentals.add(rental);

        System.out.println("\nRental Confirmed!");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Car: " + selectedCar.getBrand() + " " + selectedCar.getModel());
        System.out.println("Days: " + days);
        System.out.println("Total Price: $" + rental.getTotalPrice());
    }

    public void returnCar() {
        System.out.print("Enter Car ID to return: ");
        String carId = sc.nextLine();

        Car car = findCarById(carId);

        if (car == null || car.isAvailable()) {
            System.out.println("Invalid Car ID or Car is not rented.");
            return;
        }

        Rental rentalToRemove = null;

        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                rentalToRemove = rental;
                break;
            }
        }

        if (rentalToRemove != null) {
            car.returnCar();
            rentals.remove(rentalToRemove);
            System.out.println("Car returned successfully by " +
                    rentalToRemove.getCustomer().getName());
        }
    }

    public void start() {
        while (true) {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. Rent Car");
            System.out.println("2. Return Car");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> rentCar();
                case 2 -> returnCar();
                case 3 -> {
                    System.out.println("Thank you for using our system!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        CarRentalSystem system = new CarRentalSystem();

        system.addCar(new Car("C001", "Toyota", "Camry", 60));
        system.addCar(new Car("C002", "Honda", "Accord", 70));
        system.addCar(new Car("C003", "Mahindra", "Thar", 150));

        system.start();
    }
}