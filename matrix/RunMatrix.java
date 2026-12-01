import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a size for your matrix: ");
    int size = input.nextInt();
    //Scanner scanner = new Scanner(System.in);
   // int size = scanner.nextInt();
    Matrix matrix = new Matrix(size);
    matrix.printMatrix();
    input.close();
  }
  
}
