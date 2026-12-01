

public class Matrix {
    public int[][] matrix = new int[0][0];
    public Matrix(int size){
        if (size >= 1){
        matrix = new int[size][size];
        System.out.println("The size of your matrix is " + size + " x " + size);
        System.out.println();
        }     
    }   
        
    private void swap(int x1, int y1, int x2, int y2){
        int temporaryValue = matrix[x1][y1];
        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temporaryValue;
    }
    public void printMatrix(){
        for(int row = 0; row < matrix.length; row++){
            for(int column = 0; column < matrix.length; column++){
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }
    }
    public void populateMatrix(){
       int startValue = 1;
        for(int row = 0; row < matrix.length; row++){
            for(int column = 0; column < matrix.length; column++){
                matrix[row][column] = startValue++;
            }

       }


    }
    public void flipMatrix(){
        swap(0, 0, 0, 0);
    }
    
}
