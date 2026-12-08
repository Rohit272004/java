
// Encapsulation Basics
public class OOPSfundamentals {
    public static void main(String args[]){

        //getters and setters are used to access private variables
        // Pen newPen = new Pen();
        
        // newPen.color = "red";

        // newPen.setColor("red");

        Pen blackPen = new Pen("black",10); // use of constructors 

        // System.out.println(blackPen.color); //cant access private things use getter or setter functions
        System.out.println(blackPen.getColor());
        System.out.println(blackPen.getPrize());

        blackPen.setColor("red");
        System.out.println(blackPen.getColor());
    }

    public static class Pen{
    //private variables cannot be accessed directly this we use getters and setters
    private  String color = "Red"; 
    private  int prize = 10; 
    
    //constructors are created by default after everytime a object is made but can be created to do extra things
    Pen(String color , int prize){
        System.out.println("New Pen object is created");
        this.color = color ;
        this.prize = prize;
    }

    //private variable are accessed using getters and setters 

    void setColor(String color){
        this.color = color; //this keyword references to current object
    }
    void setPrize(int prize){
        this.prize = prize;
    }

    String getColor(){
        return this.color;
    }
    int getPrize(){
        return this.prize;
    }
    
}

}

