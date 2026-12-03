class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> sortedAnagrams = new HashMap<>();

        for (String str : strs) {
            String sorted = createSortedString(str);
            sortedAnagrams.computeIfAbsent(sorted, k -> new ArrayList<>());
        }

        for (int i = 0; i < strs.length; i++) {
            String sorted = createSortedString(strs[i]);
            if (sortedAnagrams.containsKey(sorted)) {
                sortedAnagrams.get(sorted).add(strs[i]);
            }
        }
        return sortedAnagrams.values().stream().toList();
    }

    private String createSortedString(String word) {
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
