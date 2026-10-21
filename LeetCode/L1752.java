class Solution {
    public boolean check(int[] nums) {
        int n=nums[0];
        int res=0;
        for(int i=0;i<nums.length;i++){
                if(nums[i]>nums[(i+1)%nums.length]){
                    res++;
                }
                
                if(res>1){
                    return false;
                }
        }   

        return true;
    }
}