import java.util.Scanner;
public class soal1B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j, i, k, nomor;

        System.out.print("Input a number: ");
        nomor = sc.nextInt();

        for(i=1; i <= nomor; i++) {
            for(j=1; j<= nomor - i; j++) {
                System.out.print(" ");
            }

            for(k=1; k<= i; k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}