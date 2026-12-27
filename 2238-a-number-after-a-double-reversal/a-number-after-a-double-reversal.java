class Solution {
    public boolean isSameAfterReversals(int num) {
        int lastdigit = num % 10;
        if(num == 0){
            return true;
        }
        else if(lastdigit == 0){
            return false;
        }
        else{
            return true;
        }
    }
}