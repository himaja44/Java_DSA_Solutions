
import java.util.*;

public class CombinationSum {

    static void findCombinations(int[] arr, int target,
                                 int index, List<Integer> current) {

        if (target == 0) {
            System.out.println(current);
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

        // Include the current element
        current.add(arr[index]);

        findCombinations(arr, target - arr[index],
                         index, current);

        // Backtrack
        current.remove(current.size() - 1);

        // Exclude the current element
        findCombinations(arr, target, index + 1, current);
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 7};
        int target = 7;

        System.out.println("Combinations:");

        findCombinations(arr, target, 0, new ArrayList<>());
    }
}
