class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;
        int buy = prices[0];

        for(int x : prices){
            //jo value chhota hoga uspe buy kr lange
            if(x < buy){
                buy = x;
            }

            else if(x - buy > maxProfit){
                maxProfit = x-buy;
            }
        }

        return maxProfit;
        
    }
}


// class Solution {
//     public int maxProfit(int[] prices) {
//           int profit = 0;
//           int maxProfit = 0;
//         for(int i = 0; i < prices.length; i++){
//             for(int j = i + 1; j < prices.length; j++){
//                 if(prices[j] > prices[i]){
//                     profit = prices[j] - prices[i];

//                     if(profit > maxProfit){
//                         maxProfit = profit;
//                     }
//                 }
//             }
//         }

//         return maxProfit;
//     }
// }

// class Solution {
//     public int maxProfit(int[] prices) {
//         int buy = prices[0];
//         int maxProfit = 0;

//         for(int n : prices){
//             if(n < buy){
//                 buy = n;
//             }

//             else if(n-buy > maxProfit){
//                 maxProfit = n - buy;
//             }
//         }

//         return maxProfit;
//     }
// }


