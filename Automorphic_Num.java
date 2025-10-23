import java.util.*;

public class Automorphic_Num {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int temp=num;
        int count=0;
        while(temp>0){
            int rem=temp%10;
            temp/=10;
            count++;
        }
        int t=1;
        for(int i=1;i<=count;i++){
            t=t*10;

        }
        int sq=num*num;
        int rem=sq%t;
        if(num==rem){
            System.out.println("Automorphic Number");
        }else{
            System.out.println("Not Automorphic Number");
        }
    }
}
