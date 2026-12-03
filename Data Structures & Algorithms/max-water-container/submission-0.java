class Solution {
    public int maxArea(int[] nums) {
        int start = 0;
        int end = nums.length-1;
        int max_water =0;
        int height=0;
        int width=0;
        while(start<end){
        height = Math.min(nums[start],nums[end]);
        width = end-start;
        int water = height*width;
        max_water = Math.max(max_water,water);
        if(nums[start]>nums[end]){
            end--;
        }
        else{
            start++;
        }

        }
        return max_water;
        

    }
}
