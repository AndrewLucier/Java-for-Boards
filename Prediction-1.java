// Import the necessary libraries
// We need to get lots of user input so we will use the scanner class library
import java.util.Scanner; // To get user input Step 1

// Create a class
public class Prediction{
    // Create the main method the entry point of our program
    public static void main (String[] args){
        // Display a title to our user
        System.out.println("\n\n\t*** Does Your Favorite Cartoon Make the Top 10 of All Time? Find Out! ***\n");
        // Let the user know what this program does aka Program Description
        System.out.println("This app takes user input and runs it through an Algorithm in Java");
        System.out.println("to help figure out if your favorite cartoon cracks the top 10 list of all time!");
        System.out.println("Let's get you started right now!");

        // Ask the user which class name they would like to take
        System.out.println("What is the name of your cartoon?");

        // Create a Scanner object so we can get user input later, this is step 2 of 4 to get user input
        Scanner scannerObject = new Scanner(System.in); // Step 2
        // Step 3 of 4 to get user inpout is to make a string variable to hold the user input
        String userInput = "";

        // Step 4 of getting user input is to use the scanner object to get the user input
        userInput = scannerObject.nextLine(); // Step 4

        // Episode amount of the cartoon
        System.out.println("F = How many episodes has your cartoon had?");
        // Get the user input for the episode amount
        int F = scannerObject.nextInt();

        // Season amount for the cartoon
        System.out.println("C = How many seasons has your cartoon had?");
        // Get the user input for the season amount
        int C = scannerObject.nextInt();

        // Determine if the cartoon has any significance in pop culture
        System.out.println("N = Does your cartoon have any pop culture significance (2 = No or 1 = Yes)?");
        // Get the user input for pop culture significance
        int N = scannerObject.nextInt();

        // Enjoyment level of the cartoon
        System.out.println("H = On a scale of 1-10, how much do you enjoy this cartoon?");
        // Get the user input for the cartoon enjoyment level
        int H = scannerObject.nextInt();

        // Critic score
        System.out.println("P = What is the critic score for the match quality of this cartoon from bad to excellent (Example: .70 would be 70%, you can use IMDb for this or others)?");
        // Get the user input for the cartoon critic score
        float P = scannerObject.nextFloat();

        // Yes or no: recommend to friends/family
        System.out.println("R = Would you recommend this cartoon to friends/family (2 = No or 1 = Yes)?");
        // Get the user input for their recommendation
        int R = scannerObject.nextInt();

        // Age of the cartoon
        System.out.println("S = How old is this cartoon?");
        // Get the user input for the cartoon age
        int S = scannerObject.nextInt();

        // Here is the x factor, the algorithm that will help calculate if they crack the top 10
        float x= 0.07f;

        // Finally we use this equation to help find the result of the info compiled above
        // Here is the equation to use in your code. You will have to convert this to Java.
        // ((F +(C/N) + H * (P /R *S)) *X) = A
        float a = ((F +(C/N) + H * (P /R *S)) * x);

        // Display a message giving them a result
        System.out.println("The result from the info you have given me is: " + a);

        // Messages for if their cartoon does or does not
        if (a >= 1) {
            System.out.println("Your cartoon would make the top 10 of all time!");
        } else{
            System.out.println("Sorry. It would not make the list. Try another cartoon some time though!");
        }

        // Close the scanner object
        scannerObject.close();
    }
}