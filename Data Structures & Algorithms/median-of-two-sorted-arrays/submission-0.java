class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2,nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int left = 0;
        int right =m;
        while(left <= right){
            int px = left + (right-left)/2;
            int py = (m+n+1)/2-px;

            int x1 = (px==0) ? Integer.MIN_VALUE : nums1[px-1];
            int x2 = (px==m)?Integer.MAX_VALUE : nums1[px];
            int y1 = (py==0)?Integer.MIN_VALUE:nums2[py-1];
            int y2 = (py==n)?Integer.MAX_VALUE: nums2[py];
            if(x1<= y2 && y1<= x2){
                if((m+n)%2 == 0){
                    return (Math.max(x1,y1)+Math.min(x2,y2))/2.0;
                }
                else{
                    return Math.max(x1,y1);
                }
            } 
            else if(x1>y2){
                right = px-1;
            }
            else{
                left = px+1;
            }
        }
        return 0.0;
    }
}
