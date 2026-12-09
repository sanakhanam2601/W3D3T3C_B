public class Main {
    public static void main(String[] args) {
        int[] votes = {2, 2, 1, 2, 3, 2, 2};
        int majority = -1;

        // Count each candidate's votes
        for (int i = 0; i < votes.length; i++) {
            int count = 0;

            for (int j = 0; j < votes.length; j++) {
                if (votes[i] == votes[j]) {
                    count++;
                }
            }

            if (count > votes.length / 2) {
                majority = votes[i];
                break;
            }
        }

        if (majority != -1) {
            System.out.println("Majority Candidate: " + majority);
        } else {
            System.out.println("No majority candidate.");
        }
    }
}
