class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        int[] prefix = new int[nums.length];
        int[] sufix = new int[nums.length];
        int p=1;
        int s=1;
        int n=nums.length;
        
        for(int i=0;i<n;i++){
            p*=nums[i];
            prefix[i]=p;
            s*=nums[n-1-i];
            sufix[n-1-i]=s;
           
        }
        for(int i=0;i<n;i++){
            int val=1;
            if(i-1>-1)val*=prefix[i-1];
            if((i+1)<n)val*=sufix[i+1];
            res[i]=val;
        }
        return res;
        
    }
}  
