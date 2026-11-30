//https://leetcode.com/problems/trapping-rain-water/
class Solution {
    public int trap(int[] height) {
        int ans=0;
        int l=0;
        int r=height.length-1;
        int lmax=height[0];
        int rmax=height[r];
        while(l<=r){
            if(lmax<rmax){
                lmax=Math.max(lmax,height[l]);
                int v=Math.min(lmax,rmax)-height[l];
                ans+=v<0?0:v;
                l++;
            }
            else{
                rmax=Math.max(rmax,height[r]);
                int v=Math.min(rmax,lmax)-height[r];
                ans+=v<0?0:v;
                r--;
            }
        }
        return ans;
    }
}
