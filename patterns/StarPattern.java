public class StarPattern {
    public static void main(String args[]){
        int n = 4 ;
        for( int line = 1; line <= n ; line ++){
            for (int starCount = 1 ; starCount <= line ; starCount ++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}