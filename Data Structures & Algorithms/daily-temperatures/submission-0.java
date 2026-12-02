class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ret = new int[temperatures.length];
        // {index, temperature}
        Stack<Integer[]> pairs = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            int t = temperatures[i];
            while (!pairs.isEmpty() && (t > pairs.peek()[1])) {
                Integer[] c = pairs.pop();
                ret[c[0]] = i - c[0];
            }
            pairs.push(new Integer[]{i, t});
        } 
        return ret;

    }
}
