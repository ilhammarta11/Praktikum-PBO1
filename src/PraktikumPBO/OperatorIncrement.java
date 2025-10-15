package PraktikumPBO;

public class OperatorIncrement {

    public static void main(String[] args) {
        int x = 5;

        System.out.println("Nilai awal x = " + x);

        int preIncrement = ++x;
        System.out.println("Setelah pre-increment (++x), nilai x = " + x);
        System.out.println("Nilai preIncrement = " + preIncrement);

        int postIncrement = x++;
        System.out.println("Setelah post-increment (x++), nilai x = " + x);
        System.out.println("Nilai postIncrement = " + postIncrement);

        System.out.println("\nContoh penggunaan dalam perulangan:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iterasi ke-" + i);
        }
    }
}

   
    

