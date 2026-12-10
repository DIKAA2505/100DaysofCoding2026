import java.util.Scanner;

class HariKe100 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int N = input.nextInt();
        
        if (N < 100) {
            int sisa = 100 - N;
            System.out.println("TETAP SEMANGAT! TINGGAL " + sisa + " HARI LAGI.");
        } else if (N == 100) {
            System.out.println("SELAMATI KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING!");
            System.out.println("Seratus hari bukanlah akhir, tetapi permulaanmu sebagai programmer. Teruslah belajar, teruslah berkarya, dan jangan pernah berhenti membuat kode!");
        }
        
        input.close();
    }
}
