
# Restaurant Class

## About the Project

For this project, I created a Java program that stores and displays information about restaurants.

In Part 1, the program asked the user to enter restaurant details, created a Restaurant object using those values, stored it in an ArrayList, and displayed the information in an organized way.

In Part 2, I updated the program to read restaurant information from a text file instead of requiring the user to manually enter the information. The program creates Restaurant objects from the file, stores them in an ArrayList, and randomly selects a restaurant to display.

This project helped me practice working with classes, constructors, getters and setters, user input, file handling, ArrayLists, methods, and random number generation.

## The Properties of the Code

The Restaurant class has six private fields:

- `String name` - Stores the name of the restaurant.
- `int waitTime` - Stores the waiting time in minutes.
- `double rating` - Stores the restaurant's rating.
- `double avgPrice` - Stores the average price of the food.
- `double distance` - Stores the distance to the restaurant.
- `String hoursOpen` - Stores the restaurant's operating hours.

I added the name field to the Restaurant class and updated the constructor, getter, and setter methods to include it.

## Part 1 - Restaurant Objects and User Input

### Getters and Setters

I changed the Restaurant fields to private so they cannot be accessed directly from other classes.

I used getter methods to retrieve information and setter methods to change the information.

For example:

- `getName()` gets the restaurant's name.
- `setName()` changes the restaurant's name.

This helped me understand how to control access to an object's information.

### User Input

In the original version of the Main class, I used a Scanner to ask the user to enter information about a restaurant.

The program asked for:

- Restaurant name
- Wait time
- Rating
- Average price
- Distance
- Operating hours

I included examples in the prompts so the user knew what type of information to enter.

Once the user entered the information, the program used those values to create a Restaurant object.

### ArrayList

I created an `ArrayList<Restaurant>` to store Restaurant objects.

After creating a Restaurant object, I used the `.add()` method to add it to the ArrayList.

This helped me understand how ArrayLists can store multiple objects of the same type.

### toString() Method

I added a `toString()` method to the Restaurant class.

This method returns the restaurant's information as a formatted String instead of displaying the object's default representation.

It makes the information easier to read by showing each field with a label.

## Part 2 - Reading Files and Random Restaurant Selection

### Reading from a Text File

I added a file called `restaurant.txt` to the src folder of the project.

The file contains information about 62 different restaurants.

Instead of manually entering restaurant information, I used a File object and a Scanner object to read the information directly from the text file.

I used a while loop with `.hasNextLine()` to continue reading the file until there were no more lines.

The `.split(",")` method separates the information on each line so that each value can be assigned to the correct Restaurant field.

I also used `Integer.parseInt()` and `Double.parseDouble()` to convert the information from Strings into the correct numerical data types.

### Creating and Storing Restaurant Objects

For each line read from the text file, the program creates a new Restaurant object using the information from that line.

Each Restaurant object is then added to the `ArrayList<Restaurant>` using the `.add()` method.

This allows the program to store all 62 restaurants without having to manually create each object.

### Random Restaurant Selection

I used the Random class to randomly select a restaurant from the ArrayList.

The `.size()` method determines how many restaurants are stored in the ArrayList.

The `.nextInt()` method generates a random index within the size of the ArrayList.

The `.get()` method retrieves the Restaurant object at that index.

The selected restaurant's information is then displayed using the `toString()` method.

Each time the program runs, it has a chance to select a different restaurant.

### Organizing the Code into Methods

I separated the tasks into two methods to make the program easier to read and understand.

- `loadRestaurants()` - Reads the text file, creates Restaurant objects, and adds them to the ArrayList.
- `printRandomRestaurant()` - Randomly selects a Restaurant object from the ArrayList and displays its information.

Organizing the code into separate methods keeps the main method cleaner and makes each part of the program easier to understand.

### Exception Handling

I used a try/catch statement to handle a `FileNotFoundException`.

If the program cannot find the text file, it displays an error message instead of crashing.

I also added a check to see if the ArrayList is empty before attempting to select a random restaurant.

This prevents the program from attempting to select a restaurant when none are available.

## Java Concepts Used

- Classes and objects
- Private data fields
- Constructors
- Getters and setters
- Scanner
- File
- ArrayList
- Random
- While loops
- Conditional statements
- Methods
- Exception handling
- String manipulation
- Data type conversion
- toString()

## Example Output

An example of the output from Part 2 is:

    Restaurants loaded: 62

    Random Restaurant Selection:
    Restaurant: Shawarma Place
    Wait time: 10 minutes
    Rating: 4.0 stars
    Average price: $20.00
    Distance: 3.0 miles
    Hours open: 11:00 AM – 9:00 PM

The restaurant that is displayed may be different each time the program runs because the selection is random.

## Project Files

- `Main.java` - Runs the program, loads the restaurants, and randomly selects a restaurant.
- `Restaurant.java` - Contains the Restaurant fields, constructor, getters, setters, and toString() method.
- `InNOut.java` - Contains code from the earlier version of the project.
- `restaurant.txt` - Contains the information for all 62 restaurants.
- `README.md` - Explains the project and what I learned.

## What I Learned

### Part 1

In Part 1, I learned how to add a new field to a class and update the constructor, getters, and setters.

I also learned how to use Scanner to collect information from the user and create an object using that information.

Using an ArrayList showed me how to store objects in a list, and the toString() method helped me understand how to display information in a cleaner format.

### Part 2

In Part 2, I learned how to use File and Scanner objects to read information from a text file.

I learned how to separate the information, convert it into the correct data types, and use it to create multiple Restaurant objects.

I also learned how to use the Random class to select an object from an ArrayList.

Separating the code into methods helped me understand how to keep a program organized instead of putting everything into the main method.

I also learned that the filename and file path in the Java code must match the actual file location for the program to read it correctly.

Overall, this project helped me better understand how different Java concepts can work together to create a functional program.

## How to Run the Program

1. Open the project in IntelliJ IDEA.
2. Make sure Main.java, Restaurant.java, and restaurant.txt are inside the src folder.
3. Open Main.java.
4. Run the main method.
5. The program will load all 62 restaurants from the text file.
6. View the randomly selected restaurant in the console.
7. Run the program again to randomly select another restaurant.
