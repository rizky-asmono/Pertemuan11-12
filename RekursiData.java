public class RekursiData {
 
    static int hitungVokal(String s) {
        if (s.isEmpty()) {
            return 0;
        }
        char c = Character.toLowerCase(s.charAt(0));
        int nilai = ("aiueo".indexOf(c) >= 0) ? 1 : 0;
        return nilai + hitungVokal(s.substring(1));
    }
 static int hitungHuruf(String s, char c) {
    if (s.isEmpty()) {
        return 0; // base case: string kosong
    }
    int nilai = (s.charAt(0) == c) ? 1 : 0;
    return nilai + hitungHuruf(s.substring(1), c);
}
    static int maks(int[] arr, int n) {     // maksimum n elemen pertama
        if (n == 1) {
            return arr[0];
        }
        int maksSisa = maks(arr, n - 1);
        return (arr[n - 1] > maksSisa) ? arr[n - 1] : maksSisa;
    }

    
 
    public static void main(String[] args) {
        String kota = "Banyuwangi";
        char huruf = 'a' ;
        System.out.println("Vokal pada \"" + kota + "\": "
                + hitungHuruf(kota, huruf));
 
        
                
        int[] skor = {67, 92, 85, 74, 99, 81};
        System.out.println("Skor tertinggi: " + maks(skor, skor.length));
    }
}
