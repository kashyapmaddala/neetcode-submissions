class Solution {
    public int singleNumber(int[] nums) {
        ArrayList<Integer> appears = new ArrayList<>();
        for (int num: nums) {
            if (!appears.contains(num)) {
                appears.add(Integer.valueOf(num));
            }
            else {
                appears.remove(Integer.valueOf(num));
            }
        }
        return appears.get(0);
    }
}
