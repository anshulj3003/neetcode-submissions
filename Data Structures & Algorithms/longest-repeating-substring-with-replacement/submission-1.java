class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> charmap = new HashMap<>();
        int left = 0;
        int longest = 0;
        int maxVal = 0;

        for(int right = 0;right<s.length();right++){
            char c = s.charAt(right);
            charmap.put(c,charmap.getOrDefault(c,0)+1);

            maxVal = Math.max(maxVal, charmap.get(c));

            while((right-left+1)-maxVal>k){
                charmap.put(s.charAt(left),charmap.get(s.charAt(left))-1);
                left++;
            }
            longest = Math.max(longest, right-left+1);


        }
        return longest;

    }
}
