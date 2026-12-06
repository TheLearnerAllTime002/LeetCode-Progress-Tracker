class Solution {
    public int missingNumber(int[] nums) {
        // int XOR = 0;

        // for(int i = 0; i<= nums.length ; i++){
        //     XOR = XOR ^ i;
        // }

        // for(int num : nums){
        //     XOR = XOR ^ num;
            
        // }
        // return XOR;

        //using general method 

        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum = sum + nums[i];
        }

        int actualSum = (nums.length * (nums.length + 1))/2 ;
        int missingNum = actualSum - sum;

        return missingNum;
    }
    
}