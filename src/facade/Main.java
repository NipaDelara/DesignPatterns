package facade;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ApiFacade facade = new ApiFacade();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== API Facade =====");
            System.out.println("1. Random Chuck Norris joke");
            System.out.println("2. Get user information");
            System.out.println("3. Custom API request");
            System.out.println("4. Test invalid URL");
            System.out.println("5. Test missing attribute");
            System.out.println("6. Test HTTP error");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            try {

                switch (choice) {

                    case "1":
                        // First API
                        String joke = facade.getAttributeValueFromJson(
                                "https://api.chucknorris.io/jokes/random",
                                "value");

                        System.out.println("Joke: " + joke);
                        break;

                    case "2":
                        // Second API
                        String name = facade.getAttributeValueFromJson(
                                "https://jsonplaceholder.typicode.com/users/1",
                                "name");

                        System.out.println("User name: " + name);
                        break;

                    case "3":
                        // User enters API URL and attribute
                        System.out.print("Enter API URL: ");
                        String url = scanner.nextLine();

                        System.out.print("Enter attribute name: ");
                        String attribute = scanner.nextLine();

                        String result =
                                facade.getAttributeValueFromJson(
                                        url, attribute);

                        System.out.println("Result: " + result);
                        break;

                    case "4":
                        // Test invalid URL
                        facade.getAttributeValueFromJson(
                                "invalid-url", "value");
                        break;

                    case "5":
                        // Test missing attribute
                        facade.getAttributeValueFromJson(
                                "https://jsonplaceholder.typicode.com/users/1",
                                "unknownAttribute");
                        break;

                    case "6":
                        // Test unsuccessful HTTP request
                        facade.getAttributeValueFromJson(
                                "https://jsonplaceholder.typicode.com/users/999999",
                                "name");
                        break;

                    case "0":
                        System.out.println("Program closed.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (IOException e) {

                System.out.println(
                        "API Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Attribute Error: " + e.getMessage());
            }
        }
    }
}
