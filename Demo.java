import java.util.*;
public class Demo{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] st=s.split(" ");
        for (int i=s.length()-1;i>=0;i--){
            System.out.println(st[i]);
        if(i>0)System.out.print(" ");
        }
        
    }
}