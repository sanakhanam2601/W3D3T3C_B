JAVA – 1D ARRAY: BRUTE FORCE VS OPTIMIZED
Tasks 5 to 8 | 8 separate Java programs

HOW TO RUN
1. Extract this ZIP file.
2. Open the extracted folder in VS Code.
3. Open the folder for the task and approach you want.
4. Open Main.java.
5. Open the terminal in that folder and run:

   javac Main.java
   java Main

Each approach is a separate program. Run one folder at a time.
Java JDK must be installed.

PROGRAMS
Task 5A – Maximum Subarray (Brute Force)
Task 5B – Maximum Subarray (Kadane's Algorithm)
Task 6A – Missing Product ID (Brute Force)
Task 6B – Missing Product ID (Sum Formula)
Task 7A – Majority Candidate (Brute Force)
Task 7B – Majority Candidate (Moore's Voting Algorithm)
Task 8A – Maximum Stock Profit (Brute Force)
Task 8B – Maximum Stock Profit (One Traversal)

EXPECTED OUTPUTS
Task 5:
Maximum Profit: 8
Subarray: [2, 3, -1, 4]

Task 6:
Missing ID: 4

Task 7:
Majority Candidate: 2

Task 8:
Maximum Profit: 8
Buy Price: 1
Sell Price: 9

COMPLEXITY SUMMARY
Task 5:
- Brute force with running sums: O(N^2) time, O(1) auxiliary space.
- Kadane's algorithm: O(N) time, O(1) auxiliary space.

Task 6:
- Brute force: O(N^2) time, O(1) auxiliary space.
- Sum formula: O(N) time, O(1) auxiliary space.
- The formula method uses long for the expected and actual sums.

Task 7:
- Brute force: O(N^2) time, O(1) auxiliary space.
- Moore's Voting Algorithm plus verification: O(N) time, O(1) auxiliary space.
- Verification is required because the first pass only finds a possible candidate;
  it does not prove that the candidate has more than half of all votes.

Task 8:
- Brute force: O(N^2) time, O(1) auxiliary space.
- One traversal: O(N) time, O(1) auxiliary space.

MEMORY CALCULATIONS
Assume an int array element uses 4 bytes. These calculations describe the
array payload only and exclude JVM array headers and other runtime overhead.

- For an int array of N elements: 4N bytes.
- Task 5: current sum, maximum sum, and index variables use constant extra
  storage. No subarrays are stored.
- Task 6: input array has N-1 elements, so its payload is 4(N-1) bytes.
  The optimized program uses long variables for sums. A Java long is 8 bytes.
  Using int for n*(n+1) can overflow because the multiplication may exceed
  the maximum int value (2,147,483,647), even before division by 2.
- Task 7: candidate and count variables use constant extra storage.
- Task 8: minimum price, maximum profit, buy price, and sell price use
  constant extra storage.

NOTES
- Task 5 programs also work when all array values are negative, because the
  maximum sum starts from the first element.
- Task 6 assumes exactly one missing number from 1 to N, with no duplicates.
- Task 7 verifies the candidate in a second traversal.
- Task 8 assumes at least two daily prices and requires buying before selling.
  If every later price is lower, the program reports the best (least negative)
  difference among valid buy-before-sell pairs.
