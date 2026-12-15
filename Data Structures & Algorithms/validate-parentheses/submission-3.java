class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> bracketMap = new HashMap<>();
        bracketMap.put('}','{');
        bracketMap.put(']','[');
        bracketMap.put(')','(');
        Deque<Character> stack = new ArrayDeque<>();
        for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            if(bracketMap.containsKey(c)){
                if(stack.isEmpty() || stack.peek()!=bracketMap.get(c)){
                                return false;
                                
                }
                stack.pop();
            }
            
            else{
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
