class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int longest = 0;
        Set<Character> charSet = new HashSet<>();
        for(int right = 0;right<s.length();right++){
            
            while(charSet.contains(s.charAt(right))){
                charSet.remove(s.charAt(left));
                left++;
            }
            charSet.add(s.charAt(right));
            int length = right - left + 1;
            longest = Math.max(length,longest);
        }   
        return longest;
    }
}
