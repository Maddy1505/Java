import java.util.*;
public class Int_Num_Count {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int count=0;
        for(int i=0;i<a;i++){
            a=a/10;
            count=count+1;

        }
        System.out.print(count);
    }
}
