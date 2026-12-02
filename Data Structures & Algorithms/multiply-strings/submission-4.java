class Solution {
    public String multiply(String num1, String num2) {
        int m = num1.length();
        int n = num2.length();
        int[] arr = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            int a = num1.charAt(i) - '0';
            for (int j = n - 1; j >= 0; j--) {
                int b = num2.charAt(j) - '0';
                int idx = i + j + 1;
                int prod = a * b;
                arr[idx] += prod;
                arr[idx - 1] += (arr[idx] / 10);
                arr[idx] %= 10;
            }
        }
        boolean zeroes = true;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m + n; i++) {
            if (arr[i] != 0) {
                zeroes = false;
            }
            if (!zeroes) {
                sb.append(arr[i]);
            }
        }
        if (zeroes) {
            return "0";
        }
        return sb.toString();
    }
}