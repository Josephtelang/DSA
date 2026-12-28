class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0 ;i<nums.length ; i++){
            int key = nums[i];
            map.put(key,map.getOrDefault(key,0)+1);
        }

        int result = 0;
        for(int key : map.keySet()){
            if(map.get(key) > nums.length/2){
                result = key;      
            }
        }

        return result;
    }
}