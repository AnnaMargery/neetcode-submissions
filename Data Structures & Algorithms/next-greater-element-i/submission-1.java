class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> valueInxMap = new HashMap<>();
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums2.length; i++) {
            valueInxMap.put(nums2[i], i);
        }
        // value to index from nums2

        for (int i = 0; i < nums1.length; i++) {
            int indx = valueInxMap.get(nums1[i]);
            int next = -1;

            for (int j = indx + 1; j < nums2.length; j++) {
                if (nums2[j] > nums1[i]) {
                    next = nums2[j];
                    break;
                }
            }
            result[i] = next;
        }
        return result;
    }
}