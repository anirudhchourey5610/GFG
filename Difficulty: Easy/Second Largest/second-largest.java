class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        int max1=-1;
        for(int i=0;i<arr.length;i++){
            if(max1<arr[i] && max1!=max && max>arr[i]){
                max1=arr[i];
            }
        }
        return max1;
    }
}