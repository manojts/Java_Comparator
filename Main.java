import java.util.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] nums = {5, 2, 8, 1, 9, 3};

        Arrays.sort(nums, (a, b) -> a - b);
        System.out.println(Arrays.toString(nums));

        Arrays.sort(nums, (a, b) -> b - a);
        System.out.println(Arrays.toString(nums));

        List<String> words = new ArrayList<>(List.of("banana", "apple", "mango", "grape"));
        Collections.sort(words, (a, b) -> a.compareTo(b));
        System.out.println(words);

        String[] words1 = {"apple", "kiwi", "banana", "fig"};
        Arrays.sort(words1, (a, b) -> a.length() - b.length());
        System.out.println(Arrays.toString(words1));

        String[] words2 = {"banana", "dog", "cat", "apple", "ant", "bat"};
        Arrays.sort(words2, (a, b) -> {
            if(a.length() == b.length()) return a.compareTo(b);
            else return a.length() - b.length();
    });
        System.out.println(Arrays.toString(words2));

        List<Integer> nums1 = new LinkedList<>(List.of(7, 2, 9, 4, 1, 6, 3, 8));
                Collections.sort(nums1, (a, b) -> {
            if (a % 2 == b % 2) {
                return Integer.compare(a, b);
            }

            return Integer.compare(a % 2, b % 2);
        });

        System.out.println(nums1);

        Integer[] nums2 = {-10, 3, -2, 5, -3, 1};
        Arrays.sort(nums2, (a, b) -> Math.abs(a) - Math.abs(b));
        System.out.println(Arrays.toString(nums2));

        String[] words3 = { "banana", "Apple", "apple", "Cherry", "Banana"};
        Arrays.sort(words3, (a, b) -> a.compareToIgnoreCase(b));
        System.out.println(Arrays.toString(words3));

        Integer[] nums3 = {23, 41, 12, 35, 22, 11};
        Arrays.sort(nums3, (a, b) -> a%10 - b%10);
        System.out.println(Arrays.toString(nums3));     
    }
}