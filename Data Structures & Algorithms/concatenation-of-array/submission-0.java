class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] ar =new int[n*2];
        for(int i=0;i<2;i++)
        for(int j=0;j<n;j++){
            if(i==1) ar[n+j]=nums[j];
            else ar[j]=nums[j];
        }
        return ar;
    }
}