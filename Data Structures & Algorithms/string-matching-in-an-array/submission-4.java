class Solution {
    public List<String> stringMatching(String[] words) {
        if (words == null || words.length == 0) {
            return List.of();
        }

        List<String> result = new ArrayList<>();

        Arrays.sort(words, Comparator.comparingInt(String::length));
        // longest word cant be any substring
        // element before can be susbstring just the last one or elements containing the same length

        for(int i=0; i< words.length; i++){
            for(int j= i+1; j< words.length; j++){
                if(i==j) continue;
                if(words[j].contains(words[i]) && !result.contains(words[i])){
                    result.add(words[i]);
                }
            }
        }
        return result;
    }
}