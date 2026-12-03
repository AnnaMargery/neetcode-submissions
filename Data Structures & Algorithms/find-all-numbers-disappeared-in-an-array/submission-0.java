class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        // Input: nums = [4,3,2,7,8,2,3,1]
        // Output: [5,6]

        List<Integer> result = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();

        for(int num : nums){
            seen.add(num);
        }

        for (int i = 0; i < nums.length; i++) {
            if (!seen.contains(i+1)) {
                result.add(i + 1);
            }
        }
        return result;
    }
}