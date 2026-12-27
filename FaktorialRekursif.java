import java.util.Scanner;

public class FaktorialRekursif {

    // Rekursif menghitung nilai faktorial (base case: n <= 1)
    static long hitungFaktorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * hitungFaktorial(n - 1);
    }

    // Rekursif menyusun ekspresi perkalian "n x (n-1) x ... x 1" (base case: n <= 1)
    static String susunDeret(int n) {
        if (n <= 1) {
            return "1";
        }
        return n + " x " + susunDeret(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka faktorial = ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
            input.close();
            return;
        }

        long hasil = hitungFaktorial(n);
        String deret = susunDeret(n);

        System.out.println("Hasil faktorial adalah " + n + "! = " + deret + " = " + hasil);

        input.close();
    }
}
