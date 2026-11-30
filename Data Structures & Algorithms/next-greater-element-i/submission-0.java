class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // for the last element - we will alsway have -1 - element on the right does not exists

        Map<Integer, Integer> valueInxMap = new HashMap<>();
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums2.length; i++) {
            valueInxMap.put(nums2[i], i);
        }

        for (int i = 0; i < nums1.length; i++) {
            int indx = valueInxMap.get(nums1[i]);
            int nextGreater = -1;

            for (int j = indx + 1; j < nums2.length; j++) {
                if (nums2[j] > nums1[i]) {
                    nextGreater = nums2[j];
                    break;
                }
            }

            result[i] = nextGreater;
        }
        return result;
    }
}