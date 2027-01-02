class Solution {
    public boolean isAnagram(String s, String t) {
       HashMap<Character, Integer> fr = new HashMap<>();
       for(char ch : s.toCharArray()){
        fr.merge(ch, 1, Integer::sum);
       }
       for(char ch : t.toCharArray()){
        fr.merge(ch, -1, Integer::sum);
       }
       for(int x: fr.values()){
        if(x!=0){
            return false;
        }
       }
       return true;
    }
}