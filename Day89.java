import java.util.Scanner;
class Day89 {

  static int hitungLuasPersegiPanjang(int p, int l){
    int luas = p * l;
    return luas;
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Masukkan panjang: ");
    int panjang = input.nextInt();
    System.out.print("Masukkan lebar: ");
    int lebar = input.nextInt();

    int hasilLuas = hitungLuasPersegiPanjang(panjang, lebar);
    System.out.println("Luas persegi panjang = " + hasilLuas);

    input.close();
  }
}
