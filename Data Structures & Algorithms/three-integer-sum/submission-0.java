class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int target = -nums[i];
            HashMap<Integer,Integer> map = new HashMap<>();
            for(int j=i+1;j<nums.length;j++){
                List<Integer> list = new ArrayList<>();
                if(map.containsKey(target-nums[j])){
                    list.add(nums[j]);
                    list.add(nums[i]);
                    list.add(nums[map.get(target-nums[j])]);
                    Collections.sort(list);
                    if(!ans.contains(list)){
                    ans.add(list);
                    }
                }
                map.put(nums[j],j);

            }
        }
        return ans;
    }
}
