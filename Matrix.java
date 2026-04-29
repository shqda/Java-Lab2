public class Matrix {
    private int size;
    private int[][] matrix;

    public Matrix(int n) {
        size = n;
        matrix = new int[n][n];
    }


    public Matrix(Matrix other) {
        size = other.size;
        matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            System.arraycopy(other.matrix[i], 0, this.matrix[i], 0, this.size);
        }
    }


    public int getElement(int row, int column) {
        return matrix[row][column];
    }   
    
    
    public void setElement(int row, int column, int value) {
        matrix[row][column] = value;
    }


    public Matrix sum(Matrix other) {
        Matrix newM = new Matrix(size);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                newM.matrix[i][j] = matrix[i][j] + other.matrix[i][j];
            }
        }
        return newM;
    }


    public Matrix product(Matrix other) {
        Matrix newM = new Matrix(size);
        for (int i = 0; i < size; i++) { 
            for (int j = 0; j < size; j++) { 
                int sum = 0;
                for (int k = 0; k < size; k++) {
                    sum += matrix[i][k] * other.matrix[k][j];
                }
                newM.matrix[i][j] = sum;
            }
        }
        return newM;
    }


    public Matrix doMiracle(int type) {
        Matrix copy = new Matrix(this);
        if (type == 0) {
            copy.flipVertical();
        }
        else if (type == 1) {
            copy.flipHorizontal();
        }
        return copy;
    }



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append("[ ");
            for (int j = 0; j < size; j++) {
                sb.append(matrix[i][j]).append(" ");
            }
            sb.append("]\n");
        }
        return sb.toString();
    }


    private void flipVertical() {
        for (int i = 0; i < size / 2; i++) {
            int[] temp = matrix[i];
            matrix[i] = matrix[size - 1 - i];
            matrix[size - 1 - i] = temp;
        }
    }


    private void flipHorizontal() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][size - 1 - j];
                matrix[i][size - 1 - j] = temp;
            }
        }
    }
}