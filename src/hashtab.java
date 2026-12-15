import java.util.PriorityQueue;
public class hashtab {
    private static final int SIZE = 16;
    private static Entry[] table;
    private static class Entry {
        String key;
        String value;
        Entry next;
        Entry(String key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    public static int hashtabHash(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        return Math.floorMod(key.hashCode(), SIZE);
    }
    public static void hashtabInit() {
        table = new Entry[SIZE];
    }
    public static void hashtabAdd(String key, String value) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        if (table == null) {
            hashtabInit();
        }
        int index = hashtabHash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Entry newEntry = new Entry(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
    }
    public static String hashtabLookup(String key) {
        if (table == null || key == null) {
            return null;
        }
        int index = hashtabHash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
    public static boolean hashtabDelete(String key) {
        if (table == null || key == null) {
            return false;
        }
        int index = hashtabHash(key);
        Entry current = table[index];
        Entry previous = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }
    public static void main(String[] args) {
        hashtabInit();
        hashtabAdd("apple", "Яблоко");
        hashtabAdd("orange", "Апельсин");
        hashtabAdd("banana", "Банан");
        hashtabAdd("grape", "Виноград");
        hashtabAdd("lemon", "Лимон");
        hashtabAdd("peach", "Персик");
        hashtabAdd("cherry", "Вишня");
        hashtabAdd("melon", "Дыня");
        hashtabAdd("pear", "Груша");
        hashtabAdd("plum", "Слива");
        System.out.println("Поиск apple:");
        System.out.println(hashtabLookup("apple"));
        System.out.println("Удаление pear:");
        System.out.println(hashtabDelete("pear"));
        System.out.println("Поиск pear после удаления:");
        System.out.println(hashtabLookup("pear"));

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        int[] numbers = {8, 3, 10, 1, 6, 4, 9, 2, 7, 5};
        for (int number : numbers) {
            queue.offer(number);
        }
        System.out.println("Извлечённые элементы очереди:");
        for (int i = 0; i < 4; i++) {
            System.out.println(queue.poll());
        }
    }
}
