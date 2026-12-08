import java.util.*;
public class ShortestPath{
    public static double  claculateDisplacement(String path){
        int x = 0 , y = 0 ;
        for(int i = 0 ; i < path.length() ; i++){
            switch (path.charAt(i)) {
                case 'E' -> x++;
                case 'W' -> x--;
                case 'N' -> y++;
                default -> y--;
            }
        }
        double d = x*x + y*y;
        return Math.floor(Math.sqrt(d));
    }
    public static void main(String args[]){
        System.out.print("Enter the path : " );
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        double cost = claculateDisplacement(path);
        System.out.println("Total Displacement is :" + cost);
    }
}