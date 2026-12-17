import java.util.*;

public class HashMapUtility {
    public static void main(String[] args) {
        // Sort by values
        Map<String, Integer> map = Map.of(
                "apple", 5,
                "banana", 2,
                "mango", 8,
                "grape", 3);

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a, b) -> a.getValue() - b.getValue());

        Map<String, Integer> result = new LinkedHashMap<>();

        for (Map.Entry<String, Integer> entry : list) {
            result.put(entry.getKey(), entry.getValue());
        }

        System.out.println(result);

        // Sort by Values then by Keys
        Map<String, Integer> map1 = Map.of(
                "banana", 3,
                "apple", 3,
                "mango", 5,
                "grape", 2,
                "cherry", 5);
        List<Map.Entry<String, Integer>> list1 = new ArrayList<>(map1.entrySet());
        list1.sort((a, b) -> {
            if (a.getValue() == b.getValue()) {
                return a.getKey().compareTo(b.getKey());
            }
            return a.getValue() - b.getValue();
        });
        Map<String, Integer> result1 = new LinkedHashMap<>();

        for (Map.Entry<String, Integer> entry : list1) {
            result1.put(entry.getKey(), entry.getValue());
        }

        System.out.println(result1);

        // Sort by Frequency
        Integer[] nums = { 4, 5, 6, 5, 4, 3, 5, 6 };
        HashMap<Integer, Integer> map2 = new HashMap<>();
        for (int i : nums) {
            map2.put(i, map2.getOrDefault(i, 0) + 1);
        }
        Arrays.sort(nums, (a, b) -> {
            if (map2.get(a) == map2.get(b)) {
                return a - b;
            }
            return map2.get(b) - map2.get(a);
        });
        System.out.println(Arrays.toString(nums));

        // Sort char by Frequency
        String s = "treehouse";
        Character[] array = new Character[s.length()];

        for (int i = 0; i < s.length(); i++) {
            array[i] = s.charAt(i);
        }
        HashMap<Character, Integer> map3 = new HashMap<>();
        for (Character c : array) {
            map3.put(c, map3.getOrDefault(c, 0) + 1);
        }
        Arrays.sort(array, (a, b) -> map3.get(b) - map3.get(a));
        System.out.println(Arrays.toString(array));

    }
}