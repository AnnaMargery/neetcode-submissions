class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        // a appears twice, b is missing
        // ans[0] = a , ans[1] = b
        int[] ans = new int[2];
        Set<Integer> seen = new TreeSet<>();

        for (int[] gr : grid) {
            for (int val : gr) {
                if (seen.contains(val)) {
                    ans[0] = val;
                }
                seen.add(val);
            }
        }

        Integer prev = null;
        for (int value : seen) {
            if (prev == null && value > 1) {
                ans[1] = 1;
                break;
            }
            if (prev != null && value - prev > 1) {
                ans[1] = prev + 1;
                break;
            }
            prev = value;
        }

        if (ans[1] == 0) {
            ans[1] = grid.length * grid.length;
        }
        return ans;
    }
}