import java.util.*;

public class Compare {
    public static <K, V extends Comparable<? super V>> Map<K, V> sortByValue(Map<K, V> map) {
        // 1. Create a List of Map.Entry objects from the HashMap's entrySet()
        List<Map.Entry<K, V>> list = new LinkedList<>(map.entrySet());

        // 2. Sort the List using Collections.sort() and a custom Comparator
        Collections.sort(list, new Comparator<Map.Entry<K, V>>() {
            @Override
            public int compare(Map.Entry<K, V> o1, Map.Entry<K, V> o2) {
                return o1.getValue().compareTo(o2.getValue()); // Sorts in ascending order of values
            }
        });

        // 3. Create a LinkedHashMap to store the sorted entries and preserve order
        Map<K, V> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }

}
