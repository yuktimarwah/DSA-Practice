class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int totalGas = 0;
        int totalCost = 0;

        for (int i = 0; i < gas.length; i++) {

            totalGas += gas[i];
            totalCost += cost[i];

        }

        if (totalGas < totalCost) return -1;

        int start = 0;
        int bal = 0;

        for (int i = 0; i < gas.length; i++) {

            bal = bal + gas[i] - cost[i];

            if (bal < 0) {

                bal = 0;
                start = i + 1;
                
            }

        }

        return start;


    }
}
