class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        
        int max = 0;

        int remCapacity = truckSize;

        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));

        for (int i = 0; i < boxTypes.length; i++) {
                
                if (boxTypes[i][0] <= remCapacity) {
                    
                    max += boxTypes[i][0] * boxTypes[i][1];
                    remCapacity -= boxTypes[i][0];
                    
                }
                else {

                    max += remCapacity * boxTypes[i][1];
                    remCapacity = 0;
                    
                }

                if (remCapacity == 0) {

                    return max;

                }
        }
        return max;
    }
}
