class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>map = new HashMap<>();
        int start =0;
        int end =0;
        int max_length=0;
        while(end<s.length()){
            if(map.containsKey(s.charAt(end))){
                start = Math.max(map.get(s.charAt(end))+1,start);
            }
            
                int length = end-start+1;
                max_length=Math.max(max_length,length);
                
            
            map.put(s.charAt(end),end);
            end++;
            
        }
        return max_length;
    }
}
