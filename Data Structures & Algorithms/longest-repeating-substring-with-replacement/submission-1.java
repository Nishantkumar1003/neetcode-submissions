class Solution {
    public int characterReplacement(String s, int k) {
        int end =0;
        int start=0;
        int max_length=0;
        int max_freq=0;
        int[] arr = new int[26];
        while(end < s.length()){
            arr[s.charAt(end)-'A']++;
            max_freq = Math.max(max_freq,arr[s.charAt(end)-'A'] );
            int size = end-start+1;
            if(size-max_freq>k){
                arr[s.charAt(start)-'A']--;
                start++;
            }
            max_length = Math.max(max_length,end-start+1);
            end++;

            
        }
        return max_length;
    }
}
