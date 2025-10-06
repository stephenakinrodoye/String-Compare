import java.util.Scanner;

public class StringCompareApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for two strings
        System.out.print("Enter the first string: ");
        String firstString = input.nextLine();

        System.out.print("Enter the second string: ");
        String secondString = input.nextLine();

        // Compare the two strings
        int result = firstString.compareTo(secondString);

        // Interpret the result
        if (result < 0) {
            System.out.println("The first string is less than the second string.");
        } else if (result == 0) {
            System.out.println("The first string is equal to the second string.");
        } else {
            System.out.println("The first string is greater than the second string.");
        }

        input.close();
    }
}
