import java.util.Scanner;
class Day93 {

    static void cetakBintang(int jumlah){
        for(int i = 0; i < jumlah; i++){
            System.out.print("*");
        }
        System.out.println();
    }

    static void cetakKalimat(String teks){
        System.out.println(teks);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah bintang: ");
        int n = input.nextInt();

        cetakKalimat("=== AWAL PROGRAM ===");
        cetakBintang(n);
        cetakKalimat("Ini adalah latihan method void untuk mencetak");
        cetakBintang(n);

        input.close();
    }
}
