class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character , Integer> map = new HashMap<>();
        int start =0;
        int end =0;
        int  min_length = Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int requiredCount = t.length();
        while(end<s.length()){
            char ch = s.charAt(end);
            if(map.containsKey(ch)){
                if (map.get(ch) > 0)
                requiredCount--;
                map.put(ch,map.get(ch)-1);
            }
            while(requiredCount==0){
                if(end-start+1 < min_length){
                    min_length = end-start+1;
                    ans = start;
                }
                if(map.containsKey(s.charAt(start))){
                    map.put(s.charAt(start),map.get(s.charAt(start))+1);
                if(map.get(s.charAt(start))>0){
                    requiredCount++;
                }
                }
                
                start++;
            }
            end++;

        }
        return min_length == Integer.MAX_VALUE?"":s.substring(ans,ans+min_length);
    }
}
