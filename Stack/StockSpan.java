
import java.util.Stack;

public class StockSpan{
    public static void CalculateStockSpan(int [] stockPrize , int [] previousGreater){
        Stack<Integer>  s = new Stack<>();

        s.push(0);
        previousGreater[0] = 1;
        for(int i = 1 ; i < stockPrize.length ; i ++){
            while(!s.isEmpty() && stockPrize[i] >= stockPrize[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()) previousGreater[i] = i+1;
            else {
                previousGreater[i] = i - s.peek();
            }
            s.push(i); 
        }
    }
    public static void main(String[] args) {
        int[] stockPrize = {100,85,60,70,85,100};
        int previousGreater[] = new int[stockPrize.length];
        CalculateStockSpan(stockPrize , previousGreater);

        for(int value : previousGreater){
            System.out.println(value);
        }

    }
}
