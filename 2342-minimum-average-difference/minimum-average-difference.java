class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        if(nums.length==1 && nums[0]==0) return 0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        long leftsum=0;
        long min=Integer.MAX_VALUE;
        int res=0;
        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];
            long leftavg=leftsum/(i+1);
            long rightsum=total-leftsum;
            //what if righr side reaches last index we cannot divide by 0 so because of the we use this case
            long rightavg=(i==nums.length-1)?0:rightsum/(nums.length-i-1);
            long val=Math.abs(leftavg-rightavg);
            if(val<min){
                min=val;
                res=i;
            }
        }
        return res;
    }
}