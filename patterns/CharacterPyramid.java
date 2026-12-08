public class CharacterPyramid {
    public static void main(String args[]){
        int n = 5 ; 
        char chars = 'A';
        for (int line = 1 ; line <= n ; line ++){
            for( int j = 1 ; j<= line ; j++){
                System.out.print(chars);
                chars++ ;
            }
            System.out.println();
        }
    }
}
//output 
// A
// BC
// DEF
// GHIJ
// KLMNO