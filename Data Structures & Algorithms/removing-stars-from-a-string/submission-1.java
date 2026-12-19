class Solution {
    public String removeStars(String s) {
        Deque<Character> stack=new ArrayDeque<>();
        int stars=0;

        for (int i=s.length()-1; i>=0; i--){
            if (s.charAt(i)=='*'){
                stars++;
                continue;
            }
            stack.push(s.charAt(i));
            if(stars>0){
                stack.pop();
                stars--;
            }
        }

        if (stack.isEmpty()){
            return "";
        }
        StringBuilder sb=new StringBuilder("");
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }
}
