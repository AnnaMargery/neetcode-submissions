class Solution {
    public List<String> stringMatching(String[] words) {
        if (words == null || words.length ==0) {
            return List.of();
        }

        List<String> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String testedWord = words[i]; // as
            for (int j = 0; j < words.length; j++) {
                if (words[j].equals(testedWord)) { 
                    continue; 
                }
                if (words[j].contains(testedWord) && !result.contains(testedWord)) { 
                    result.add(testedWord);
                }
            }
        }
        return result;
    }
}