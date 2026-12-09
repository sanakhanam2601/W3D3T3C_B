public class Main {
    public static void main(String[] args) {
        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int currentSum = arr[0];
        int maxSum = arr[0];

        int start = 0;
        int bestStart = 0;
        int bestEnd = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                start = i;
            } else {
                currentSum = currentSum + arr[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = start;
                bestEnd = i;
            }
        }

        System.out.println("Maximum Profit: " + maxSum);
        System.out.print("Subarray: [");

        for (int i = bestStart; i <= bestEnd; i++) {
            System.out.print(arr[i]);
            if (i < bestEnd) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
