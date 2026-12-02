class Solution {
    public int singleNonDuplicate(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        while(low<high){
            int mid = low + (high-low)/2;

            //mid and next to mid element is equal
            if(nums[mid]==nums[mid+1]){

                //here, mid is even so, single element must be in right side that is in between mid and last element.
                if(mid%2==0){
                    //here we did mid+2 , because mid and mid+1 are equal so next to next element of mid to last element will be the checked. 
                    low = mid+2;
                }
                else{
                    high = mid-1;
                }
            }
            //mid and previous to mid element is equal
            else if(mid>0 && nums[mid]==nums[mid-1]){
                //here, mid is even so, single element must be in left side that is in between mid and first element.
                if(mid%2==0){
                    //here we did mid-2 , because mid and mid-1 are equal so previous to previous element of mid to first element will be the checked.
                    high = mid-2;
                }
                else{
                    low = mid+1;
                }
            }
            else{
                //here, returned nums[mid] because if mid in not equal to mid-1 or mid+1 then mid is the single elemnet , so we returned nums[mid].
                return nums[mid];
            }
        }
        //here we returned low because if there is only one element then the while loop will not work , in that case it return low.
        return nums[low];
    }
}