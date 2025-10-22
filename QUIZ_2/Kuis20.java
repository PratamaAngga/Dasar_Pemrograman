import java.util.Scanner;
public class Kuis20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String categories[] = {"In stock", "Damaged stock", "Out-of-stock"};
        String books[] = {"Database", "Mathematics", "Algorithm"};
        int bookStock[][] = new int[books.length][categories.length];
        int borrowable = 0;
        int totalBorrowable = 0;
        int maxBorrowable = 0;
        int minBorrowable = Integer.MAX_VALUE;
        String bookWithMaxBorrowable = "";
        String bookWithMinBorrowable = "";
        System.out.println("Enter stock details for each book:");
        for (int i = 0; i < books.length; i++) {
            System.out.println("Book: " + books[i]);
            for (int j = 0; j < categories.length; j++) {
                System.out.print("Enter " + categories[j] + ": ");
                bookStock[i][j] = sc.nextInt();
            };
            borrowable = bookStock[i][0] - (bookStock[i][1] + bookStock[i][2]);
            if (borrowable < 0) {
                borrowable = 0;
            };
            totalBorrowable += borrowable;
            if (borrowable > maxBorrowable) {
                maxBorrowable = borrowable;
                bookWithMaxBorrowable = books[i];
            }
            if (borrowable < minBorrowable) {
                minBorrowable = borrowable;
                bookWithMinBorrowable = books[i];
            }
        };
        System.out.println("Library Stock:");
        System.out.println("---------------------------------------------------");
        System.out.print("Books\t\t");
        for (int i = 0; i < categories.length; i++) {
            System.out.print(categories[i] + "\t");
        };
        System.out.println("Borrowable");
        System.out.println("\n---------------------------------------------------");
        for (int i = 0; i < bookStock.length; i++) {
            System.out.print(books[i] + "\t");
            for (int j = 0; j < bookStock[i].length; j++) {
                System.out.print(bookStock[i][j] + "\t\t");
            };
            borrowable = bookStock[i][0] - (bookStock[i][1] + bookStock[i][2]);
            if (borrowable < 0) {
                borrowable = 0;
            };
            System.out.println(borrowable);
            System.out.println();
        };
        System.out.println("Total stock of books that can still be borrowed: "+totalBorrowable);
        System.out.println("Book with the largest number of books that can be borrowed: " + bookWithMaxBorrowable + " (" + maxBorrowable + ")");
        System.out.println("Book with the smallest number of books that can be borrowed: " + bookWithMinBorrowable + " (" + minBorrowable + ")");
    }
}