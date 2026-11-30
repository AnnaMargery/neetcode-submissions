class Solution {
    public int majorityElement(int[] nums) {
        if(nums.length ==1) return nums[0];

        int n = nums.length;
        int majorityLvl = n/2 +1;

        Map<Integer, Integer> valueCountsMap = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            valueCountsMap.merge(nums[i],1,Integer::sum);

            if(valueCountsMap.get(nums[i]) >= majorityLvl){
                return nums[i];
            }
        }
        return -1;
    }
}