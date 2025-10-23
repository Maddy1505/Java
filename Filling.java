import java.util.*;
public class Filling {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int[] arr=new int[a];
        Arrays.fill(arr, 8);
        System.out.println("Filling Number :"+Arrays.toString(arr));
    }
}
