package Searching;


import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Store IP addresses in an array
        String[] ipAddresses = {
                "192.168.1.15",
                "192.168.1.10",
                "192.168.1.25",
                "192.168.1.12",
                "192.168.1.20"
        };

        // 2. Ask user to enter IP address
        System.out.print("Enter IP address: ");
        String searchIP = input.nextLine();

        // 3. Linear Search
        boolean found = false;

        for (int i = 0; i < ipAddresses.length; i++) {

            if (ipAddresses[i].equals(searchIP)) {

                System.out.println("\nDevice found!");
                System.out.println("IP Address: " + ipAddresses[i]);
                System.out.println("Position: " + (i + 1));

                found = true;
                break;
            }
        }

        // 4. Display message if not found
        if (!found) {
            System.out.println("Device not found in the network");
        }

        input.close();
    }
}

