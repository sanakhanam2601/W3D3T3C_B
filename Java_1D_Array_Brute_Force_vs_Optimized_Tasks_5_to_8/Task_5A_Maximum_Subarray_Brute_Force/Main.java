public class Main {
    public static void main(String[] args) {
        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;
        int bestStart = 0;
        int bestEnd = 0;

        // Generate every subarray and calculate its sum
        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;

            for (int j = i; j < arr.length; j++) {
                currentSum = currentSum + arr[j];

                if (currentSum > maxSum) {
                    maxSum = currentSum;
                    bestStart = i;
                    bestEnd = j;
                }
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
