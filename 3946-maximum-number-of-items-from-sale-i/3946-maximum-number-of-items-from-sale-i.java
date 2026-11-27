
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] reward = new int[n];
        TreeSet<Integer> prices = new TreeSet<>();

        // Calculate purchased + free copies for each item
        for (int i = 0; i < n; i++) {
            reward[i] = 1;
            prices.add(items[i][1]);

            for (int j = 0; j < n; j++) {
                if (i != j &&
                    items[j][0] % items[i][0] == 0) {
                    reward[i]++;
                }
            }
        }

        long ans = 0;
        long NEG = Long.MIN_VALUE / 2;

        // Try every possible minimum selected price
        for (int p : prices) {

            if (p > budget) break;

            long[] dp0 = new long[budget + 1];
            long[] dp1 = new long[budget + 1];

            Arrays.fill(dp0, NEG);
            Arrays.fill(dp1, NEG);

            // dp0: No item with price p selected yet
            // dp1: At least one item with price p selected
            dp0[0] = 0;

            for (int i = 0; i < n; i++) {

                int price = items[i][1];

                if (price < p || price > budget) {
                    continue;
                }

                // 0/1 Knapsack
                for (int c = budget - price; c >= 0; c--) {

                    if (dp0[c] != NEG) {

                        if (price == p) {
                            dp1[c + price] = Math.max(
                                dp1[c + price],
                                dp0[c] + reward[i]
                            );
                        } else {
                            dp0[c + price] = Math.max(
                                dp0[c + price],
                                dp0[c] + reward[i]
                            );
                        }
                    }

                    if (dp1[c] != NEG) {
                        dp1[c + price] = Math.max(
                            dp1[c + price],
                            dp1[c] + reward[i]
                        );
                    }
                }
            }

            // Calculate maximum answer
            for (int c = 0; c <= budget; c++) {

                if (dp1[c] != NEG) {
                    long total = dp1[c] + (budget - c) / p;
                    ans = Math.max(ans, total);
                }
            }
        }

        return (int) ans;
    }
}
