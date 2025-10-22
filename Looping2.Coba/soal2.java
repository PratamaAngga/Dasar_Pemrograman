public class soal2 {
    public static void main(String[] args) {
        int j, i, k;
        char huruf = 'a';

        for(i=1; i <= 5; i++) {
            for(j=1; j<=5-i; j++) {
                System.out.print(" ");
            }

            for(k=1; k<= 2*i-1; k++) {
                System.out.print(huruf);
                huruf++;
            }

            System.out.println();
        }
    }
}