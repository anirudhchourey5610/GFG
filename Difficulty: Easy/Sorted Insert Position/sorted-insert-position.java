class Solution {
    public int searchInsertK(int arr[], int k) {
        // code here
        int l=0;
        int h=arr.length-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(arr[m]==k){
                return m;
            }
            else if(arr[m]>k){
                h=m-1;
            }
            else{
                l=m+1;
            }
            m=l+(h-l)/2;
        }
        return l;
    }
};