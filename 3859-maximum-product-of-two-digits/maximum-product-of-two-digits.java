class Solution {
    public int maxProduct(int n) {
        int max = 0;
        int Smax = 0;
        while(n > 0){

           int digit = n % 10;
           if(digit > max){
              Smax = max;
              max = digit;
           }
           else if(digit > Smax){
              Smax = digit;
           }
          n /= 10;
        }
        return max*Smax;
    }
}