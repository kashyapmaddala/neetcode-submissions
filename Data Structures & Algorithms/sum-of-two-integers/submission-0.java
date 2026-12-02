class Solution {
    public int getSum(int a, int b) {
        System.out.println(a | b);
        System.out.println(a ^ b);
        System.out.println(a & b);
        return (a | b) + (a & b);
    }
}
