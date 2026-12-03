class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> stringCounts = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            stringCounts.merge(arr[i], 1, Integer::sum);
        }

        for (int i = 0; i < arr.length; i++) {
            if (stringCounts.get(arr[i]) == 1) {
                k--;
                if (k == 0) {
                    return arr[i];
                }
            }
        }
        return "";
    }
}