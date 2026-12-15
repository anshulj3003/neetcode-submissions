class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> freqMap = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            freqMap.put(c,freqMap.getOrDefault(c,0)+1);
        }
        for(int i = 0;i<t.length();i++){
            char c = t.charAt(i);
            freqMap.put(c,freqMap.getOrDefault(c,0)-1);
        }
        for(int val: freqMap.values()){
            if(val<0){
                return false;
            }
        }
        return true;
    }
}
