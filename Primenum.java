import java.util.Scanner;

public class Primenum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int rev = 0, temp = num;
        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp = temp / 10;
        }

        if (isPrime(num) && isPrime(rev)) {
            System.out.println("twisted prime number");
        } else {
            System.out.println("not a twisted prime number");
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0)
            return false;
        }
        return true;
    }
}