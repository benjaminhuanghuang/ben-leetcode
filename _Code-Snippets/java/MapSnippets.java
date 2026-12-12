import java.util.*;

public class MapSnippets {
    public static void main(String[] args) {
        // Create a map and add entries
        Map<String, Integer> myMap = new HashMap<>();
        myMap.put("one", 1);
        myMap.put("two", 2);
        myMap.put("three", 3);

        // Accessing values from the map
        System.out.println(myMap.get("two")); // Output: 2

        // Create a map from key-value pairs (Java 9+)
        Map<String, String> myMap3 = Map.of(
                "key1", "value1",
                "key2", "value2",
                "key3", "value3"
        );
        System.out.println(myMap3.get("key1")); // Output: 'value1'

        // values() / keySet() return views backed by the map
        Collection<Integer> values = myMap.values();
        Set<String> keys = myMap.keySet();

        // Check if a key exists in the Map
        System.out.println(myMap.containsKey("key1")); // Output: false
        System.out.println(myMap.containsKey("one")); // Output: true

        // Get default value if key doesn't exist
        myMap.getOrDefault("keyN", 0);

        /*------------------------------------
        Iterating over a Map
        ------------------------------------*/
        for (Map.Entry<String, Integer> entry : myMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        /*------------------------------------
        Word Pattern style lookups

        Note: unlike plain JS objects, HashMap.get() returning null
        and HashMap.containsKey() do NOT have the "constructor"/prototype
        pollution pitfalls that JS object-as-map has.
        ------------------------------------*/
        Map<Character, Integer> romanToIntMap = new HashMap<>();
        romanToIntMap.put('I', 1);
        romanToIntMap.put('V', 5);
        romanToIntMap.put('X', 10);
        romanToIntMap.put('L', 50);
        romanToIntMap.put('C', 100);
        romanToIntMap.put('D', 500);
        romanToIntMap.put('M', 1000);
        String romanStr = "IVX";
        int curr = romanToIntMap.get(romanStr.charAt(1));

        Map<Character, Character> stMap = new HashMap<>();
        if (!stMap.containsKey('a')) {
            // if 'a' is not in the map, add it
            stMap.put('a', 'b');
        }

        // Use merge/getOrDefault to accumulate frequency counts
        Map<Character, Integer> charFreq = new HashMap<>();
        charFreq.merge('a', 1, Integer::sum);

        /*------------------------------------
        Get the "first" key
        LinkedHashMap preserves insertion order so this is well-defined;
        a plain HashMap gives no ordering guarantee.
        ------------------------------------*/
        Map<String, Integer> wordCount = new LinkedHashMap<>();
        wordCount.put("one", 1);
        wordCount.put("two", 2);
        wordCount.put("three", 3);

        String firstKey = wordCount.keySet().iterator().next();
    }
}
