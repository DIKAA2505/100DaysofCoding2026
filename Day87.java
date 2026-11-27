import java.util.Scanner;
class Day87 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Masukkan jumlah elemen: ");
    int n = input.nextInt();
    int[] angka = new int[n];
    
    // Mengisi array
    for (int i = 0; i < angka.length; i++) {
      System.out.print("Angka ke-" + i + ": ");
      angka[i] = input.nextInt();
    }
    
    // Menampilkan sebelum diubah
    System.out.print("\nSebelum diubah: ");
    for (int nilai : angka) {
      System.out.print(nilai + " ");
    }
    
    // Mengubah setiap elemen: dikalikan 2
    for (int i = 0; i < angka.length; i++) {
      angka[i] = angka[i] * 2;
    }
    
    // Menampilkan setelah diubah
    System.out.print("\nSetelah dikalikan 2: ");
    for (int nilai : angka) {
      System.out.print(nilai + " ");
    }
    
    input.close();
  }
}
