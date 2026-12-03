class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<numbers.length;i++){
            int val = numbers[i];
           if(map.containsKey(target-val)){
            return new int[]{map.get(target-val)+1, i+1};
           }

        map.put(val,i);

        }
        return new int[]{0,0};

    }
        
    
}
