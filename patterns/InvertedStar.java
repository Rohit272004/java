public class InvertedStar {
    public static void main(String args []){
        int n = 4 ;
        for(int line = 1 ; line <= n ;line ++){
            for(int starCount = 1 ; starCount <= n-line+1 ; starCount++){
                System.out.print("*");
            }
            System.out.println();
        }
        

//for line = 1 , star = 1 to 4 , (n = 4)
//for line = 2 ,star = 1 to 3 
//...
//...

//decemrent approach 
    for(int line = n ; line >= 1 ; line --){
        for(int star = 1; star <= line ; star ++){
            System.out.print("*");
        }
        System.out.println();
    }
    }
}