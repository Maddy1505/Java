import java.util.*;
public class Arr_EO {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int[] arr=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<a;i++){
            if(arr[i]%2==0){
                System.out.println(arr[i]+ " Even");
            }
            else{
                System.out.println(arr[i]+ " Odd");
            }
        }
    }
}
