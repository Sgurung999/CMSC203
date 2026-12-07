/*
 * Class: CMSC 203 CRN 21305
 * Instructor: Professor Grigoriy Grinberg
 * Description: CircusDriverApp is the menu program for Bob's Circus. It adds
 *   and displays animals, persons and buildings, sorts and searches animals,
 *   and generates tickets.
 * Due: 12/07/2026
 * Platform/Compiler: Eclipse IDE, Java 21
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Samik Gurung
 */

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Menu-driven driver for Bob's Circus Management System.
 */
public class CircusDriverApp {

    /**
     * Runs the menu until the user chooses Exit.
     * @param args not used
     */
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: ");
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        System.out.println("Programmed by: Samik Gurung");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    /**
     * Reads a whole number from the keyboard.
     * @param scanner the keyboard Scanner
     * @return the number the user typed
     * @throws CustomInputMismatchException if the input is not a whole number
     */
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // throw away the bad input
            throw new CustomInputMismatchException("Invalid input. Please enter a whole number.");
        }
    }

    /**
     * Keeps asking until the user types a whole number.
     * @param scanner the keyboard Scanner
     * @param prompt the message to show
     * @return the number the user typed
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = validateInput(scanner);
                scanner.nextLine(); // consume the newline
                return value;
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Keeps asking until the user types a number.
     * @param scanner the keyboard Scanner
     * @param prompt the message to show
     * @return the number the user typed
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume the newline
                return value;
            }
            scanner.nextLine(); // throw away the bad input
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    /**
     * Asks for an animal's information and adds it to the circus.
     * @param circus the circus
     * @param scanner the keyboard Scanner
     */
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the leftover newline
        System.out.println("\nSelect animal type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        int type = readInt(scanner, "Enter your choice: ");

        if (type < 1 || type > 4) {
            System.out.println("Invalid animal type.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        int age = readInt(scanner, "Enter age: ");
        System.out.print("Enter species: ");
        String species = scanner.nextLine();
        System.out.print("Enter color: ");
        String color = scanner.nextLine();

        Animal animal;
        if (type == 1) {
            animal = new Dog(name, age, species, color);
        } else if (type == 2) {
            animal = new Horse(name, age, species, color);
        } else if (type == 3) {
            animal = new Bird(name, age, species, color);
        } else {
            animal = new Lion(name, age, species, color);
        }

        circus.addAnimal(animal);
        System.out.println("Animal added: " + animal);
        animal.move();
        animal.makeSound();
    }

    /**
     * Asks for a person's information and adds them to the circus.
     * @param circus the circus
     * @param scanner the keyboard Scanner
     */
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the leftover newline
        System.out.println("\nSelect person type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        int type = readInt(scanner, "Enter your choice: ");

        if (type < 1 || type > 2) {
            System.out.println("Invalid person type.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        int age = readInt(scanner, "Enter age: ");
        int yearsWorked = readInt(scanner, "Enter years worked: ");
        System.out.print("Enter job: ");
        String job = scanner.nextLine();

        Person person;
        if (type == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job);
        }

        circus.addPerson(person);
        System.out.println("Person added:\n" + person);
    }

    /**
     * Asks for a building's information and adds it to the circus.
     * @param circus the circus
     * @param scanner the keyboard Scanner
     */
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        scanner.nextLine(); // consume the leftover newline
        System.out.println("\nSelect building type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        int type = readInt(scanner, "Enter your choice: ");

        if (type < 1 || type > 2) {
            System.out.println("Invalid building type.");
            return;
        }

        System.out.print("Enter color: ");
        String color = scanner.nextLine();
        double length = readDouble(scanner, "Enter length: ");
        double width = readDouble(scanner, "Enter width: ");

        Building building;
        if (type == 1) {
            building = new Arena(color, length, width);
        } else {
            building = new TicketingOffice(color, length, width);
        }

        circus.addBuilding(building);
        System.out.println("Building added: " + building);
    }

    /**
     * Works out the price of a group of tickets.
     * @param basePrice the regular price of one ticket
     * @param day the day of the week
     * @param customerDiscount the customer discount, for example 0.10
     * @param seatLocation 1 = lower level, 2 = T-level, 3 = upper level
     * @param numberOfTickets how many tickets
     * @return the total price for this group of tickets
     */
    public static double calculateTicketPrice(double basePrice, DayOfWeek day,
            double customerDiscount, int seatLocation, int numberOfTickets) {
        double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
        double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

        double price = basePrice * seatMultiplier;
        price = price * (1 - day.getDiscount());
        price = price * (1 - customerDiscount);
        price = price * (1 - seatDiscount);

        return price * numberOfTickets;
    }



    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();

            if (seatLocation < 1 || seatLocation > 3) {
                System.out.println("Invalid seat location. Please try again.");
                continue;
            }

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            double batchTotal = calculateTicketPrice(basePrice, selectedDay,
                    customerDiscount, seatLocation, numberOfTickets);

            // Add to total amount
            totalAmount = totalAmount + batchTotal;

            // Append details of this batch to the ticket details
            String seatName;
            if (seatLocation == 1) {
                seatName = "Lower level";
            } else if (seatLocation == 2) {
                seatName = "T-level (double price)";
            } else {
                seatName = "Upper level (5% discount)";
            }
            ticketDetails.append(String.format("%d %s ticket(s) on %s: $%.2f%n",
                    numberOfTickets, customerTypeName, selectedDay, batchTotal));

            // Append details of this batch to the ticket details
            ticketDetails.append(String.format("   Day discount: %.0f%%, Customer discount: %.0f%%, Seat: %s%n%n",
                    dayDiscount * 100, customerDiscount * 100, seatName));

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}