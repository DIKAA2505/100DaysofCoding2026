import java.util.Scanner;
class Day97 {

    static double hitungLuas(double alas, double tinggi){
        return 0.5 * alas * tinggi;
    }

    static double hitungKeliling(double sisi){
        return 4 * sisi;
    }

    static void tampilkanHasil(String namaBangun, double luas, double keliling){
        System.out.println("\n=== Hasil Perhitungan " + namaBangun + " ===");
        System.out.println("Luas    : " + luas);
        System.out.println("Keliling: " + keliling);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== MENU HITUNG BANGUN DATAR ===");
        System.out.print("Masukkan alas segitiga: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        double luasSegitiga = hitungLuas(alas, tinggi);

        System.out.print("Masukkan sisi persegi: ");
        double sisi = input.nextDouble();

        double kelilingPersegi = hitungKeliling(sisi);

        tampilkanHasil("Segitiga", luasSegitiga, 0);
        tampilkanHasil("Persegi", 0, kelilingPersegi);

        input.close();
    }
}
