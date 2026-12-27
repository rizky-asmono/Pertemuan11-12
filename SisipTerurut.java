import java.util.Arrays;
 
public class SisipTerurut {
 
    static int[] sisip(int[] data, int nilaiBaru) {
        int pos = Arrays.binarySearch(data, nilaiBaru);
        if (pos < 0) {
            pos = -pos - 1;                  // ubah ke titik sisip
        }
        int[] hasil = new int[data.length + 1];
        for (int i = 0; i < pos; i++) {
            hasil[i] = data[i];
        }
        hasil[pos] = nilaiBaru;
        for (int i = pos; i < data.length; i++) {
            hasil[i + 1] = data[i];
        }
        return hasil;
    }
 
    public static void main(String[] args) {
        int[] antrean = {58, 12, 91, 37, 74, 25};   // nomor antrean acak
        Arrays.sort(antrean);
        System.out.println("Terurut : " + Arrays.toString(antrean));
 
        System.out.println("cari 74 : " + Arrays.binarySearch(antrean, 74));
        System.out.println("cari 40 : " + Arrays.binarySearch(antrean, 40));
        System.out.println("cari 99 : " + Arrays.binarySearch(antrean, 99));
 
        antrean = sisip(antrean, 40);
        System.out.println("Sisip 40: " + Arrays.toString(antrean));
    }
}
