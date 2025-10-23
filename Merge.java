import java.util.*;
public class Merge {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int[] a1=new int[a];
        int[] a2=new int[b];
        for(int i=0;i<a;i++){
            a1[i]=sc.nextInt();
        }
        for(int i=0;i<b;i++){
            a2[i]=sc.nextInt();
        }
        int[] merged=new int[a1.length+a2.length];
        System.arraycopy(a1, 0, merged, 0, a1.length);
        System.arraycopy(a2, 0, merged, a1.length, a2.length);
        System.out.println(Arrays.toString(merged));

    }
}
