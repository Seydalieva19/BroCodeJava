import java.util.Scanner;

public class Madlibsgame {
    public static void main(String[] args) {

        Scanner imput = new Scanner(System.in);

        System.out.print("Enter the Adjectives(description):");
        String adjectives1 = imput.nextLine();
        System.out.print("Enter the Noun(object):");
        String noun = imput.nextLine();
        System.out.print("Enter the Adjectives(description):");
        String adjectives2 = imput.nextLine();
        System.out.print("Enter the Verb end with -ing:");
        String verb = imput.nextLine();


        System.out.println("Something "  + adjectives1 + " happened to me today.");
        System.out.println("Today, while I was at the " + noun + ".");
        System.out.println("A " + adjectives2 + " cat had entered a shop.");
        System.out.println("The staff and security guards were " + verb + " after it to catch it.");
        System.out.println("The scene was extremely funny.");


    }
}
