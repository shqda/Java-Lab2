public class Matrix {
    private int size;
    private int[][] data;

    public Matrix(int n) {
        size = n;
        data = new int[n][n];
    }


    public Matrix(Matrix other) {
        size = other.size;
        data = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                data[i][j] = other.data[i][j];
            }
        }
    }


    public int getElement(int row, int column) {
        return data[row][column];
    }   
    
    
    public void setElement(int row, int column, int value) {
        data[row][column] = value;
    }


    public Matrix sum(Matrix other) {
        Matrix result = new Matrix(size);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                result.data[i][j] = data[i][j] + other.data[i][j];
            }
        }
        return result;
    }


    public Matrix product(Matrix other) {
        Matrix result = new Matrix(size);
        for (int i = 0; i < size; i++) { 
            for (int j = 0; j < size; j++) { 
                int sum = 0;
                for (int k = 0; k < size; k++) {
                    sum += data[i][k] * other.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append("[ ");
            for (int j = 0; j < size; j++) {
                sb.append(data[i][j]).append(" ");
            }
            sb.append("]\n");
        }
        return sb.toString();
    }
}