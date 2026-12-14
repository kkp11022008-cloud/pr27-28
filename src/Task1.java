import java.util.HashSet;
import java.util.TreeSet;

public class Task1 {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("pear");
        hashSet.add("apple");
        hashSet.add("orange");
        hashSet.add("banana");
        hashSet.add("grape");
        System.out.println("HashSet:");
        System.out.println(hashSet);
        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println("TreeSet:");
        System.out.println(treeSet);
    }
}
