import java.util.Scanner;
public class Area{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double length=sc.nextDouble();
        double breadth=sc.nextDouble();
        double area=length*breadth;
        
        System.out.println("Area of rectangle :" +area);


    }
}