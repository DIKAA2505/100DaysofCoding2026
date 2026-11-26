import java.util.Scanner;
class Day86 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Masukkan jumlah elemen: ");
    int n = input.nextInt();
    int[] angka = new int[n];
    
    for (int i = 0; i < angka.length; i++) {
      System.out.print("Angka ke-" + i + ": ");
      angka[i] = input.nextInt();
    }
    
    System.out.print("\nMasukkan angka yang dicari: ");
    int cari = input.nextInt();
    boolean ditemukan = false;
    int posisi = -1;
    
    for (int i = 0; i < angka.length; i++) {
      if (angka[i] == cari) {
        ditemukan = true;
        posisi = i;
        break;
      }
    }
    
    if (ditemukan) {
      System.out.println("Angka " + cari + " ditemukan di indeks ke-" + posisi);
    } else {
      System.out.println("Angka " + cari + " tidak ditemukan");
    }
    
    input.close();
  }
}
