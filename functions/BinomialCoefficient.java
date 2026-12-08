public class BinomialCoefficient {

    public static int factorial(int a ){
        int f = 1 ;
        for(int i=1 ; i<=a ; i++){
            f=f*i ; 
        }
        return f ;
    } 

    public static int BC(int n, int r){
        int a = factorial(n);
        int b = factorial(r);
        int c = factorial(n-r);
        return (a /(b*c));
    }
    public static void main(String[] args) {
        int a = factorial(4);
        System.out.println("factorial is "+ a);
        int BC = BC(5, 4);
        System.out.println("Binomial Coefficient " + BC);
    }
}