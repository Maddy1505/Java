import java.util.*;
public class Switch {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int seat = sc.nextInt();
    if(seat>72){
        System.out.println("invalid");
    }

    int res =seat%8;
    switch(res){
        case 1,4:
            System.out.println("Lower");
            break;
        case 2,5:
            System.out.println("Middle");
            break;
        case 3,6:
            System.out.println("Upper");
            break;

        case 7:
            System.out.println("Side lower");
            break;
        case 8:
            System.out.println("Side Upper");
            break;
        default :
            System.out.println("invalid seat");
            break;
    }
}
    }

