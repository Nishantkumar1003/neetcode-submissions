class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int maxcount =0;
        for(int i=0;i<nums.length;i++){
            if(!set.contains(--nums[i])){
                int count =0;
                int temp = nums[i]+1;
                while(set.contains(temp)){
                    count++;
                    temp++;
                }
                maxcount = Math.max(maxcount,count);
            }
        }
        return maxcount;
    }
}
