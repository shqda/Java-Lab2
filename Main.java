public class Main {
    public static void main(String[] args) {
        int n = 2; 
        
        Matrix a = new Matrix(n);
        Matrix b = new Matrix(n);

        a.setElement(0, 0, 4);
        a.setElement(0, 1, 3);
        a.setElement(1, 0, 2);
        a.setElement(1, 1, 1);

        b.setElement(0, 0, 8);
        b.setElement(0, 1, 7);
        b.setElement(1, 0, 6);
        b.setElement(1, 1, 5);

        Matrix sumResult = a.sum(b);
        Matrix productResult = a.product(b);

        System.out.println("Matrix A:");
        System.out.println(a);

        System.out.println("Matrix B:");
        System.out.println(b);

        System.out.println("Matrix sum (A + B):");
        System.out.println(sumResult);

        System.out.println("Matrix product (A * B):");
        System.out.println(productResult);

        Matrix c = new Matrix(2);
        Matrix d = new Matrix(2);


        c.setElement(0, 0, 1);
        c.setElement(0, 1, 1);
        c.setElement(1, 0, 1);
        c.setElement(1, 1, 0);

        d.setElement(0, 0, 1);
        d.setElement(0, 1, 1);
        d.setElement(1, 0, 1);
        d.setElement(1, 1, 0);

        System.out.println("Matrix C pow 1:\n");
        System.out.println(c);
        for (int i = 0; i < 9; i++) {
            c = c.product(d);
            System.out.printf("Matrix C pow %d:\n", i + 2);
            System.out.println(c);
        }

        System.out.println("Horyzontally flipped C: ");
        System.out.println(c.doMiracle(0));

        System.out.println("Vertically flipped C: ");
        System.out.println(c.doMiracle(1));
    }
}
