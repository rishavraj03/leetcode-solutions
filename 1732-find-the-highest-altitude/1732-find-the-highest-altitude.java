class Solution {
    public int largestAltitude(int[] gain) {
        int[] nums = new int[gain.length+1];
        int j=0;
        nums[0] = 0;
        for(int i=0;i<gain.length;i++){
            nums[j+1] = nums[j]+gain[i];
            j++;
        }
        
        int max = nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max = nums[i];
            }
        }
        return max;
    }
}