class Solution {
    List<List<Integer>> answer = new LinkedList<>();

    public List<List<Integer>> subsets(int[] nums) {
        LinkedList<Integer> currSet = new LinkedList<>();
        makePowerSet(0,nums,currSet);
        return answer;
    }

    public void makePowerSet(int i, int[] nums, List<Integer> set) {
        if (i == nums.length) {
            answer.add(new LinkedList<>(set));
            return;
        }
        makePowerSet(i+1,nums,set);
        set.add(nums[i]);
        makePowerSet(i+1,nums,set);
        set.remove(set.size() - 1);
    }


}
