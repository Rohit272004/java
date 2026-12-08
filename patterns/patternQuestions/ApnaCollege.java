public class ApnaCollege {

    public static void HollowRectange(int row , int col){
        for(int i = 1 ; i <= row ; i++){
            for(int j = 1 ; j <= col ; j++){ 
                if(i == row || j == col || i == 1 || j == 1){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void InvertRotatedHalfPyramid(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= n-i ; j++){
                System.out.print(" ");
            }
            for(int star = 1 ; star <= i ; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void InvertedHalfNumberPyramid(int n){
        for(int i = 1 ; i <= n ; i++){
            for(int j=1 ; j<= n-i+1 ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void FloydsTriangle(int n ){
        int number = 1 ;
        for(int i = 1 ; i<= n ; i++){
            for(int j=1 ; j<= i ;j++){
                System.out.print(number+ " ");
                number++;
            }
            System.out.println();
        }
    }

    public static void O_1Triangle(int n){
        for (int i = 1; i <= n; i++) {
            for(int j=1 ; j<= i ; j++){
                if( (i+j)%2 == 0){
                    System.out.print("1 ");
                }else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    public static void DiamondPattern(int n){
        for(int i = 1 ; i <= n ;i++ ){
            for(int j = 1 ; j<= n-i ;j++){
                System.out.print(" ");
            }
            for(int k = 1 ; k <= (2*i-1) ; k++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i = n-1 ; i >=1 ;i--){
            for(int j = 1 ; j<= n-i ;j++){
                System.out.print(" ");
            }
            for(int k = 1 ; k <= (2*i-1) ; k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void NumberPyramid(int n){
        int number = 1;
        for(int i =1 ; i<= n ;i++){
            for(int j = 1; j<= n-i ;j++){
                System.out.print(" ");
            }
            for(int k = 1 ; k <= i ;k ++){
                System.out.print(number + " ");
            }
            System.out.println();
            number++;
        }
    }

    public static void PalindromicNumberPyramid(int n){
        for(int i = 1 ; i<= n ; i++){
            for(int j = 1 ; j<= n-i ; j++){
                System.out.print("  ");
            }
            for(int k = i ; k >= 1; k--){
                System.out.print(k+" ");
            }
            for(int l = 2 ; l <= i ; l++){
                System.out.print(l+" ");
            }
            System.out.println("");
        }
    }
    public static void main(String args[]){
        // HollowRectange(4 , 5);
        // InvertRotatedHalfPyramid(4);
        // InvertedHalfNumberPyramid;
        // FloydsTriangle(5);
        // O_1Triangle(10);
        DiamondPattern(5);
        // NumberPyramid(5);
        // PalindromicNumberPyramid(5);
    }
}