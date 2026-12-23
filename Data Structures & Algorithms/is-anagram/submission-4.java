class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> setS = new HashMap<>();
        HashMap<Character, Integer> setT = new HashMap<>();

        for(char c: s.toCharArray()){
            setS.put(c, setS.getOrDefault(c, 0)+1);
        }
        for(char c: t.toCharArray()){
            setT.put(c, setT.getOrDefault(c, 0)+1);
        }

        return setS.equals(setT);
    }
}
