class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] splitted = s.split(" ");
        if (splitted.length != pattern.length()) {
            return false;
        }
        int n = splitted.length;

        Map<Character, String> letterToWord = new HashMap<>();
        Map<String, Character> wordToLetter = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char letter = pattern.charAt(i);
            String word = splitted[i];

            // Input: pattern = "aaaa", s = "dog cat cat dog"
            // dog-a, car-a, cat-a, dog-a
            if (letterToWord.containsKey(letter)) {
                if (!letterToWord.get(letter).equals(word)) {
                    return false;
                }
            } else {
                letterToWord.put(letter, word);
            }

            if (wordToLetter.containsKey(word)) {
                if (wordToLetter.get(word) != letter) {
                    return false;
                }
            } else {
                wordToLetter.put(word, letter);
            }
        }

        return true;
    }
}