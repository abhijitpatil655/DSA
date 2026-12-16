class Solution {
    public int missingNumber(int[] nums) {
        int totalSum = nums.length * (nums.length+1)/2;
        int arrSum = 0;
        int missNum;

        for(int i=0;i<nums.length;i++){
            arrSum = arrSum + nums[i];
        }

        missNum = totalSum - arrSum;
        return missNum;
    }
}