[Main.java](https://github.com/user-attachments/files/35542434/Main.java)

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        boolean start = true;
        Scanner scanner = new Scanner(System.in);

        // Create a Store that appends to products.js
        Store store = new Store("shop.db", scanner);

        // Call the method whenever you need to add a product
        store.addProduct();   // prompts user for input

        /*
        while(start) {

            System.out.println("Market Management System");
            System.out.println("1. Manager");
            System.out.println("2. Customer");
            System.out.println("3. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1: store.addProduct();

            }

        }

        */
        scanner.close();
    }
}
