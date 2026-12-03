class Solution {
    public int climbStairs(int n) {
        // Minus one marks every uncalculated state.
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
 
        // Target state n represents the full staircase.
        return solve(n, dp);
    }

    // Counts paths and stores calculated results.
    private int solve(int step, int[] dp) {
        // Ground level completes one valid sequence.
        if (step == 0) {
            return 1;
        }
 
        // A negative step cannot complete a valid sequence.
        if (step < 0) {
            return 0;
        }
 
        // A saved count avoids repeated recursive work.
        if (dp[step] != -1) {
            return dp[step];
        }
 
        // A 1-step final jump starts one step below.
        int oneStepJump = solve(step - 1, dp);
 
        // A 2-step final jump starts two steps below.
        int twoStepJump = solve(step - 2, dp);
 
        // The full count joins both final-jump groups.
        dp[step] = oneStepJump + twoStepJump;
 
        // The saved count finishes the current state.
        return dp[step];
    }
}