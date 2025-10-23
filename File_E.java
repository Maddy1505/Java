import java.io.*;
import java.util.*;

class Crud_File {
    static void create(String s){
        try {
            File f = new File(s);
            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName() + " | Path: " + f.getAbsolutePath());
            } else {
                System.out.println("File already exists.");
            }
        } catch(Exception e){
            System.out.println(e);
        }
    }

    static void read(String s){
        try {
            File f = new File(s);
            if (!f.exists()) {
                System.out.println("File not found!");
                return;
            }
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);
            String reader;
            while ((reader = br.readLine()) != null) {
                System.out.println(reader);
            }
            br.close();
            fr.close();
        } catch(Exception e){
            System.out.println(e);
        }
    }

    static void write(String s, String text){
        try {
            File f = new File(s);
            FileWriter fw = new FileWriter(f); // overwrite mode
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(text);
            bw.close();
            fw.close();
            System.out.println("Written Successfully");
        } catch(Exception e){
            System.out.println(e);
        }
    }

    static void delete(String s){
        File f = new File(s);
        if (f.delete()) {
            System.out.println("Deleted successfully: " + s);
        } else {
            System.out.println("Failed to delete (maybe file not found).");
        }
    }
    static void append(String s, String text){
        try {
            File f = new File(s);
            FileWriter fw = new FileWriter(f, true); // true-> write without deletting
            BufferedWriter bw = new BufferedWriter(fw);
            bw.append(text);
            bw.close();
            fw.close();
            System.out.println("Written Successfully");
        } catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean f = true;

        while (f) {
            System.out.println("//// 1.Create  2.Read  3.Write  4.Delete  5.Append  6.Exit ////");
            System.out.print("Enter your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            String s, text;

            switch (choice) {
                case 1:
                    System.out.print("Enter file name: ");
                    s = sc.nextLine();
                    create(s);
                    break;
                case 2:
                    System.out.print("Enter file name: ");
                    s = sc.nextLine();
                    read(s);
                    break;
                case 3:
                    System.out.print("Enter file name: ");
                    s = sc.nextLine();
                    System.out.print("Enter Text: ");
                    text = sc.nextLine();
                    write(s, text);
                    break;
                case 4:
                    System.out.print("Enter file name: ");
                    s = sc.nextLine();
                    delete(s);
                    break;
                case 5:
                    System.out.print("Enter file name: ");
                    s = sc.nextLine();
                    System.out.print("Enter Text: ");
                    text = sc.nextLine();
                    append(s, text);
                    break;
                case 6:
                    f = false;  // for exiting the loop
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}