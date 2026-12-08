public class kunal{
    public static void Pattern31(int n){
        for(int i = 0 ; i <= 2*n ; i++){
            for(int j = 0; j <= 2*n ; j++){
                int number = n - Math.min(Math.min(i, j) , Math.min(2*n-i ,2*n-j)) + 1;
                System.out.print(number + " ");   
            }
            System.out.println();
        }
    }

    public static void Pattern34(int n){
        char a = 'A';
        char start = (char)(a + n );
        for (int i = 1 ; i <= n; i++){
            for(int j = 1; j <= n-i+1 ; j++){
                System.out.print((char) (start- j));
            }
            start--;
            System.out.println();
        }
    }    

    public static void Pattern32(int n){
        char a = 'A';
        char start = (char)(a + n );
        for (int i = 1 ; i <= n; i++){
            for(int j = i; j >=1 ; j--){
                System.out.print((char) (start- j));
            }
            System.out.println();
        }
    }

    public static void Pattern35(int n){
        int pos = 1;
        for(int row = 1; row <= n; row++){
        
            for(int col = 1; col <= row; col++){
                char ch = (char)('a' + (pos - 1));
                if(pos % 2 == 0){
                    ch = Character.toUpperCase(ch);
                }
                System.out.print(ch + " ");
                pos++;
            }
            System.out.println();
        }
    }

    public static void main(String args []){
        // Pattern31(3);
        // Pattern32(10);
        // Pattern34(10);
        Pattern35(5);
    }
}