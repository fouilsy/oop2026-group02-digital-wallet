import java.util.Scanner;
public class Main {
    public static DigitalWallet findWallet(
            DigitalWallet[] items, int searchId) {

        for (DigitalWallet item : items) {
            if (item.getWalletId() == searchId) {
                return item;
            }
        }
        return null;
    }

    public static int readInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Enter an integer:");
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    public static double readDouble(Scanner scanner) {

        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Enter a number:");
            scanner.next();
        }

        double value = scanner.nextDouble();
        scanner.nextLine();

        return value;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== DIGITAL WALLET SYSTEM =====");

        DigitalWallet[] items = new DigitalWallet[3];

        items[0] = new DigitalWallet();
        items[0].setUsername("Sample A");
        items[0].setPaymentLimit(3000);

        items[1] = new DigitalWallet("Sample B", 8000, 3000);

        items[2] = new DigitalWallet("Sample C", 8000, 3000);

        System.out.println("\nInitial wallets:");

        for (DigitalWallet item : items) {
            System.out.println(item);
        }
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Display all objects");
            System.out.println("2. topUp");
            System.out.println("3. makePayment");
            System.out.println("4. Check balance");
            System.out.println("5. Change paymentLimit");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            choice = readInt(scanner);

            switch (choice) {
                case 1:
                    System.out.println("\nAll wallets:");
                    for (DigitalWallet item : items) {
                        System.out.println(item);
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:

                    System.out.print("Enter wallet ID: ");
                    int searchId = readInt(scanner);

                    DigitalWallet selected =
                            findWallet(items, searchId);

                    if (selected == null) {
                        System.out.println("Object not found.");
                        break;
                    }

                    if (choice == 2) {

                        System.out.print("Enter amount: ");
                        double amount = readDouble(scanner);

                        if (selected.topUp(amount)) {
                            System.out.println("Top up successful!");
                        } else {
                            System.out.println("Top up rejected!");
                        }

                        System.out.println(selected);
                    }

                    else if (choice == 3) {

                        System.out.print("Enter payment amount: ");
                        double amount = readDouble(scanner);

                        if (selected.makePayment(amount)) {
                            System.out.println("Payment successful!");
                        } else {
                            System.out.println("Payment rejected!");
                        }

                        System.out.println(selected);
                    }

                    else if (choice == 4) {

                        System.out.println(
                                "Current balance: "
                                        + selected.getBalance());
                    }

                    else if (choice == 5) {

                        System.out.print("Enter new payment limit: ");
                        double newLimit = readDouble(scanner);

                        double oldLimit =
                                selected.getPaymentLimit();
                        selected.setPaymentLimit(newLimit);

                        if (newLimit > 0 && Double.isFinite(newLimit)) {
                            System.out.println("Limit updated!");

                        } else {
                            System.out.println("Invalid limit!");
                        }

                        System.out.println(selected);
                    }
                    break;
                    case 0:

                    System.out.println("Goodbye!");
                    break;
                default:

                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 0);
        scanner.close();
    }
}
