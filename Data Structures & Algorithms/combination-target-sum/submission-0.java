class Solution {
    List<List<Integer>> answer = new LinkedList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        LinkedList<Integer> currSet = new LinkedList<>();
        makeComboSet(0,nums,currSet,target);
        return answer;
    }

    public void makeComboSet(int i, int[] nums, List<Integer> set, int target) {
        if (target == 0) {
            answer.add(new LinkedList<>(set));
            return;
        }
        if (target < 0 || i >= nums.length) {
            return;
        }
        int new_target = target - nums[i];
        set.add(nums[i]);
        makeComboSet(i, nums, set, new_target);
        set.remove(set.size() - 1);
        makeComboSet(i+1, nums, set, target);
    }
}
