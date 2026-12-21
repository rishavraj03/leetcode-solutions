class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int max = 0;
        if(cardPoints.length == k){
            for(int i=0;i<cardPoints.length;i++){
                sum = sum + cardPoints[i];
            }
            return sum;
        }
        else{
            for(int i=0;i<k;i++){
                sum = sum + cardPoints[i];
            }
            max = sum;
            int i = k-1;
            int j = cardPoints.length-1;
            while(i>=0){
                sum = sum - cardPoints[i] + cardPoints[j];
                max = Math.max(max, sum);
                i--;
                j--;
            }
            return max;
        }
    }
}