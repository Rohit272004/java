
import java.util.Stack;

public class NextGreaterElement {

    public static void findNextGreaterElement(int[] nums, int[] answer) {
        Stack<Integer> s = new Stack<>();
        for (int i = nums.length - 1; i >= 0; i--) {
            int val = nums[i];

            while (!s.isEmpty() && val >= s.peek()) {
                s.pop();
            }
            if (s.isEmpty()) {
                answer[i] = -1;
                s.push(val);
            } else {
                answer[i] = s.peek();
                s.push(val);
            }
        }
    }

    public static void findLeftSmallerElement(int[] nums, int[] answer) {
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < nums.length ; i++) {
            int val = nums[i];

            while (!s.isEmpty() && val <= s.peek()) {
                s.pop();
            }
            if (s.isEmpty()) {
                answer[i] = -1;
                s.push(val);
            } else {





























































































































































































































































                
                answer[i] = s.peek();
                s.push(val);
            }
        }
    }
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 3};
        int[] answer = new int[nums.length];
        findNextGreaterElement(nums, answer);
        for (int ans : answer) {
            System.out.print(ans + " ");
        }

        System.out.println("");
        int leftSmallest [] = new int[nums.length];
        findLeftSmallerElement(nums,leftSmallest );
        for (int ans : leftSmallest) {
            System.out.print(ans + " ");
        }
    }
}
