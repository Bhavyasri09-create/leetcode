class Solution {
    public int findKthLargest(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int max=nums[0];
        int min=nums[0];
        for(int num:nums){
            if(num>max){
                max=num;
            }
            if(num<min){
                min=num;
            }
        }
        for(int i=max;i>=min;i--){
            if(map.containsKey(i)){
                k-=map.get(i);
                if(k<=0) return i;
            }
        }
        return -1;
    }
}