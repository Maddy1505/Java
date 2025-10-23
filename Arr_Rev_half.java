import java.util.*;
public class Arr_Rev_half {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int half=n/2;
        for(int i=0;i<half;i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=n-1;i>=half;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
