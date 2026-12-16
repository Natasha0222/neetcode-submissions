class Solution {
    public boolean isValid(String s) {
        Map<Character,Character>p=new HashMap<>();
        p.put(')','(');
        p.put('}','{');
        p.put(']','[');

        Deque<Character> stack=new ArrayDeque<>();

        for (char c:s.toCharArray()){
            if (p.containsValue(c)){
                stack.push(c);
            }else if (p.containsKey(c)){
                if(!stack.isEmpty() && stack.peek()==(p.get(c))){
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        return stack.isEmpty();

        
    }
}
