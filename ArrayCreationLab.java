/**
 * Ayah Abdalla
 * Course: Java I
 * Date: 09/30/2025
 *
 * Array creation lab, tests different ways to create an array in 4 parts
 */
import java.util.Scanner;

public class ArrayCreationLab {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // part 1: declare then initialize
        int[] scores;
        scores = new int[5];
        System.out.println("Array Length: " + scores.length);

        // part 2: declare then initialize in one line
        String[] colors = {"Red","Green","Blue"};

        for (String color : colors){
            System.out.println(color);
        }

        // part 3: fill array by index
        double[] prices = new double[3];
        prices[0] = 9.99;
        prices[1] = 14.50;
        prices[2] = 20.00;
        for (double price : prices) {
            System.out.print(price + " ");
        }
        System.out.println(" "); // for formating

        // part 4: user input for size & items
        String[] foods;
        int userSize;
        // prompts the user for size
        System.out.println("How many favorite foods? ");
        userSize = scanner.nextInt();
        scanner.nextLine();
        foods = new String[userSize];

        // for loop for taking in user choice
        for (int i = 0; foods.length > i; i++){
            System.out.print("Enter food #" + (i + 1) + ": ");
            foods[i] = scanner.nextLine();
        }

        System.out.print("Your favorite foods are: ");

        // for loop for string output
        for  (String food : foods){
            System.out.print(food + " ");
        }
    }
}
