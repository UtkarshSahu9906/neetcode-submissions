class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        int n=nums.length;
        int[] res = new int[2];

        for(int i=0;i<n;i++)
        map.put(nums[i],i);
        for(int i=0;i<n;i++){
            int val =nums[i];
            int complementIndex = map.getOrDefault(target-val,-1);
            if(complementIndex != -1 && complementIndex != i){
                res[0]=i;
                res[1]=complementIndex;
                return res;
            }
            
        }
        return res;
    }
}