class Solution {
    public int majorityElement(int[] nums) {
        int num = 0;
        int maxVal = 0;
        for(int i = 0; i< nums.length; i++) {
            if(maxVal == 0) {
                num = nums[i]; 
            }

            maxVal += (nums[i] == num) ? -1 : 1;
        }
        return num;
    }   
}