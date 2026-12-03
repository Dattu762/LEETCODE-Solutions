class Solution {
    public int climbStairs(int n) {
       // One table entry stores each step count.
        int[] dp = new int[n + 1];
 
        // Ground level represents one empty sequence.
        dp[0] = 1;
 
        // A positive staircase needs the first base count.
        if (n >= 1) {
            dp[1] = 1;
        }
 
        // Increasing order keeps both earlier counts ready.
        for (int step = 2; step <= n; step++) {
            // Both final-jump groups form the current count.
            dp[step] = dp[step - 1] + dp[step - 2];
        }
 
        // Target entry stores the complete answer.
        return dp[n];
    }

   
}