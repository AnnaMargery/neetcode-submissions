class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s == null || t == null)
            return false;
        if (s.equals(t))
            return true;

         return doesCharsMaps(s,t) && doesCharsMaps(t,s);   
    }
    private boolean doesCharsMaps(String s, String t) {
        Map<Character, Character> map = new HashMap<>();

        // s and t have the same length
        for (int i = 0; i < s.length(); i++) {
            char fromS = s.charAt(i); 
            char fromT = t.charAt(i);  

            if (map.containsKey(fromS) && map.get(fromS) != fromT) { 
                return false;
            }
            map.put(fromS, fromT); 
        }
        return true;
    }
}