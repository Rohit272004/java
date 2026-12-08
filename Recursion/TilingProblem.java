public class TilingProblem{
    public static int CalNoOfWays(int n){
        if(n == 1 || n == 2) return n ;  
        int sleeping = CalNoOfWays(n-2);
        int standing = CalNoOfWays(n-1);
        return sleeping + standing;
    }
    public static void main(String [] args){
        int n = 3 ;
        System.out.println(CalNoOfWays(n));
    }
}