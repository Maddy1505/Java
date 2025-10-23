import java.util.*;
public class Avg_arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] a=new int[size];
        int sum=0;
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
            sum+=a[i];

        }
        double avg=(double)sum/size;
        System.out.println("Sum :"+sum);
        System.out.println("Avg :"+avg);
    }
}
