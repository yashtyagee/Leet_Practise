class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        return (int) solve(items, budget);
    }
    public int maximumSaleItems(int budget, int[][] items) {
        return (int) solve(items, budget);
    }

    private long solve(int[][] items, long budget) {
        int n = items.length;
        int maxF = 0;
        long minPrice = Long.MAX_VALUE;
        for (int[] it : items) {
            maxF = Math.max(maxF, it[0]);
            minPrice = Math.min(minPrice, it[1]);
        }

        // freq of each factor
        long[] freq = new long[maxF + 1];
        for (int[] it : items) freq[it[0]]++;

        // multCount[f] = items with factor multiple of f
        long[] mult = new long[maxF + 1];
        for (int f = 1; f <= maxF; f++) {
            for (int m = f; m <= maxF; m += f) mult[f] += freq[m];
        }

        // price -> total double slots (sum of deg)
        java.util.Map<Long, Long> byPrice = new java.util.HashMap<>();
        for (int[] it : items) {
            long deg = mult[it[0]] - 1; // j != i
            if (deg > 0) {
                byPrice.merge((long) it[1], deg, Long::sum);
            }
        }

        java.util.List<Long> prices = new java.util.ArrayList<>(byPrice.keySet());
        java.util.Collections.sort(prices);

        long doubleTaken = 0; // kitni double copies li
        long cost = 0;

        for (long p : prices) {
            if (p >= 2 * minPrice) break; // isse mehenga double lena bekaar hai
            long slots = byPrice.get(p);
            long canTake = Math.min(slots, (budget - cost) / p);
            doubleTaken += canTake;
            cost += canTake * p;
            if (canTake < slots) break; // budget khatam
        }

        // bacha budget -> sabse saste se single copies
        long total = 2 * doubleTaken + (budget - cost) / minPrice;
        return total;
    }
}