class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> characterCount = new HashMap<>();

        String baloon = "balloon";
        for (int i = 0; i < baloon.length(); i++) {
            characterCount.put(baloon.charAt(i), 0);
        }

        for (int i = 0; i < text.length(); i++) {
            if (characterCount.containsKey(text.charAt(i))) {
                characterCount.merge(text.charAt(i), 1, Integer::sum);
            }
        }

        int singleCharMin = Math.min(
            characterCount.get('b'), Math.min(characterCount.get('a'), characterCount.get('n')));

        int doubleCharMin = Math.min(characterCount.get('l') / 2, characterCount.get('o') / 2);

        return Math.min(singleCharMin, doubleCharMin);
    }
}