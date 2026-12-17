class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr = new int[2*n];
        int mid = (nums.length-1)/2;
        int j = mid+1;
        int k = 0;
        for(int i=0;i<arr.length;i+=2){
            arr[i] = nums[k];
            k++; 
        }
        for(int i=1;i<arr.length;i+=2){
            arr[i] = nums[j];
            j++; 
        }
        return arr;
    }
}