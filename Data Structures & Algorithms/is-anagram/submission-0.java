class Solution {
    public boolean isAnagram(String s, String t) {
        return Objects.equals(mapper(s),mapper(t));
    }
    public static Map<Character,Integer> mapper(String s){
        Map<Character,Integer> map = new HashMap<>();
        for (Character c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        return map;
    }
}
