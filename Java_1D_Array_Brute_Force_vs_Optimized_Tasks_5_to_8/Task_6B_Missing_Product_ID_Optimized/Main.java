public class Main {
    public static void main(String[] args) {
        int[] ids = {1, 2, 3, 5, 6, 7};
        int n = 7;

        // Use long to avoid integer overflow in the sum
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int i = 0; i < ids.length; i++) {
            actualSum = actualSum + ids[i];
        }

        long missing = expectedSum - actualSum;

        System.out.println("Missing ID: " + missing);
    }
}
