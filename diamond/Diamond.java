import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int dimensions = input.nextInt();
    if(dimensions % 2 != 0){  
      for(int row = 1; row < dimensions; row+=2){
        for(int space = 0; space < (dimensions-row)/2 ; space++){
            System.out.print(" ");
          }
        for(int starCount = 1; starCount <= row; starCount++){
          System.out.print("*");
        } 
        System.out.println();
      }

      for(int row = dimensions; row > 0; row-=2){
        for(int space = 0; space < (dimensions-row)/2 ; space++){
            System.out.print(" ");
          }
        for(int starCount = 1; starCount <= row; starCount++){
          
          System.out.print("*");
          
        } 
        System.out.println();
      }
    }
    input.close();
  }
}
