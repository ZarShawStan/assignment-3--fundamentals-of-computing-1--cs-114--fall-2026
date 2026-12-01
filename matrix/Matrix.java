

public class Matrix {
    public int[][] matrix = new int[0][0];
    public Matrix(int size){
        if (size >= 1){
        matrix = new int[size][size];
        System.out.println("The size of your matrix is " + size + " x " + size);
        }     
    }   
        
    private void swap(int x1, int y1, int x2, int y2){
        
    }
    public void printMatrix(){
        System.out.println(matrix);
    }
    public void populateMatrix(){
       // for(int i=0; i < (size*size); i++);

    }
    public void flipMatrix(){
        swap(0, 0, 0, 0);
    }
    
}
