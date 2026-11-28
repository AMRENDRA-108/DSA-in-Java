class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        

        return (arrivalTime + delayedTime) % 24 >= 0 ? (arrivalTime + delayedTime) % 24 : arrivalTime + delayedTime; 
    }
}