import java.util.*;
public class Special_ch_count {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String S=sc.nextLine();
        int specialcount=0;
        for(int i=0;i<S.length();i++){
            char ch=S.charAt(i);
            if(!Character.isLetter(ch)){
                specialcount++;
            }
        }
        System.out.println(specialcount);

    }
}
