import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the value :");
        int src=obj.nextInt();
        for(int i=0; i<=7; i++){
        System.out.println("\n ----"+i+"----");
        System.out.println("Value of :" +(++src));
        System.out.println("After of :" +(src++));
        System.out.println("Before of :" +(--src));
        System.out.println("Pre of :"+(src--));
        }
        obj.close();
    }
}
