import java.util.Scanner;

public class DeretRekursif {
    static int perbandinganCari = 0;

    // Base case: n <= 0 mengembalikan 0
    static int jumlahDeret(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + jumlahDeret(n - 1);
    }

    // Mencetak ekspresi deret: 5 + 4 + 3 + 2 + 1
    static void cetakDeret(int n) {
        if (n <= 1) {
            System.out.print(n);
            return;
        }
        System.out.print(n + " + ");
        cetakDeret(n - 1);
    }

    // Pencarian rekursif pada deret 1..n dengan pencatatan jumlah perbandingan
    static int cariRekursif(int n, int target) {
        if (n < 1) {
            return -1; // base case: tidak ditemukan
        }
        perbandinganCari++;
        if (n == target) {
            return n;  // base case: ditemukan
        }
        return cariRekursif(n - 1, target);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan deret angka = ");
        int n = input.nextInt();

        if (n < 1) {
            System.out.println("Masukkan bilangan bulat positif (>= 1).");
            input.close();
            return;
        }

        int hasil = jumlahDeret(n);
        System.out.print("Hasil penjumlahan deret angka = ");
        cetakDeret(n);
        System.out.println(" = " + hasil);

        System.out.print("Cari angka dalam deret 1.." + n + " = ");
        int target = input.nextInt();
        perbandinganCari = 0;
        int ditemukan = cariRekursif(n, target);

        if (ditemukan != -1) {
            System.out.println("Angka " + ditemukan + " ditemukan (" + perbandinganCari + " perbandingan).");
        } else {
            System.out.println("Angka " + target + " tidak ditemukan (" + perbandinganCari + " perbandingan).");
        }

        input.close();
    }
}