class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zero = 0;

        int x = 1;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0){
                zero++;
                continue;
            }

                x*=nums[i];
        }

       for(int i = 0;i<nums.length;i++){
            if(zero > 1){
                nums[i] = 0;
            } else if(zero == 1 && nums[i] == 0){
                nums[i] = x;
            }else if(zero == 1 && nums[i] != 0){
                nums[i] = 0;
            }else{
                nums[i] = x/nums[i];
            }
       }
        return nums;
    }
}