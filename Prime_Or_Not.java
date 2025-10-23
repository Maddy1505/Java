import java.util.*;
public class Prime_Or_Not {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        boolean prime=true;
        // int flag=0;
        for(int i=1;i<a;i++){
            if(a%i==0){
                // System.out.println("Yes");
                prime=false;
                break;
            }
        }
        if(prime==true){
            System.out.println("Prime num :"+a);
        }else{
            System.out.println("Not a prime num :"+a);
        }
    }
}
