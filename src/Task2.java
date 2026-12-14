import java.util.HashMap;
import java.util.Map;

public class Task2 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов#1", "Алексей");
        people.put("Петров#2", "Анна");
        people.put("Сидоров#3", "Алексей");
        people.put("Смирнов#4", "Мария");
        people.put("Кузнецов#5", "Анна");
        people.put("Попов#6", "Дмитрий");
        people.put("Васильев#7", "Мария");
        people.put("Иванов#8", "Мария");
        people.put("Орлов#9", "Алексей");
        people.put("Соколов#10", "Мария");
        return people;
    }
    public static int getSameFirstNameCount(Map<String, String> people) {
        HashMap<String, Integer> counts = new HashMap<>();
        for (String name : people.values()) {
            if (counts.containsKey(name)) {
                counts.put(name, counts.get(name) + 1);
            } else {
                counts.put(name, 1);
            }
        }
        int result = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                result = result + count;
            }
        }
        return result;
    }
    public static int getSameLastNameCount(Map<String, String> people) {
        HashMap<String, Integer> counts = new HashMap<>();
        for (String personKey : people.keySet()) {
            int index = personKey.indexOf("#");
            String lastName = personKey.substring(0, index);
            if (counts.containsKey(lastName)) {
                counts.put(lastName, counts.get(lastName) + 1);
            } else {
                counts.put(lastName, 1);
            }
        }
        int result = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                result = result + count;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Map<String, String> people = createMap();
        int sameFirstNames = getSameFirstNameCount(people);
        int sameLastNames = getSameLastNameCount(people);
    }
}
