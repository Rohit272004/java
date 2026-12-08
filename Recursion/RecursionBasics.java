public class RecursionBasics {
    public static void PrintDec(int n){
        if(n == 1) {
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        PrintDec(n-1);
    }

    public static void PrintInc(int n){
        if(n==1){
            System.out.print(n + " ");
            return ;
        }
        PrintInc(n-1);
        System.out.print(n + " ");
    }   
    public static void main(String[] args) {
        //print Numbers from N to 1 
        PrintDec(10);

        //print numbers from 1 to N
        PrintInc(10);
    }
}