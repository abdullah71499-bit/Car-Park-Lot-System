package oel2;

import java.util.*;

public class CarParkingLotSystem {

    static String[] parkingSlots = new String[5];
    static int count = 0;

    static Queue<String> waitingQueue = new LinkedList<>();

    static Stack<String> removedCars = new Stack<>();

    static Scanner input = new Scanner(System.in);

    static void addCar() {

        System.out.print("Enter Car Number: ");
        String carNumber = input.nextLine();

        if (count < parkingSlots.length) {

            parkingSlots[count] = carNumber;
            count++;

            System.out.println("Car Added Successfully!");

        } else {

            waitingQueue.add(carNumber);

            System.out.println("Parking Full!");
            System.out.println("Car Added to Waiting Queue.");
        }
    }

    static void displayCars() {

        if (count == 0) {
            System.out.println("Parking Lot Empty!");
            return;
        }

        System.out.println("\n===== Parked Cars =====");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + parkingSlots[i]);
        }
    }

    static int recursiveSearch(String carNumber, int index) {

        if (index >= count) {
            return -1;
        }

        if (parkingSlots[index].equalsIgnoreCase(carNumber)) {
            return index;
        }

        return recursiveSearch(carNumber, index + 1);
    }

    static void searchCar() {

        System.out.print("Enter Car Number to Search: ");
        String carNumber = input.nextLine();

        int result = recursiveSearch(carNumber, 0);

        if (result == -1) {

            System.out.println("Car Not Found!");

        } else {

            System.out.println("Car Found at Slot: " + (result + 1));
        }
    }

    static void removeCar() {

        System.out.print("Enter Car Number to Remove: ");
        String carNumber = input.nextLine();

        int position = recursiveSearch(carNumber, 0);

        if (position == -1) {

            System.out.println("Car Not Found!");
            return;
        }

        removedCars.push(parkingSlots[position]);

        for (int i = position; i < count - 1; i++) {
            parkingSlots[i] = parkingSlots[i + 1];
        }

        parkingSlots[count - 1] = null;
        count--;

        System.out.println("Car Removed Successfully!");

        if (!waitingQueue.isEmpty()) {

            String nextCar = waitingQueue.poll();

            parkingSlots[count] = nextCar;
            count++;

            System.out.println(nextCar + " Added From Waiting Queue.");
        }
    }

    static void sortCars() {

        if (count == 0) {
            System.out.println("No Cars to Sort!");
            return;
        }

        Arrays.sort(parkingSlots, 0, count);

        System.out.println("Cars Sorted Successfully!");
    }

    static void displayWaitingQueue() {

        if (waitingQueue.isEmpty()) {

            System.out.println("Waiting Queue Empty!");
            return;
        }

        System.out.println("\n===== Waiting Queue =====");

        for (String car : waitingQueue) {
            System.out.println(car);
        }
    }

    static void displayRemovedCars() {

        if (removedCars.isEmpty()) {

            System.out.println("No Removed Cars History!");
            return;
        }

        System.out.println("\n===== Removed Cars History =====");

        for (String car : removedCars) {
            System.out.println(car);
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== CAR PARKING LOT SYSTEM ==========");

            System.out.println("1. Add Car");
            System.out.println("2. Remove Car");
            System.out.println("3. Search Car");
            System.out.println("4. Display Parked Cars");
            System.out.println("5. Sort Cars");
            System.out.println("6. Display Waiting Queue");
            System.out.println("7. Display Removed Cars History");
            System.out.println("8. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addCar();
                    break;

                case 2:
                    removeCar();
                    break;

                case 3:
                    searchCar();
                    break;

                case 4:
                    displayCars();
                    break;

                case 5:
                    sortCars();
                    break;

                case 6:
                    displayWaitingQueue();
                    break;

                case 7:
                    displayRemovedCars();
                    break;

                case 8:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        input.close();
    }
}


