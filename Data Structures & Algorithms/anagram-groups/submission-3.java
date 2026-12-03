class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> sortedAnagrams = new HashMap<>();

        for (String str : strs) {
            String sorted = createSortedString(str);
            sortedAnagrams.computeIfAbsent(sorted, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(sortedAnagrams.values());
    }

    private String createSortedString(String word) {
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
