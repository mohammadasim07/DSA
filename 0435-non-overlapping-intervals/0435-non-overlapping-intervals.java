class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
       
     Arrays.sort(arr, (a,b)-> Integer.compare(a[1], b[1]));

 
    int length = arr[0][1];
    int count = 1;
     for(int i = 1;i<arr.length;i++){
        if(arr[i][0] >= length){
            count++;
            length = arr[i][1];
        }
     }

        
        return arr.length - count;
    }
}