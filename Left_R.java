import java.util.*;
class Left_R {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int l=sc.nextInt();
        l=l%n;
        for(int i=0,j=n-1;i<j;i++,j--){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        for(int i=0,j=l;i<j;i++,j--){
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        System.out.println();
        for(int i=l+1,j=n-1;i<j;i++,j--){
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        for(int num : a) System.out.print(num+" ");

    }
    
}
