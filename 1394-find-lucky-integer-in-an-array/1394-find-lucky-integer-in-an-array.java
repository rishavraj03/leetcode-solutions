class Solution {
    public int findLucky(int[] arr) {
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i=0;i<arr.length;i++){
        //     map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        // }

        // int max = -1;

        // for(int key : map.keySet()){
        //     if(key == map.get(key)){
        //         if(key > max){
        //             max = key;
        //         }
        //     }
        // }

        // return max;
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