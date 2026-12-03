class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix_arr = new int[nums.length];
        int[] sufix_arr = new int[nums.length];
        int product=1;
        prefix_arr[0]=1;
        for(int i=1;i<nums.length;i++){
            prefix_arr[i] = prefix_arr[i-1]*nums[i-1];
        }
        sufix_arr[nums.length-1]=1;
        for(int i=nums.length-2;i>=0;i--){
            sufix_arr[i] = sufix_arr[i+1]*nums[i+1]; 
        }
        for(int i=0;i<nums.length;i++){
            nums[i] = prefix_arr[i]*sufix_arr[i];
        }
        return nums;
    }
}  
