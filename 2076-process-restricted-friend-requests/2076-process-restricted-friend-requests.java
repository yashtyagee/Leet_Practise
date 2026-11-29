class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int a = requests[i][0];
            int b = requests[i][1];

            // pehle se same group me hai to accept
            if (find(a) == find(b)) {
                ans[i] = true;
                continue;
            }

            // check karo koi restriction toot to nahi rahi
            boolean can = true;
            for (int[] r : restrictions) {
                int x = r[0], y = r[1];
                // a ka group x ke group se aur b ka group y ke group se milega
                // ya ulta, to restricted pair ek ho jayega
                if ((find(a) == find(x) && find(b) == find(y)) ||
                    (find(a) == find(y) && find(b) == find(x))) {
                    can = false;
                    break;
                }
            }

            if (can) {
                union(a, b);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
}