import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    public static void main(String[] args) {

        // Create an ArrayList to store Restaurant objects
        ArrayList<Restaurant> restaurants = new ArrayList<Restaurant>();

        // Load restaurants from the text file
        loadRestaurants(restaurants);

        // Print a random restaurant
        printRandomRestaurant(restaurants);
    }

    // Read the text file and create Restaurant objects
    public static void loadRestaurants(ArrayList<Restaurant> restaurants) {

        File file = new File("src/restaurant.txt");

        try {
            Scanner input = new Scanner(file, "UTF-8");

            while (input.hasNextLine()) {

                String line = input.nextLine();

                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Separate the restaurant information
                String[] data = line.split(",");

                String name = data[0];
                double rating = Double.parseDouble(data[1]);
                double distance = Double.parseDouble(data[2]);
                double avgPrice = Double.parseDouble(data[3]);
                int waitTime = Integer.parseInt(data[4]);
                String hoursOpen = data[5];

                // Create a Restaurant object
                Restaurant restaurant = new Restaurant(
                        name, waitTime, rating,
                        avgPrice, distance, hoursOpen
                );

                // Add the restaurant to the ArrayList
                restaurants.add(restaurant);
            }

            input.close();

            System.out.println("Restaurants loaded: " + restaurants.size());

        } catch (FileNotFoundException e) {
            System.out.println("Error: Restaurant file not found.");
            System.out.println("File location: " + file.getAbsolutePath());
        }
    }

    // Select and print a random restaurant
    public static void printRandomRestaurant(ArrayList<Restaurant> restaurants) {

        if (restaurants.isEmpty()) {
            System.out.println("No restaurants are available.");
            return;
        }

        // Create a Random object
        Random random = new Random();

        // Select a random index from the ArrayList
        int index = random.nextInt(restaurants.size());

        // Get the restaurant at the selected index
        Restaurant restaurant = restaurants.get(index);

        // Print the restaurant information
        System.out.println();
        System.out.println("Random Restaurant Selection:");
        System.out.println(restaurant);
    }
}
