class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new LinkedList<>();
        int n = nums.length;

        int i = 0;
        while (i < nums.length - 1) {
            int j = i + 1;
            int k = n - 1;
            int target = 0 - nums[i];
            while (j < k) {
                int sum = nums[j] + nums[k];
                if (sum == target) {
                    List<Integer> set = new LinkedList<>();
                    set.add(nums[i]);
                    set.add(nums[j]);
                    set.add(nums[k]);
                    boolean dupe = false;
                    for (List<Integer> group : list) {
                        if (group.equals(set)) {
                            dupe = true;
                            break;
                        }
                    } 
                    if (!dupe) {
                        list.add(set);
                    }
                    j++;
                }
                else if (sum < target) {
                    j++;
                }
                else {
                    k--;
                }
            }
            i++;
        }
        

    //     while (i < k - 1) {
    //         if (i > 0 && nums[i] == nums[i-1]) {
    //             i++;
    //             continue;
    //         }
    //         for (int j = i + 1; j < k; j++) {
    //             if (nums[i] + nums[j] + nums[k] == 0) {
    //                 List<Integer> set = new LinkedList<>();
    //                 set.add(nums[i]);
    //                 set.add(nums[j]);
    //                 set.add(nums[k]);
    //                 boolean dupe = false;
    //                 for (List<Integer> group : list) {
    //                     if (group.equals(set)) {
    //                         dupe = true;
    //                         break;
    //                     }
    //                 } 
    //                 if (!dupe) {
    //                     list.add(set);
    //                 }
    //             }
    //         }
    //         if (nums[i] + nums[i+1] + nums[k] < 0) {
    //             i++;
    //         } else {
    //             k--;
    //         }
    //     }

    //     return list;
    // }
        return list;
    }
}
