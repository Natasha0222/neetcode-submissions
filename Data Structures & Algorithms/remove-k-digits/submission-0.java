
class Solution {
    public String removeKdigits(String num, int k) {

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < num.length(); i++) {

            int y = num.charAt(i) - '0';

            while (!stack.isEmpty() && stack.peek() > y && k > 0) {
                stack.pop();
                k--;
            }

            stack.push(y);
        }

        // Remove remaining digits if k is still greater than 0
        while (k > 0) {
            stack.pop();
            k--;
        }

        // Build the resulting number
        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.removeLast());
        }

        // Remove leading zeros
        while (result.length() > 0 && result.charAt(0) == '0') {
            result.deleteCharAt(0);
        }

        // Handle empty result
        return result.length() == 0 ? "0" : result.toString();
    }
}
