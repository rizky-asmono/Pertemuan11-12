import java.util.Locale;
import java.util.Scanner;

public class DesimalBiner {
    static int perbandingan = 0;

    // Base case: n == 0 mengembalikan "0"; jika n == 1 mengembalikan "1"
    static String keBiner(int n) {
        if (n == 0) {
            return "0";
        }
        if (n == 1) {
            return "1";
        }
        return keBiner(n / 2) + (n % 2);
    }

    // Pencarian linear pada riwayat desimal dengan penghitung perbandingan
    static int cariDesimal(int[] riwayat, int jumlah, int key) {
        perbandingan = 0;
        for (int i = 0; i < jumlah; i++) {
            perbandingan++;
            if (riwayat[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Masukkan jumlah bilangan desimal yang ingin dikonversi: ");
        int m = sc.nextInt();

        int[] daftarDesimal = new int[m];
        String[] daftarBiner = new String[m];

        for (int i = 0; i < m; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + " (>= 0): ");
            int n = sc.nextInt();
            while (n < 0) {
                System.out.print("Masukkan bilangan non-negatif (>= 0): ");
                n = sc.nextInt();
            }
            daftarDesimal[i] = n;
            daftarBiner[i] = keBiner(n);
            System.out.println("  " + n + " (desimal) -> " + daftarBiner[i] + " (biner)");
        }

        sc.nextLine(); // bersihkan sisa newline di buffer Scanner
        System.out.print("\nCari bilangan desimal di riwayat (atau ketik 'selesai'): ");
        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("selesai")) {
                break;
            }
            try {
                int key = Integer.parseInt(input);
                int idx = cariDesimal(daftarDesimal, m, key);
                if (idx != -1) {
                    System.out.println("Ditemukan di indeks " + idx
                            + ": " + key + " -> " + daftarBiner[idx]
                            + " (" + perbandingan + " perbandingan)");
                } else {
                    System.out.println(key + " tidak ada di riwayat"
                            + " (" + perbandingan + " perbandingan)");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka atau 'selesai'.");
            }
            System.out.print("Cari bilangan desimal di riwayat (atau ketik 'selesai'): ");
        }

        sc.close();
    }
}