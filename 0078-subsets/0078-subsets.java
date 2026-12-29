class Solution {

    List<List<Integer>> find = new ArrayList<>();

    public void check(int[] nums, List<Integer> trace) {

        if (nums.length == 0) {
            find.add(new ArrayList<>(trace));
            return;
        }

       
        List<Integer> ans1 = new ArrayList<>(trace);
        ans1.add(nums[0]);

        int[] remaining = Arrays.copyOfRange(nums, 1, nums.length);

        check(remaining, ans1);

   
        List<Integer> ans2 = new ArrayList<>(trace);
        check(remaining, ans2);
    }

    public List<List<Integer>> subsets(int[] nums) {

        check(nums, new ArrayList<>());

        return find;
    }
}