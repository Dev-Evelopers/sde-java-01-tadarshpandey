import java.util.Scanner;

// Abstract class Car (this is like a blueprint for all cars)
abstract class Car {
    int seats;          // number of seats in the car
    boolean isSedan;    // true if car is sedan, false if not

    // Constructor of Car (to give seats and sedan info when we make car object)
    public Car(int seats, boolean isSedan) {
        this.seats = seats;       // store seats
        this.isSedan = isSedan;   // store sedan info
    }

    // function to check if car is sedan or not
    public boolean getIsSedan() {
        return isSedan;
    }

    // function to return how many seats car has
    public int getSeats() {
        return seats;
    }

    // abstract function (child classes must write its own code for this)
    public abstract String getMileage();
}

// WagonR class which extends Car (child of Car)
class WagonR extends Car {
    int mileage;  // mileage of car

    // Constructor for WagonR
    public WagonR(int mileage) {
        super(4, false);   // WagonR always has 4 seats and is not sedan
        this.mileage = mileage; // store mileage
    }

    // function to return mileage as string
    public String getMileage() {
        return mileage + " kmpl";
    }
}

// HondaCity class which extends Car
class HondaCity extends Car {
    int mileage;

    // Constructor for HondaCity
    public HondaCity(int mileage) {
        super(4, true);    // HondaCity always has 4 seats and is a sedan
        this.mileage = mileage;
    }

    // function to return mileage
    public String getMileage() {
        return mileage + " kmpl";
    }
}

// InnovaCrysta class which extends Car
class InnovaCrysta extends Car {
    int mileage;

    // Constructor for InnovaCrysta
    public InnovaCrysta(int mileage) {
        super(6, false);   // InnovaCrysta always has 6 seats and is not sedan
        this.mileage = mileage;
    }

    // function to return mileage
    public String getMileage() {
        return mileage + " kmpl";
    }
}

// Main class where program starts
public class CarAbstration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner to take input from user

        // first input is which car to create
        int carType = sc.nextInt();  

        // second input is mileage of the car
        int carMileage = sc.nextInt();

        // create object of Car (can be WagonR, HondaCity or InnovaCrysta)
        Car car;

        // check which car to make based on input
        if (carType == 0) {
            car = new WagonR(carMileage);   // make WagonR object
        } else if (carType == 1) {
            car = new HondaCity(carMileage); // make HondaCity object
        } else if (carType == 2) {
            car = new InnovaCrysta(carMileage); // make InnovaCrysta object
        } else {
            System.out.println("Invalid car type"); // if wrong input
            sc.close();
            return;
        }

        // prepare text for sedan or not
        String sedanText;
        if (car.getIsSedan()) {
            sedanText = "Sedan";
        } else {
            sedanText = "not Sedan";
        }

        // print final details of car
        System.out.println("A " + car.getClass().getSimpleName() + " is " + sedanText
                + ", is " + car.getSeats() + "-seater, and has a mileage of around " + car.getMileage() + ".");

        sc.close(); // close scanner
    }
}
