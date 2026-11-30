import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Vector;

public class BinarySearchTree {
    private Node root;
    private int size;

    public boolean insert(int key){
        if (root == null){
            root = new Node(key);
            size = 1;
            return true;
        }
        Node cur = root;
        while (true){
            if (key == cur.key){
                return false; //avoids inserting duplicates into tree
            }
            if (key < cur.key){
                if (cur.left == null){
                    cur.left = new Node(key);
                    size ++;
                    return true; //returns true when key is added
                }
                cur = cur.left;
            } else {
                if (cur.right == null){
                    cur.right = new Node(key);
                    size ++;
                    return true;
                }
                cur = cur.right;
            }
        }
    }

    public Vector<Integer> findInRange(int low, int high){
        Vector<Integer> result = new Vector<>();
        collectInRange(root, low, high, result); //calls helper function
        return result;
    }

    private void collectInRange(Node node, int low, int high, Vector<Integer> result){
        if (node == null){
            return;
        }
        if (node.key > low){
            collectInRange(node.left, low, high, result);
        }
        if (node.key > low && node.key < high){
            result.add(node.key);
        }
        if (node.key < high){
            collectInRange(node.right, low, high, result);
        }
    }

    public int getSize(){
        return size;
    }
}
