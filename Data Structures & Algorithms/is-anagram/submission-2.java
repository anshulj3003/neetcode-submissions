class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> charmap = new HashMap<>();
        for(int i =0; i<s.length();i++){
            char c = s.charAt(i);
            charmap.put(c,charmap.getOrDefault(c,0)+1);
        }
        for(int i =0;i<t.length();i++){
            char c2 = t.charAt(i);
            charmap.put(c2,charmap.getOrDefault(c2,0)-1);

        }
        for(int val: charmap.values()){
            if(val!=0){
                return false;
            }
        }
        return true;


    }
}
