import java.util.Scanner;
class Day85 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Masukkan jumlah elemen: ");
    int n = input.nextInt();
    int[] angka = new int[n];
    
    for (int i = 0; i < angka.length; i++) {
      System.out.print("Angka ke-" + i + ": ");
      angka[i] = input.nextInt();
    }
    
    int min = angka[0];
    for (int i = 1; i < angka.length; i++) {
      if (angka[i] < min) {
        min = angka[i];
      }
    }
    
    System.out.println("Nilai terkecil = " + min);
    input.close();
  }
}
