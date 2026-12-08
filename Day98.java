import java.util.Scanner;
class Day98 {

    static int tambah(int a, int b){
        return a + b;
    }

    static double tambah(double a, double b){
        return a + b;
    }

    static int tambah(int a, int b, int c){
        return a + b + c;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("tambah(5, 3)       = " + tambah(5, 3));
        System.out.println("tambah(2.5, 3.5)   = " + tambah(2.5, 3.5));
        System.out.println("tambah(1, 2, 3)    = " + tambah(1, 2, 3));

        input.close();
    }
}
