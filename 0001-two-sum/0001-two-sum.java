class Solution {
    public int[] twoSum(int[] nums, int target) {
        int [] arr = nums.clone();
        Arrays.sort(arr);

        int i = 0;
        int j = arr.length - 1;
       
        int a = 0;
        int b = 0;

        while(i < j){
            if(arr[i] + arr[j] > target){
                j--;
            }
            else if(arr[i] + arr[j] < target){
                i++;
            }
            else{
               a =  arr[i];
               b  = arr[j];
                break;
            }
        }
     
        int k = 0;
        while(k<arr.length && (nums[k] != a) && (nums[k] != b)){
            k++;
        }
        int l = k;
        
        k++;
        while(k<arr.length && (nums[k] != a) && (nums[k] != b)){
            k++;
        }
      System.out.println(a + " " + k);
        return new int[]{l,k};
    }
}