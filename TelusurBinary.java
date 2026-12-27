public class TelusurBinary {
 
    static int binarySearch(int[] data, int key) {
        int kiri = 0, kanan = data.length - 1, langkah = 0;
        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            langkah++;
            System.out.printf("Langkah %d: kiri=%d kanan=%d tengah=%d"
                    + " data[tengah]=%d%n", langkah, kiri, kanan,
                    tengah, data[tengah]);
            if (data[tengah] == key) {
                return tengah;
            } else if (key < data[tengah]) {
                kanan = tengah - 1;
            } else {
                kiri = tengah + 1;
            }
        }
        return -1;
    }
 
    public static void main(String[] args) {
        // harga paket data (ribu rupiah), sudah terurut naik
        int[] harga = {10, 15, 22, 25, 30, 38, 45, 50, 60, 75, 90, 100};
 
        System.out.println("Cari 75:");
        System.out.println("Hasil: indeks " + binarySearch(harga, 75));
        System.out.println();
        System.out.println("Cari 40:");
        System.out.println("Hasil: indeks " + binarySearch(harga, 40));
    }
}
