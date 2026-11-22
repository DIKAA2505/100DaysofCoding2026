import java.util.Scanner;

class Day82 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int L = input.nextInt();
        int R = input.nextInt();
        
        int hitung = 0;
        for (int i = L; i <= R; i++) {
            if (i % 2 == 0) {
                hitung++;
            }
        }
        
        System.out.println(hitung);
        input.close();
    }
}
