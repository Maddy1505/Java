import java.util.Scanner;

public class StringIndexPrinter {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String[] inputs = new String[3];

        // Reading three input strings
        for (int i = 0; i < 3; i++) {
            inputs[i] = scn.nextLine();
        }

        // Printing indexed strings with a for loop
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + " " + inputs[i]);
        }
    }
}