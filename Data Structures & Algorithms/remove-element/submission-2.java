class Solution {
    public int removeElement(int[] nums, int val) {
        // remove in place elements equal to val
        //  i can change order of nums
        //  i need to return length of nums after removal -> k

        int k = 0;

        for (int i = 0; i < nums.length; i++) { 
            if (nums[i] != val) { 
                nums[k] = nums[i]; 
                k++; 
            }
        }

        return k;
    }
}