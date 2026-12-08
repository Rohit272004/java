
import java.util.Scanner;

public class StringsBasics {
    public static void main(String[] args) {
        // @SuppressWarnings("RedundantStringConstructorCall")
        
        String str = new String("Method 1 to define a strings");
        String str2 = "Method 2 to define a string";
        System.out.println(str + "\n" + str2);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you name");
        String name = sc.nextLine();
        System.out.println("You name is " + name);

        //concatenate
        str +=str2;
        System.out.println("Concatenated string is :" + str);
    }
}