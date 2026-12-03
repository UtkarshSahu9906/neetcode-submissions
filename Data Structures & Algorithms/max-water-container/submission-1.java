class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int max =0;
        int s= 0;
        int e =n-1;

        while(s<e){
            int min = Math.min(heights[s],heights[e]);
            max = Math.max(max,(e-s)*min);
            if(heights[e]<heights[s])e--;
            else s++;

        }return max;
        
    }
}
