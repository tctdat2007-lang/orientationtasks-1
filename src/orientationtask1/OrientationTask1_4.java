package orientationtask1;

import java.util.LinkedList;
import java.util.Scanner;

public class OrientationTask1_4 {

    public static void main(String[] args) {

        LinkedList<Customer> queue = new LinkedList<>();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Queue customer");
            System.out.println("2. Dequeue customer");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    Customer customer = new Customer();

                    customer.setStartTime(System.nanoTime());

                    queue.addFirst(customer);

                    System.out.println(
                            "Customer "
                                    + customer.getId()
                                    + " added to queue");

                    break;

                case 2:

                    if (queue.isEmpty()) {

                        System.out.println("Queue is empty");

                    } else {

                        Customer removedCustomer =
                                queue.removeLast();

                        removedCustomer.setEndTime(
                                System.nanoTime());

                        System.out.println(
                                "Customer "
                                        + removedCustomer.getId()
                                        + " removed");

                        System.out.println(
                                "Time spent in queue: "
                                        + removedCustomer.getTimeSpent()
                                        + " ns");
                    }

                    break;

                case 3:

                    System.out.println("Program ended");
                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
}