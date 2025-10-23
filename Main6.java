import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int src = obj.nextInt();

        for (int i = 0; i < 1; i++) {
            System.out.println("\n--- Iteration " + i + " ---");

            System.out.println("Original value: " + src);
            System.out.println("Pre-increment (++src): " + (++src));
            System.out.println("Post-increment (src++): " + (src++));
            System.out.println("After post-increment value: " + src);
            System.out.println("Pre-decrement (--src): " + (--src));
            System.out.println("Post-decrement (src--): " + (src--));
            System.out.println("After post-decrement value: " + src);
        }

        obj.close();
    }
}
