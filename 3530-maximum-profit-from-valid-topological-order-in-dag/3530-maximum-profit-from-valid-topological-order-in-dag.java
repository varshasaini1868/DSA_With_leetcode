
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;
        int[] dp = new int[total];

        int[] pre = new int[n];

        
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        
        for (int i = 1; i < total; i++) {
            dp[i] = Integer.MIN_VALUE;
        }

        dp[0] = 0;

        
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                
                if ((mask & bit) != 0) {
                    continue;
                }

               
                if ((pre[i] & mask) == pre[i]) {

                    int newMask = mask | bit;

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}
