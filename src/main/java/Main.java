import java.util.Scanner;

public class Main {

    private static Boolean compareTreesEqual(Node<Integer> t1, Node<Integer> t2) {
        if (t1 == null) {
            if (t2 == null) return true;
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t2 == null) {
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t1.getData().compareTo(t2.getData()) != 0) {
            System.out.println("T1 has " + t1.getData() + " and T2 has " + t2.getData());
        }
        return ((t1.getData().compareTo(t2.getData()) == 0) &&
                compareTreesEqual(t1.getLeft(),t2.getLeft()) &&
                compareTreesEqual(t1.getRight(),t2.getRight()));
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BST<Integer> myTree = new BST<>();
        BST<Integer> myRTree = new BST<>();
        int option;
        int val;
        int low, high;
        do {
            System.out.print("\n0 - Quit, 1 - Insert, 2 - Find, 3 - Remove, 4 - PrintTrees, 5 - Range: ");
            option = scanner.nextInt();
            switch (option) {
                case 0:
                    break;
                case 1:
                    System.out.print("Value to insert: ");
                    val = scanner.nextInt();
                    myTree.insert(val);
                    myRTree.recurInsert(val);
                    break;
                case 2:
                    System.out.print("Value to find: ");
                    val = scanner.nextInt();
                    if (myTree.find(val) == null) {
                        System.out.println(val + " not found in non recursively built tree");
                    }
                    else {
                        System.out.println(val + " found in non recursively built tree");
                    }
                    if (myRTree.recurFind(val) == null) {
                        System.out.println(val + " not found in recursively built tree");
                    }
                    else {
                        System.out.println(val + " found in recursively built tree");
                    }
                    break;
                case 3:
                    System.out.print("Value to remove: ");
                    val = scanner.nextInt();
                    if (myTree.remove(val)) {
                        System.out.println(val + " successfully removed from non recursively built tree");
                        myRTree.recurRemove(val);
                        if (compareTreesEqual(myTree.getRoot(),myRTree.getRoot())) {
                            System.out.println(val + " successfully removed from recursively built tree");
                        }
                        else {
                            System.out.println(val + " not removed from recursively built tree");
                        }
                    }
                    else {
                        System.out.println(val + " not removed from non recursively built tree");
                        myRTree.recurRemove(val);
                        if (compareTreesEqual(myTree.getRoot(),myRTree.getRoot())) {
                            System.out.println(val + " not removed from recursively built tree");
                        }
                        else {
                            System.out.println(val + " successfully removed from recursively built tree");
                        }
                    }
                    break;
                case 4:
                    System.out.println("Non recursively built tree: ");
                    myTree.printTree();
                    System.out.println("\nRecursively built tree:");
                    myRTree.printTree();
                    break;
                case 5:
                    System.out.print("Low value: ");
                    low = scanner.nextInt();
                    System.out.print("High value: ");
                    high = scanner.nextInt();
                    System.out.println("Values between " + low + " and " + high + ": "
                            + myTree.getValuesInRange(low, high));
                    break;
            }
        } while (option != 0);
    }
}