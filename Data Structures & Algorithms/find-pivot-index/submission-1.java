class Solution {
    public int pivotIndex(int[] nums) {
        Map<Integer, Integer> indexRightSum = new HashMap<>();

        int rightSum = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            indexRightSum.put(i, rightSum);
            rightSum += nums[i];
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (indexRightSum.get(i) == leftSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }
}