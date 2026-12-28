class Solution {
        int count = 0;

    public int check(int n, int i, int [] dp){
        if(n == i){
           // count++;
            return 1;
        }
        if(i > n){
            return 0;
        }

        if(dp[i] != -1){
            return dp[i];
        }
      
        int one = check(n, i + 1 ,dp);
        
       
       int two = check(n, i+ 2, dp );
       

         
        dp[i] = one + two;

        return dp[i];
    }
    public int climbStairs(int n) {

        int [] dp = new int[n+1];

        Arrays.fill(dp,-1);
        int x = check(n, 0, dp);
        return x;
    }
}