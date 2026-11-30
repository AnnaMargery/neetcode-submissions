class Solution {
    public int maxDifference(String s) {

        Map<Character, Integer> charCountsMap = new HashMap<>();

        for (Character c : s.toCharArray()) {
            charCountsMap.merge(c, 1, Integer::sum);
        }

        int maxOdd = 0;
        int minEven = Integer.MAX_VALUE;

        for (int freq : charCountsMap.values()) {
            if (freq % 2 == 0) {
                minEven = Math.min(minEven, freq);
            } else {
                maxOdd = Math.max(maxOdd, freq);
            }
        }
        return maxOdd - minEven;
    }
}