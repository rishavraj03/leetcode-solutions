class Solution {
    public int findLucky(int[] arr) {
        Arrays.sort(arr);
        int max = -1;
        for(int i=0;i<arr.length;i++){
            if(i>=1 && arr[i] == arr[i-1]){
                continue;
            }
            int count = 1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count == arr[i]){
                if(arr[i]>max){
                    max = arr[i];
                }
            }
        }
        return max;
    }
}