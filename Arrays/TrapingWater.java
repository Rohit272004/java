public class TrapingWater {
    public static void main(String arg[]){
        int numbers[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int maxWater = trappedWater(numbers);
        System.out.println(maxWater);
        System.out.println(-1);
    }
    // public static int trapingWater(int numbers []){
    //     int maxWater = 0 ;
    //     int n = numbers.length;

    //     int leftMaxArray [] = new int[n];
    //     int rightMAxArray [] = new int[n];

    //     leftMaxArray[0] = numbers[0];
    //     // System.err.println(leftMaxArray[0]);

    //     rightMAxArray[n-1] = numbers[n-1];

    //     for(int i = 1 ; i < n ; i ++){
    //         leftMaxArray[i] = Math.max(numbers[i], leftMaxArray[i-1]);
    //         // System.out.println(leftMaxArray[i]);
    //     }
    //     // System.out.println(".........");

    //     for(int i = n-2 ; i >= 0 ; i--){
    //         rightMAxArray[i] = Math.max(numbers[i],rightMAxArray[i+1]);
    //         System.out.println(rightMAxArray[i]);
    //     }
    //     // System.err.println(rightMAxArray[n-1]);
    //     // System.out.println(".........");

    //     for(int i = 0 ; i < n ; i++){
    //         int waterLevel = Math.min(leftMaxArray[i], rightMAxArray[i]) ;
    //         int trappedWater = waterLevel - numbers[i];
    //         maxWater = maxWater + trappedWater ;
    //     }
    //     return maxWater;

    // }

    public static int trappedWater(int numbers[]){
        int n = numbers.length;
        int maxWater = 0 ;
        int l = 0 , r = n-1 , lMax = 0 , rMax = 0 ;
        while(l < r){
            lMax = Math.max(lMax, numbers[l]);
            // System.out.println(lMax);

            rMax = Math.max(rMax, numbers[r]);
            // System.out.println(rMax);

            // System.out.println(".........");
            if(lMax < rMax){
                maxWater += (lMax - numbers[l]);
                l++;
            }else {
                maxWater += (rMax - numbers[r]);
                r-- ;
            }
        }

        return maxWater;

    }


}