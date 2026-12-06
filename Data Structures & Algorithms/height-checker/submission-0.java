class Solution {
    public int heightChecker(int[] heights) {
        // heights[i] ->
        int[] copy = heights.clone();

        Arrays.sort(copy);

        int result = 0;

        for (int i = 0; i < heights.length; i++) {
            if (copy[i] != heights[i]) {
                result++;
            }
        }
        return result;
    }
}