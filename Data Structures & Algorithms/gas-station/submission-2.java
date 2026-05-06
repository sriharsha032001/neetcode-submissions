class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int currentGas = 0;
        int start = 0;
        int totalGas = 0;

        for(int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalGas = totalGas + net;
            currentGas = currentGas + net;

            if(currentGas < 0) {
                start = i + 1;
                currentGas = 0;
            }

        }
        if(totalGas >= 0) {return start;}
        return -1;
    }
}
