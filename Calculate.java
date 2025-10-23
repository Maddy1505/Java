import java.util.Scanner;
public class Calculate{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the principal:");
        int p=sc.nextInt();
        System.out.print("Enter Rate:");
        int r=sc.nextInt();
        System.out.print("Enter Time:");
        int t=sc.nextInt();
        int res=(p*r*t)/100;
        System.out.println("Simple Interest:" +res);



    }
}