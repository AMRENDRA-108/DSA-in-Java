class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int lp = 0;
        int rp = n -1;
        
        int maxArea = 0;

        while(lp < rp){
            int width = rp - lp;
            int heit = Math.min(height[lp], height[rp]);
            int area = width * heit;

             maxArea = Math.max(area,maxArea);

             if(height[lp] < height[rp]){
                lp++;
             }
             else{
                rp--;
             }
        }
       return maxArea; 
    }
}