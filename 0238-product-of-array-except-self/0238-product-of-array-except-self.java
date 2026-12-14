class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] arr = new int[nums.length];
        int j=0;
        int product = 1;
        
        int zerocount = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                zerocount++;
            }
            else {
                product = product * nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(zerocount == 0){
                arr[j] = product/nums[i];
                j++;
            }
            else if(zerocount == 1){
                if(nums[i]==0){
                    arr[j] = product;
                    j++;
                }
                else{
                    arr[j] = 0;
                    j++;
                }
            }
            else{
                arr[j] = 0;
                j++;
            }
        }
        return arr;
    }
}