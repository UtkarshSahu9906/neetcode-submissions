class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        Arrays.sort(nums);
        int prev = nums[0];
        int count=1;
        int max =1;
        for(int i=1;i<nums.length;i++){
        if(nums[i]==prev)continue;
        else if(nums[i]==prev+1){
            count++; max=Math.max(max,count);
            prev=nums[i];
            }
        
        else {count=1; prev=nums[i];}
        }

        return max;
        
    }
}
