public class Main {
    public static void main(String[] args) {
        int[] votes = {2, 2, 1, 2, 3, 2, 2};

        int candidate = 0;
        int count = 0;

        // First traversal: find a possible majority candidate
        for (int vote : votes) {
            if (count == 0) {
                candidate = vote;
                count = 1;
            } else if (vote == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Second traversal: verify the candidate
        count = 0;
        for (int vote : votes) {
            if (vote == candidate) {
                count++;
            }
        }

        if (count > votes.length / 2) {
            System.out.println("Majority Candidate: " + candidate);
        } else {
            System.out.println("No majority candidate.");
        }
    }
}
