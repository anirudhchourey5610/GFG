class Solution {
    int majorityElement(int arr[]) {
        // code here
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int x:arr){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }
        for(Map.Entry<Integer,Integer> e : mp.entrySet()) {
        int key = e.getKey();
        int value = e.getValue();
        if(value>arr.length/2){
            return key;
        }
        }
        return -1;
    }
}