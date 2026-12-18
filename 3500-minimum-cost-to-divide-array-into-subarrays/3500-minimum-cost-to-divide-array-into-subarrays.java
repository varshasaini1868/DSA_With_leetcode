
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

       
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

      
        for (int i = 0; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
        }

        dp[0] = 0;

        
        for (int j = 1; j <= n; j++) {

            for (int p = 0; p < j; p++) {

                long current = dp[p];

                current += prefixNums[j] *
                           (prefixCost[j] - prefixCost[p]);

                
                if (p > 0) {
                    current += (long) k *
                               (prefixCost[n] - prefixCost[p]);
                }

                dp[j] = Math.min(dp[j], current);
            }
        }

        return dp[n] + (long) k * prefixCost[n];
    }
}
