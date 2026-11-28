import java.util.Scanner;
class Day88 {

  static void tampilkanPesan(String pesan){
    System.out.println(pesan);
  }

  static void hitungLuasPersegiPanjang(int p, int l){
    int luas = p * l;
    System.out.println("Luas persegi panjang = " + luas);
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    tampilkanPesan("=== Program Hitung Luas ===");

    System.out.print("Masukkan panjang: ");
    int panjang = input.nextInt();
    System.out.print("Masukkan lebar: ");
    int lebar = input.nextInt();

    hitungLuasPersegiPanjang(panjang, lebar);

    input.close();
  }
}
