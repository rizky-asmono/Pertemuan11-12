import java.util.Arrays;

public class SemuaKemunculan {

    static int hitungKemunculan(int[] data, int key) {
        int jumlah = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == key) {
                System.out.print(i + " ");
                jumlah++;
            }
        }
        System.out.println();
        return jumlah;
    }

    static int cariTerakhir(int[] data, int key) {
        for (int i = data.length - 1; i >= 0; i--) {
            if (data[i] == key) {
                return i;
            }
        }
        return -1;
    }

    static int[] cariRentang(int[] data, int min, int max) {
        int jumlah = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] >= min && data[i] <= max) {
                jumlah++;
            }
        }

        int[] indeks = new int[jumlah];
        int idx = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] >= min && data[i] <= max) {
                indeks[idx++] = i;
            }
        }
        return indeks;
    }

    public static void main(String[] args) {
        // suhu harian (derajat Celcius) selama 2 minggu
        int[] suhu = {27, 29, 31, 29, 28, 30, 29, 32, 31, 29, 27, 28, 30, 29};

        System.out.print("Suhu 29 muncul di indeks: ");
        int n = hitungKemunculan(suhu, 29);
        System.out.println("Jumlah hari bersuhu 29: " + n);
        System.out.println("Terakhir bersuhu 31 pada indeks: "
                + cariTerakhir(suhu, 31));
        System.out.println("Hari bersuhu 35: " + cariTerakhir(suhu, 35));

        int[] rentang = cariRentang(suhu, 29, 31);
        System.out.println("Indeks suhu 29-31 (inklusif): " + Arrays.toString(rentang));
    }
}