package Searching;


import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Store sorted port numbers
        int[] ports = {
                21, 22, 25, 53, 80, 110, 143, 443, 3306
        };

        // 2. Ask user to enter port number
        System.out.print("Enter port number: ");
        int searchPort = input.nextInt();

        // 3. Binary Search
        int low = 0;
        int high = ports.length - 1;
        int position = -1;
        int comparisons = 0;

        while (low <= high) {

            int mid = (low + high) / 2;
            comparisons++;

            if (ports[mid] == searchPort) {

                position = mid;
                break;

            } else if (searchPort > ports[mid]) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        // 4. Display results
        if (position != -1) {

            System.out.println("\nPort found!");
            System.out.println("Port Number: " + ports[position]);
            System.out.println("Position: " + (position + 1));
            System.out.println("Number of comparisons: " + comparisons);

        } else {

            System.out.println("Port not found");
        }

        input.close();
    }
}
