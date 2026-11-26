import java.util.Scanner;
public class Diamond {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int dimensions = input.nextInt();
    if(dimensions % 2 != 0){  
      for(int row = 1; row < dimensions; row+=2){
        System.out.print(" ");
      
        for(int starCount = 1; starCount <= row; starCount++){
          System.out.print("*");
        } 
        System.out.println();
      }

      for(int i = dimensions; i > 0; i-=2){
        System.out.print(" ");
      
        for(int j = 1; j <= i; j++){
          System.out.print("*");
        } 
        System.out.println();
      }
    }
    input.close();
  }
}
