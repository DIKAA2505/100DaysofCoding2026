import java.util.Scanner;
class Day92 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.print("Masukkan bilangan desimal: ");
    double angka = input.nextDouble();
    
    double naik = Math.ceil(angka);
    double turun = Math.floor(angka);
    long bulat = Math.round(angka);
    
    System.out.println("Math.ceil  : " + naik);
    System.out.println("Math.floor : " + turun);
    System.out.println("Math.round : " + bulat);
    
    input.close();
  }
}
