class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int[] ans = new int[nums.length-k+1];
        int idx=0;
        while(idx<k){
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[idx]){
                dq.pollLast();
            }
            dq.offerLast(idx);
            idx++;
        }
        ans[0] = nums[dq.peekFirst()];
        for(int i=k;i<nums.length;i++){
            if(!dq.isEmpty() && dq.peekFirst() <= i-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            ans[i-k+1] = nums[dq.peekFirst()];

        }
        return ans;
    }
}
