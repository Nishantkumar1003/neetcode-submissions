class Solution {
    public int trap(int[] nums) {
        int n = nums.length;
        int[] lmax = new int[n];
        int[] rmax = new int[n];
        lmax[0] = nums[0];
        for(int i=1;i<n;i++){
            lmax[i] = Math.max(lmax[i-1],nums[i]);
        }
        rmax[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            rmax[i] = Math.max(rmax[i+1],nums[i]);
        }
        int ans =0;
        for(int i=0;i<n;i++){
            ans += Math.min(rmax[i],lmax[i])-nums[i];
        }
        return ans;


    }
}
