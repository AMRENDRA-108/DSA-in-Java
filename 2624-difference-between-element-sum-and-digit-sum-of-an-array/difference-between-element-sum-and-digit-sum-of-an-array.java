class Solution {
    public int differenceOfSum(int[] nums) {
        int elementSum = 0;
        int digitSum = 0;
        for(int ele : nums){
            elementSum += ele;

            while(ele > 0){
                int digit = ele % 10;
                digitSum += digit;
                ele /= 10;
            }
        }

        // for(int ele : nums){
        //     //int sum = 0;
        //     while(ele > 0){
        //         int digit = ele % 10;
        //         digitSum += digit;
        //     }
        // }

        return elementSum - digitSum;
    }
}