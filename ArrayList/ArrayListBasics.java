import java.util.*;
public class ArrayListBasics {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list); // add takes O(1) time

        list.add(1,40); // push the numbers to the right and add new takes O(n) time
        System.out.println(list);

        int num = list.get(2); // get takes O(1) time
        System.out.println(num); 

        list.remove(2); // remove takes O(n) time
        System.out.println(list);

        list.add(30);
        System.out.println(list);
        list.set(2,50); // set takes O(n) time , replaces the existing value
        // list.set(4,70); //out of Index Bound
        System.out.println(list);

        //contains also takes O(n) time
        System.out.println(list.contains(10)); //true
        System.out.println(list.contains(80)); // false


        // add method adds value from the end of the array , add method with index pushes the other values and add the value to that index
        // set values replaces the value at the index with the new value
    }

}