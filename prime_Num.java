import java.util.*;
public class prime_Num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        boolean isPrime=true;
        if(num>-1){
            for(int i=0;i*i<num;i++){
                if(num%2==0){
                    isPrime=false;
                }
            }
            if(isPrime){
                System.out.println("prime Num is "+num+"Prime :");
            }else{
                System.out.println("Not prime Num is "+num+"Not :");
            }
        }else{
            System.out.println("the num is"+num+"Negative :");
        }

        }
    }

