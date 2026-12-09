public class Main {
    public static void main(String[] args) {
        int[] ids = {1, 2, 3, 5, 6, 7};
        int n = 7;
        int missing = -1;

        // Check every number from 1 to N
        for (int number = 1; number <= n; number++) {
            boolean found = false;

            for (int i = 0; i < ids.length; i++) {
                if (ids[i] == number) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                missing = number;
                break;
            }
        }

        System.out.println("Missing ID: " + missing);
    }
}
