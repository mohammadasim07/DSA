class Solution {
    public int maxArea(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int max = Integer.MIN_VALUE;

        while(i < j){
            int k = (nums[i] < nums[j]) ? nums[i] : nums[j];
            int l = j-i;
            max = Math.max(k*l , max);
            
            if(nums[i] < nums[j]){
                i++;
            }else{
                j--;
            }
        }

        return max;
    }
}