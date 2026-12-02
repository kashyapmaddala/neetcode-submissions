class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> numbers = new Stack<>();
        for (String token : tokens) {
            try {
                int num = Integer.parseInt(token);
                numbers.push(num);
            } catch (NumberFormatException e) {
                int b = numbers.pop();
                int a = numbers.pop();
                int result = 0;
                if (token.equals("+")) {
                    result = a + b;
                    numbers.push(result);
                } else if (token.equals("-")) {
                    result = a - b;
                    numbers.push(result);
                } else if (token.equals("*")) {
                    result = a * b;
                    numbers.push(result);
                } else if (token.equals("/")) {
                    result = a / b;
                    numbers.push(result);
                } else {
                    numbers.push(a);
                    numbers.push(b);
                }
            }
        }
        return numbers.peek();
    }
}
