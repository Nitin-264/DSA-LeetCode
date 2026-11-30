class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Calculate contribution of each item
        int[][] arr = new int[n][3];

        for (int i = 0; i < n; i++) {

            int factor = items[i][0];
            int price = items[i][1];

            int value = 1;

            for (int j = 0; j < n; j++) {

                if (i != j && items[j][0] % factor == 0) {
                    value++;
                }
            }

            arr[i] = new int[]{price, value, factor};
        }

        // Step 2: Sort by price in descending order
        Arrays.sort(arr, (a, b) -> b[0] - a[0]);

        // dp[c] = maximum value using items with
        // strictly greater prices, with cost c
        int[] dp = new int[budget + 1];

        int ans = 0;
        int i = 0;

        // Step 3: Process equal-price groups
        while (i < n) {

            int price = arr[i][0];

            // At least one item of current price
            int[] curr = new int[budget + 1];

            Arrays.fill(curr, -1000000000);

            int j = i;

            while (j < n && arr[j][0] == price) {

                int value = arr[j][1];

                // Select current item exactly once
                for (int c = budget; c >= price; c--) {

                    curr[c] = Math.max(
                        curr[c],
                        Math.max(
                            curr[c - price] + value,
                            dp[c - price] + value
                        )
                    );
                }

                j++;
            }

            // Step 4: Calculate answer
            for (int c = 0; c <= budget; c++) {

                if (curr[c] >= 0) {

                    int total = curr[c] +
                                (budget - c) / price;

                    ans = Math.max(ans, total);
                }
            }

            // Step 5: Add this price group to normal DP
            for (int k = i; k < j; k++) {

                int p = arr[k][0];
                int v = arr[k][1];

                for (int c = budget; c >= p; c--) {

                    dp[c] = Math.max(
                        dp[c],
                        dp[c - p] + v
                    );
                }
            }

            i = j;
        }

        return ans;
    }
}
