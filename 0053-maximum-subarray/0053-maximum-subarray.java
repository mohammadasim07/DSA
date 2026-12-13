class Solution {
    public int maxSubArray(int[] nums) {
        int sum = nums[0];
        int max = sum;


        for(int i = 1;i<nums.length;i++){
            if(sum < 0){
                sum = 0;
            }
                sum = nums[i] + sum;
                max = Math.max(sum,max);
        }

        return max;
    }
}