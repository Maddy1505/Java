import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class Maddy_File {
    static int add(int a,int b){
        return a+b;
    }
    static int sub(int a,int b){
        return a-b;
    }
    static int mul(int a,int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("Enter the First Number: ");
            int num1=sc.nextInt();
            System.out.println("Enter the Second Number: ");
            int num2=sc.nextInt();
            System.out.println("Enter Operation(+,-,*): ");
            char op=sc.next().charAt(0);
            int result;

            if(op=='+'){
                result=add(num1,num2);
            }
            else if(op=='-'){
                result=sub(num1,num2);
            }
            else if(op=='*'){
                result=mul(num1,num2);
            }
            else{
                System.out.println("Invalid Operation");
                return;
            }
            FileWriter fw=new FileWriter("Calculation.txt");
            fw.write(num1+" "+op+" "+num2+"="+result);
            fw.close();
            System.out.println("result Written to Calculation.txt");
            BufferedReader br=new BufferedReader(new FileReader("Calculation.txt"));
            String line;
            System.out.println("\n Reading From File: ");
            while((line=br.readLine())!=null){
                System.out.println(line);
            }
            br.close();
        }


        catch (IOException e) {
            System.out.println("File Error: "+e.getMessage());

        }
    }
}
