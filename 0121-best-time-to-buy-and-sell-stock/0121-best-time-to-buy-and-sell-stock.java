class Solution {
    public int maxProfit(int[] arr) {
        int i = 0;
        int j = 1;

        int maxn = 0;
        while(j < arr.length && i < arr.length && i <= j ){

            if(arr[j] - arr[i] < 0) i++;
            if(arr[j] - arr[i] >= 0){
                 maxn = Math.max(arr[j] - arr[i] , maxn);

                 j++;
                 if(j < arr.length &&i < arr.length&& arr[i] > arr[j]){
                    i = j-1;
                 }
                
            }

        }

        return maxn;
    }
}