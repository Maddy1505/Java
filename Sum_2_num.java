import java.util.Scanner;
public class Sum_2_num{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(), b=sc.nextInt();
        // float f1=sc.nextFloat();
        // float f2=sc.nextFloat();

        System.out.println("Enter first number:" +a);
        System.out.println("Enter Second number:" +b);
        System.out.println("The sum of Multiple :"+(a*b));
        System.out.println("The sum of Add :"+(a+b));
        System.out.println("The sum of Subration :"+(b-a));
        System.out.println("The sum of Divition :"+(a/b));
        System.out.println("The sum of Madules :"+(a%b));

        float f1=sc.nextFloat();
        float f2=sc.nextFloat();

        System.out.println("Enter the first float number :"+f1);
        System.out.println("Enter the Second float number :"+f2);

        System.out.printf(" The sum of Float :"+(a/b));
        System.out.printf("\n The sum of Double :"+(a*b));


    }
}