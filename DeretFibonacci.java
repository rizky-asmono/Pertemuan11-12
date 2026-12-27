import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class DeretFibonacci {

    // Counter perbandingan untuk operasi pencarian/pengecekan pada memoization & linear search
    static int perbandinganMemo = 0;
    static int perbandinganCari = 0;

    // Method rekursif Fibonacci dengan memoization (wajib punya base case)
    static long fibMemo(int n, long[] memo) {
        // Base case 1: suku ke-0 dan ke-1
        if (n <= 1) {
            perbandinganMemo++;
            memo[n] = n;
            return memo[n];
        }

        // Base case 2: sudah pernah dihitung (cache hit)
        perbandinganMemo++;
        if (memo[n] != -1) {
            return memo[n];
        }

        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    // Method rekursif untuk mencetak n suku pertama deret Fibonacci
    static void cetakDeret(int idx, int n, long[] memo, boolean pertama) {
        // Base case: seluruh n suku sudah dicetak
        if (idx >= n) {
            return;
        }
        if (!pertama) {
            System.out.print(", ");
        }
        System.out.print(fibMemo(idx, memo));
        cetakDeret(idx + 1, n, memo, false);
    }

    // Method rekursif untuk mencari nilai kunci di dalam deret (menghitung jumlah perbandingan)
    static int cariNilaiRekursif(long[] deret, long key, int idx) {
        // Base case 1: mencapai akhir array (tidak ditemukan)
        if (idx >= deret.length) {
            return -1;
        }

        // Base case 2: nilai ditemukan
        perbandinganCari++;
        if (deret[idx] == key) {
            return idx;
        }

        return cariNilaiRekursif(deret, key, idx + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        System.out.print("Masukkan jumlah suku (n): ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("n harus lebih besar dari 0.");
            input.close();
            return;
        }

        long[] memo = new long[n];
        Arrays.fill(memo, -1);

        perbandinganMemo = 0;
        System.out.print("Deret Fibonacci (" + n + " suku): ");
        cetakDeret(0, n, memo, true);
        System.out.println();
        System.out.println("Total perbandingan (memoization): " + perbandinganMemo);

        System.out.print("Cari nilai dalam deret (atau -1 untuk lewati): ");
        long key = input.nextLong();

        if (key != -1) {
            perbandinganCari = 0;
            int posisi = cariNilaiRekursif(memo, key, 0);
            if (posisi != -1) {
                System.out.println("Nilai " + key + " ditemukan di indeks " + posisi
                        + " (" + perbandinganCari + " perbandingan)");
            } else {
                System.out.println("Nilai " + key + " tidak ditemukan ("
                        + perbandinganCari + " perbandingan)");
            }
        }

        input.close();
    }
}
