import java.util.Scanner;
class Day91 {

    static int hitungPenjumlahan(int x, int y){
        int hasil = x + y;
        return hasil;
    }

    static String cekKelulusan(int nilai){
        if(nilai >= 70){
            return "LULUS";
        }else{
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();
        int total = hitungPenjumlahan(a,b);
        System.out.println("Hasil penjumlahan : " + total);

        System.out.print("Masukkan nilai ujian : ");
        int nilaiUjian = input.nextInt();
        System.out.println("Status : " + cekKelulusan(nilaiUjian));

        input.close();
    }
}
