class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min = 1;
        int max = 0;
        for(int i=0;i<piles.length;i++){
            if(piles[i]>max){
                max = piles[i];
            }
        }
        while(min<=max){
            int mid = min + (max-min)/2;
            long sum = 0;
            for(int i=0;i<piles.length;i++){
                sum = sum + Math.ceilDiv(piles[i],mid);
            }
            if(sum <= h){
                max = mid-1;
            }
            else{
                min = mid+1;
            }
        }
        return min;
    }
}