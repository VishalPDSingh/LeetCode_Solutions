import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        long[] dp = new long[totalMasks];
        long NEG_INF = Long.MIN_VALUE / 4;
        Arrays.fill(dp, NEG_INF);
        dp[0] = 0L;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == NEG_INF) {
                continue;
            }
            long pos = Integer.bitCount(mask) + 1L;

            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) != 0) {
                    continue;
                }
                if ((mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = dp[mask] + (long) score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[totalMasks - 1];
    }
}