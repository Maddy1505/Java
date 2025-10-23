import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class UnionOfLists {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for the first list
        System.out.print("Enter the number of elements in the first list: ");
        int n1 = scanner.nextInt();
        List<Integer> list1 = new ArrayList<>();
        System.out.println("Enter the elements of the first list:");
        for (int i = 0; i < n1; i++) {
            list1.add(scanner.nextInt());
        }

        // Input for the second list
        System.out.print("Enter the number of elements in the second list: ");
        int n2 = scanner.nextInt();
        List<Integer> list2 = new ArrayList<>();
        System.out.println("Enter the elements of the second list:");
        for (int i = 0; i < n2; i++) {
            list2.add(scanner.nextInt());
        }

        // Find the union of the two lists
        Set<Integer> unionSet = new HashSet<>(list1);
        unionSet.addAll(list2);

        // Check for common elements
        boolean hasCommonElements = false;
        for (Integer element : list1) {
            if (list2.contains(element)) {
                hasCommonElements = true;
                break;
            }
        }

        if (!hasCommonElements) {
            System.out.println(-1);
        } else {
            System.out.println("Union of the two lists: " + unionSet);
        }
    }
}