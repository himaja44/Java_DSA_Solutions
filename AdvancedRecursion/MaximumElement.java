
public class MaximumElement {

    static int findMax(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }

        int max = findMax(arr, index + 1);

        return Math.max(arr[index], max);
    }

    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 80, 30};

        System.out.println("Maximum: " + findMax(arr, 0));
    }
}
