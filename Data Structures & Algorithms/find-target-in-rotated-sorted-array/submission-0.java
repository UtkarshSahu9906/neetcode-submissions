class Solution {
    public int search(int[] nums, int target) {
        int n= nums.length;
        int start;
        int end;
        if(Math.abs(nums[0]-target)<Math.abs(nums[n-1]-target)){
for(int i=0;i<n;i++)
if(nums[i]==target) return i;
        }
        else{
            for(int i=n-1;i>=0;i--)
if(nums[i]==target) return i;
        }

        return -1;
        
    }
}
