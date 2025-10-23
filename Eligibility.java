import java.util.*;
public class Eligibility {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        if(age<18){
            System.out.println("Eligibible");
        }else{
            System.out.println("Not Eligible");
        }
    }
}
