
import java.util.Scanner;

public class Maddy2{
    public static void main(String[] args) {
        Scanner raj = new Scanner(System.in);
        float mileage=raj.nextFloat();
        int liters=raj.nextInt();
        int distance=raj.nextInt();
        float result=mileage*liters;
        if(result>=distance){
            System.out.println("can reach");
        }
        else{
            System.out.println("cannot reach");
        }
    }
}