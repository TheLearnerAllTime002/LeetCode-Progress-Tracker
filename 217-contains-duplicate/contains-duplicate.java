class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> hashmap = new HashMap<Integer, Integer>();
        for(int i = 0; i< nums.length; i++){
            if(hashmap.containsKey(nums[i])){
                return true;
            } else{
                hashmap.put(nums[i], i);
            }
        }
        return false;
    }
}