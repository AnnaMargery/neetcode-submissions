class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s == null || t == null)
            return false;
        if (s.equals(t))
            return true;

        Map<Character, Character> mapST = new HashMap<>();
        Map<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char fromS = s.charAt(i);
            char fromT = t.charAt(i);

            if (mapST.containsKey(fromS) && mapST.get(fromS) != fromT
                || mapTS.containsKey(fromT) && mapTS.get(fromT) != fromS) {
                return false;
            }
            mapST.put(fromS, fromT);
            mapTS.put(fromT, fromS);
        }
        return true;
    }
}