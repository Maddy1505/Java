import java.util.*;
public class Maddy3{
    public static void main(String[] args){

    Scanner obj =new Scanner(System.in);
    int age = obj.nextInt();
    if( 0<age && age<=12){
        System.out.println("kids");
    }
    else if(13<=age && age<=19){
        System.out.println("Child");
    }
    else if(20<=age && age<=60){
        System.out.println("Adult");
    }
    else if(60<=age && age<=120){
        System.out.println("Senior");
    }
    else{
        System.out.println("Invalied");
    }
}
}