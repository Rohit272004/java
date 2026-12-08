
import java.util.Stack;

public class NextGreater{
    public static void CalculateNextGreater(int [] arr , int [] nextGreater){
        Stack<Integer>  s = new Stack<>();

    
        for(int i = arr.length -1 ; i >= 0; i--){
            if(s.isEmpty()){
                nextGreater[i] = -1;
            }else {
                while(!s.isEmpty() && arr[i] <=  s.peek()){
                    s.pop();
                }
                if(s.isEmpty()){
                    nextGreater[i] = -1;
                }else{
                    nextGreater[i] = s.peek();
                }
            }
           
            s.push(arr[i]);
        }
    }
    public static void main(String[] args) {
        int[] arr = {100,85,60,70,85,100};
        int nextGreater[] = new int[arr.length];
        CalculateNextGreater(arr, nextGreater);

        for(int value : nextGreater){
            System.out.println(value);
        }

    }
}
