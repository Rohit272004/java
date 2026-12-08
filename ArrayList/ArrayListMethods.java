import java.util.*;
public class ArrayListMethods {
 
    public static int maxElement (ArrayList<Integer> list){
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i< list.size(); i++){
            max = Math.max(max,list.get(i));
        }
        return max;
    }

    public static void swap (ArrayList<Integer> list , int src , int dest){
        int temp = list.get(src);
        list.set(src,list.get(dest));
        list.set(dest,temp);
    }

    public static void reverse (ArrayList<Integer>list){
        int n = list.size();
        for(int i = 0 ; i < n/2 ; i++){
            int temp = list.get(i);
            list.set(i,list.get(n-1-i));
            list.set(n-1-i,temp);
        }
    }

    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(5);
        list.add(25);
        list.add(15);
        int n = list.size();

        System.out.println(list);

        // find maxElement;
        System.out.println("Max Element is "+ maxElement(list));

        //swap elements in an ArrayList\
        swap(list,2,4);
        System.out.println("Swapped ArrayList is "+list);

        //reverse an ArrayList
        reverse(list);
        System.out.print("Reversed ArrayList is ");
        System.out.println(list);

        //sort an ArrayList
        Collections.sort(list); //sort in ascending order
        System.out.println(list);
        Collections.sort(list ,Collections.reverseOrder()); //sort in descending order
        System.out.println(list);
    }


}