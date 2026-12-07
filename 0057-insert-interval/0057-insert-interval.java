class Solution {
    public int[][] insert(int[][] ints, int[] newI) {
        int n = ints.length;

        
        int first = newI[0];
        int i = 0;
        while(i < n && first > ints[i][1]){
            i++;
        } 
        int second = newI[1];
        int j = i;
        while(j < n && second >= ints[j][0]){
            j++;
        }
        first = newI[0];
         second = newI[1];

         if (i < j) {
            first = Math.min(first, ints[i][0]);
            second = Math.max(second, ints[j - 1][1]);
        }
        int[][] arr = new int[n - (j - i) + 1][2];
        int p = 0;

        for(int k = 0; k < n; k++){
            if(k < i){
                arr[p][0] = ints[k][0];
                arr[p][1] = ints[k][1];
                p++;
            }
            if(k == i){
                arr[p][0] = first;
                arr[p][1] = second;
                p++;
            }
            if(k >= j){
                arr[p][0] = ints[k][0];
                arr[p][1] = ints[k][1];
                p++;
            }
        }

        if(i == n){
            arr[p][0] = first;
            arr[p][1] = second;
        }

        return arr;
    }
}