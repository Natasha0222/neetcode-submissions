class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> operands= new HashSet<>(Set.of("+","-","*","/"));
        Deque<Integer> stack= new ArrayDeque<>();
        int result=0;
        for(String a: tokens){
            if (!operands.contains(a)){
                stack.push(Integer.parseInt(a));
            }else{
                int x=stack.pop();
                int y=stack.pop();
                if (a.equals("+")){
                    result=y+x;
                }else if (a.equals("-")){
                    result=y-x;
                }else if (a.equals("*")){
                    result=x*y;
                }else{
                    result=y/x;
                }
                stack.push(result);
            }
        }
        return stack.pop();
          
    }
}
