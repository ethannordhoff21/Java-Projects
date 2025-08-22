import java.util.Scanner;

public class TravelPlanner {
    public static void main(String[] args) {

        Scanner keybaord = new Scanner(System.in);

        //ask the user for trip information
        System.out.print("Starting location name: ");
        String startName = keyboard.nextLine();
        System.out.print("Starting location position: ");
        double startPosition = keyboard.nextDouble();
        
        keyboard.nextLine();// clear from buffer
        System.out.print("Destination location name: ");
        String destinationName = keyboard.nextLine();
        System.out.print("Destination location position: ");
        double destinationPosition = keyboard.nextDouble();

        System.out.print("Speed of car: ");
        double speed = keyboard.nextDouble();
        System.out.print("Car milage per gallon: ");
        double mpg = keyboard.nextDouble();
        System.out.print("Gas price per gallon: ");
        double price = keyboard.nextDouble();
        
        
        

        //create instances of our objects needed for a trip
        Location startLocation = new Location(startName, startPosition);
        Location destinationLocation = new Location(destinationName, destinationPosition);
        Car car = new Car(speed, mpg);
        Trip trip = new Trip();

        
        // plan the trip
        trip.setDistance(startLocation.getPosition(), destinationLocation.getPosition());
        trip.setTravelTimeHours(trip.getDistance() / car.getSpeed());
        trip.setGasPrice(mpg, price);

        System.out.println("Trip Planner v1.0");
        System.out.printf("Your trip between %s and %s is %.2f miles.\n", startLocation.getName(), destinationLocation.getName(), trip.getDistance());
        System.out.printf("It will take %.2f hours traveling at %.2f MPH. \n", trip.getTravelTimeHours(), car.getSpeed());
        System.out.printf("The cost of the trip is $%.2f. \n", trip.getGasPrice());

    }
}
