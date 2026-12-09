class Solution {
    public int mySqrt(int x) {
        long i=0;;
        while(i>=0){
            if(i*i == x){
                return (int)i;
            }
            else if(i*i < x){
                if((i+1)*(i+1) > x){
                    return (int)i;
                }
                else{
                    i++;
                }
            }
            else{
                return (int)i-1;
            }
        }
        return -1;
    }
}