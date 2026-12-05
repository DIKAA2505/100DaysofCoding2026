import java.util.Scanner;
class Day95 {

    static double tambah(double a, double b){
        return a + b;
    }
    static double kurang(double a, double b){
        return a - b;
    }
    static double kali(double a, double b){
        return a * b;
    }
    static double bagi(double a, double b){
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();
        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        System.out.println("Hasil Penjumlahan: " + tambah(angka1, angka2));
        System.out.println("Hasil Pengurangan: " + kurang(angka1, angka2));
        System.out.println("Hasil Perkalian: " + kali(angka1, angka2));
        System.out.println("Hasil Pembagian: " + bagi(angka1, angka2));

        input.close();
    }
}
