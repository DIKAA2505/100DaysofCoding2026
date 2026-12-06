import java.util.Scanner;
class Day96 {

    static double tambah(double a, double b) {
        return a + b;
    }

    static double kurang(double a, double b) {
        return a - b;
    }

    static double kali(double a, double b) {
        return a * b;
    }

    static double bagi(double a, double b) {
        if (b == 0) {
            System.out.println("Tidak bisa dibagi nol!");
            return 0;
        }
        return a / b;
    }

    static void tampilkanHasil(double tambah, double kurang, double kali, double bagi) {
        System.out.println("Hasil Penjumlahan : " + tambah);
        System.out.println("Hasil Pengurangan : " + kurang);
        System.out.println("Hasil Perkalian   : " + kali);
        System.out.println("Hasil Pembagian   : " + bagi);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama : ");
        double angka1 = input.nextDouble();
        System.out.print("Masukkan angka kedua   : ");
        double angka2 = input.nextDouble();

        double hasilTambah = tambah(angka1, angka2);
        double hasilKurang = kurang(angka1, angka2);
        double hasilKali = kali(angka1, angka2);
        double hasilBagi = bagi(angka1, angka2);

        tampilkanHasil(hasilTambah, hasilKurang, hasilKali, hasilBagi);

        input.close();
    }
}
