class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer , Integer> map = new HashMap<>();
      for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
      }
      int[] ans = new int[k];
      for(int i=0;i<k;i++){
        int maxfreq =0;
        int element=0;
        for(Map.Entry<Integer ,Integer> entry:map.entrySet()){
            if(maxfreq<entry.getValue()){
                maxfreq=entry.getValue();
                element = entry.getKey();
            }
        }
        ans[i]=element;
        map.remove(element);

      }
      return ans;

    }
}
