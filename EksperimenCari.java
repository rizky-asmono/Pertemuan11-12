import java.util.Random;
 
public class EksperimenCari {
    static long banding;
 
    static int linear(int[] d, int key) {
        for (int i = 0; i < d.length; i++) {
            banding++;
            if (d[i] == key) return i;
        }
        return -1;
    }
 
    static int binary(int[] d, int key) {
        int kiri = 0, kanan = d.length - 1;
        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            banding++;
            if (d[tengah] == key) return tengah;
            if (key < d[tengah]) kanan = tengah - 1;
            else kiri = tengah + 1;
        }
        return -1;
    }
 
    public static void main(String[] args) {
        Random acak = new Random(2026);        // seed agar hasil sama
        int[] ukuran = {1_000, 100_000, 1_000_000};
        int jumlahCari = 1000;
 
        for (int n : ukuran) {
            int[] data = new int[n];
            for (int i = 0; i < n; i++) data[i] = i * 3;  // terurut
 
            int[] kunci = new int[jumlahCari];
            for (int i = 0; i < jumlahCari; i++) {
                kunci[i] = acak.nextInt(n) * 3;            // pasti ada
            }
 
            banding = 0;
            long t0 = System.nanoTime();
            for (int k : kunci) linear(data, k);
            long tLinear = System.nanoTime() - t0;
            long rataLinear = banding / jumlahCari;
 
            banding = 0;
            t0 = System.nanoTime();
            for (int k : kunci) binary(data, k);
            long tBinary = System.nanoTime() - t0;
            long rataBinary = banding / jumlahCari;
 
            System.out.printf("n = %,d%n", n);
            System.out.printf("  linear: rata-rata %,d banding, %,d us%n",
                    rataLinear, tLinear / 1000);
            System.out.printf("  binary: rata-rata %,d banding, %,d us%n",
                    rataBinary, tBinary / 1000);
        }
    }
}
