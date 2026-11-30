import java.util.Scanner;
import java.util.Vector;

public class RangeSearchTest {
    public static void main(String[] args){
        int[] keys = {50, 25, 80, 10, 30, 60, 90, 15, 70, 95}; //values chosen to match lab example
        BinarySearchTree tree = new BinarySearchTree();
        for (int key : keys){
            tree.insert(key);
        }

        Scanner in = new Scanner(System.in);
        System.out.print("Enter the low value: ");
        int low = in.nextInt();
        System.out.print("Enter the high value: ");
        int high = in.nextInt();

        Vector<Integer> result = tree.findInRange(low, high);
        System.out.println("Values greater than " + low + " and less than " + high + ": " + result);
    }
}