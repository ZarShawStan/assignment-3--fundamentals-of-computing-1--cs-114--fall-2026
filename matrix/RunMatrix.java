import java.util.Scanner;

public class RunMatrix {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a size for your matrix: ");
    System.out.println();
    int size = input.nextInt();
    Matrix matrix = new Matrix(size);
    System.out.println("printed mtrix with default values: ");
    matrix.printMatrix();
    input.close();
  }
  
}
