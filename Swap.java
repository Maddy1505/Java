import java.util.*;
public class Swap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String S=sc.nextLine();
        char[] chars=S.toCharArray();

        for(int i=0;i<chars.length-1;i+=2){
            char temp=chars[i];
            chars[i]=chars[i+1];
            chars[i+1]=temp;
        }
        System.out.print(chars);
    }
}







