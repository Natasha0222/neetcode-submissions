class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack= new ArrayDeque<>();
        int totalSum=0;

        for(int i=0; i<operations.length; i++){
            if (operations[i].equals("+")&& !stack.isEmpty()){
                int x=stack.pop();
                int sum=x+(stack.peek());
                stack.push(x);
                stack.push(sum);
                totalSum+=sum;
            }else if(operations[i].equals("D")){
                totalSum+=2*stack.peek();
                stack.push(2*stack.peek());
            }else if (operations[i].equals("C")){
                totalSum-=stack.pop();
            }else{
                stack.push(Integer.parseInt(operations[i]));
                totalSum+=Integer.parseInt(operations[i]);
            }
        }
        return totalSum;
    }
}