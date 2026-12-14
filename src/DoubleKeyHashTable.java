public class DoubleKeyHashTable {
    private static final int TABLE_SIZE = 17;
    private static final double MIN_KEY = -100.0;
    private static final double MAX_KEY = 100.0;
    private Entry[] table;
    private static class Entry {
        double key;
        String value;
        Entry next;
        Entry(double key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    public DoubleKeyHashTable() {
        table = new Entry[TABLE_SIZE];
    }
    private int hash(double key) {
        if (Double.isNaN(key) || Double.isInfinite(key)
                || key < MIN_KEY || key > MAX_KEY) {
            throw new IllegalArgumentException(
                    "Ключ должен находиться в диапазоне от -100 до 100"
            );
        }
        int index = (int) (TABLE_SIZE * (key - MIN_KEY)
                / (MAX_KEY - MIN_KEY));
        if (index == TABLE_SIZE) {
            index = TABLE_SIZE - 1;
        }
        return index;
    }
    public void put(double key, String value) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Entry newEntry = new Entry(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
    }
    public String get(double key) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
    public boolean remove(double key) {
        int index = hash(key);
        Entry current = table[index];
        Entry previous = null;
        while (current != null) {
            if (current.key == key) {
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
        DoubleKeyHashTable table = new DoubleKeyHashTable();
        table.put(12.5, "Первый элемент");
        table.put(13.0, "Второй элемент");
        table.put(-4.75, "Третий элемент");
        table.put(20.0, "Четвёртый элемент");
        System.out.println(table.get(12.5));
        System.out.println(table.get(13.0));
        System.out.println(table.remove(13.0));
        System.out.println(table.get(13.0));
    }
}
