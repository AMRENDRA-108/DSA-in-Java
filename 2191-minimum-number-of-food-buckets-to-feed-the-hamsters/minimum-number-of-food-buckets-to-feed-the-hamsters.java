class Solution {
    public int minimumBuckets(String hamsters) {
        int n  = hamsters.length();
        int buckets = 0;

        for(int i = 0; i < n; i++){
            if(hamsters.charAt(i) == 'H'){
                //Check empty space for food left or right of hamster
                if( i + 1 < n && hamsters.charAt(i+1) == '.' ){
                    buckets++;
                    //skip i + 1
                    i = i + 2;
                }

                else if(i-1 >= 0 && hamsters.charAt(i-1) == '.'){
                    buckets++;
                }

                // if neither right nor left has an empty spot then -1
                else{
                    return -1;
                }
            }
        }

        return buckets;
    }
}