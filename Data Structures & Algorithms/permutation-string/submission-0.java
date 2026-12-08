class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int start = 0;
        int end = 0;
        int[] arr1 = new int[26];
        for(int i=0;i<s1.length();i++){
            arr1[s1.charAt(i)-'a']++;
        }
        int[] arr2 = new int[26];
        while(end<s2.length()){
            arr2[s2.charAt(end)-'a']++;
            if(end-start+1 > s1.length()){
                arr2[s2.charAt(start)-'a']--;
                start++;
            }
            if(Arrays.equals(arr1,arr2)){
                return true;
            }
            end++;
            }
            return false;
    }
}
