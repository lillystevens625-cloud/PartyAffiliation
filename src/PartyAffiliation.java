// Prompt user for political party (D, R, I)
// If D → "You get a Democratic Donkey"
// If R → "You get a Republican Elephant"
// If I → "You get an Independent Person"
// Else → "You get Other"

import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your party affiliation (D, R, I): ");
        String input = in.nextLine().toUpperCase();

        if (input.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (input.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (input.equals("I")) {
            System.out.println("You get an Independent Person.");
        } else {
            System.out.println("You get Other.");
        }

    }
}
