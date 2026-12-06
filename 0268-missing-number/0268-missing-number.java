class Solution {
    public int missingNumber(int[] nums) {
        // Arrays.sort(nums);
        // if(nums[0] != 0){
        //     return 0;
        // }
        // int i;
        // for(i=0;i<nums.length-1;i++){
        //     if(nums[i+1]-nums[i] != 1){
        //         return nums[i]+1;
        //     }
        // }
        // return nums[i]+1;

        int sum1=0;
        int sum2=0;
        sum1 = nums.length*(nums.length+1)/2;
        for(int i=0;i<nums.length;i++){
            sum2 += nums[i];
        }
        return sum1-sum2;
    }
}