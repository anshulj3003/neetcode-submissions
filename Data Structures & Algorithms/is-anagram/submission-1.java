
class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> freqmap = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            freqmap.put(s.charAt(i),freqmap.getOrDefault(s.charAt(i),0)+1);
        }
        for(int j =0;j<t.length();j++){
            if(!freqmap.containsKey(t.charAt(j)) || freqmap.get(t.charAt(j))==0){
                return false;
            }
            else{
                freqmap.put(t.charAt(j),freqmap.get(t.charAt(j))-1);
            }
        }
        return true;
    }
}
