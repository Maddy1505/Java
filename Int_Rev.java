import java.util.*;
public class Int_Rev {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int temp=num;
        int rev=0;
        int count=0;
        int Max=Integer.MAX_VALUE;
        while (temp>0) {
            int rem=temp%10;
            rev=rev*10+rem;
            if(rev>rem){
                rem=rev;
            }
            temp/=10;
            count++;

            
        }
        System.out.println(count);
        System.out.println(rev);
    }
}
