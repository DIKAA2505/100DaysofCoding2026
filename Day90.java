import java.util.Scanner;
class Day90 {

    static void sapaPengguna(String nama){
        System.out.println("Halo " + nama + ", selamat belajar Java!");
    }

    static int hitungPerkalian(int angka1, int angka2){
        return angka1 * angka2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama kamu: ");
        String namaUser = input.nextLine();
        sapaPengguna(namaUser);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        int hasilKali = hitungPerkalian(a,b);
        System.out.println("Hasil perkalian = " + hasilKali);

        input.close();
    }
}
