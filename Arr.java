import java.util.*;
public class Arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] a=new int[size];
        for(int i=0;i<size;i++)
            a[i]=sc.nextInt();
            int largest=a[0];
            int smalest=a[0];
            
        
        for(int i=0;i<size;i++){
            if(a[i] > largest) largest=a[i];
            if(a[i] < smalest) smalest=a[i];
        }
        System.out.println("largest number:" +largest);
        System.out.println("smalest number:"+smalest);
        
    
    }
}

