// 20_PRATAMA ANGGA SAPUTRA
import java.util.Scanner;
public class QUIZ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double gajiPokok, besarPajak = 0.15, totalIuranBPJS, totalPajak, gajiBersih;
        int jumlahKeluarga, iuranAsliBPJS = 100000;

        System.out.println();
        System.out.println("How much your basic salary : ");
        gajiPokok = sc.nextDouble();
        System.out.println("How many members of your family are BPJS participants : ");
        jumlahKeluarga = sc.nextInt();
        System.out.println();

        totalIuranBPJS = iuranAsliBPJS * jumlahKeluarga;
        totalPajak = gajiPokok * besarPajak;
        gajiBersih = gajiPokok - totalIuranBPJS - totalPajak;

        System.out.println();
        System.out.println("Your net salary is : " + gajiBersih);
        System.out.println();

    }
}