import java.util.Scanner;
public class soal1A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j, i, nomor;

        System.out.print("Input a number: ");
        nomor = sc.nextInt();

        for(i=nomor; i >= 1; i--) {
            for(j=1; j<= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}