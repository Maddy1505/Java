import java.util.*;
public class Arr_TF {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] a=new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();

        }
        int[] b=new int[size];
        for(int i=0;i<size;i++){
            b[i]=sc.nextInt();
        }
        Arrays.sort(a);
        Arrays.sort(b);
        boolean isEqual = Arrays.equals(a, b);
        // System.out.println(a);
        // System.out.println(b);
        System.out.println(isEqual);

    }
}
