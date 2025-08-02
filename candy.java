import java.util.Scanner;

public class CandyShop {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] candies = {"Chocolate Bar", "Gummy Bears", "Lollipop", "Sour Candy"};
        int[] prices = {10, 5, 3, 4}; // Prices in arbitrary units

        System.out.println("Welcome to the Candy Shop!");
        System.out.println("Please select a candy:");

        for (int i = 0; i < candies.length; i++) {
            System.out.printf("%d. %s - $%d%n", i + 1, candies[i], prices[i]);
        }

        System.out.print("Enter your choice (1-" + candies.length + "): ");
        int choice = scanner.nextInt();

        if (choice >= 1 && choice <= candies.length) {
            System.out.println("You selected: " + candies[choice - 1]);
            System.out.println("Please pay: $" + prices[choice - 1]);
        } else {
            System.out.println("Invalid choice. No candy for you!");
        }

        scanner.close();
    }
}
