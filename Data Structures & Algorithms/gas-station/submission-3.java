class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            int gain = gas[i] - cost[i];
            total += gain;
            tank += gain;

            // if tank goes negative, can't start from this or previous stations
            if (tank < 0) {
                start = i + 1; // move start to next station
                tank = 0;      // reset current tank
            }
        }

        // If total gas < total cost, it's impossible
        return total >= 0 ? start : -1;
    }
}
