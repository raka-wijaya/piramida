package piramida;
import java.util.Scanner;

public class PiramidaTerbalik {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah baris: ");

        if(scanner.hasNextInt()) {
            int n = scanner.nextInt();
            if(n > 0) {
                for (int i = n; i >= 1; i--) {
                    for (int j = 1; j <= n - i; j++) {
                        System.out.print(" ");
                    }

                    for (int k = 1; k <= i; k++) {
                        System.out.print(k + " ");
                    }

                    System.out.println();
                }
            } else {
                System.out.println("Jumlah baris harus lebih besar dari 0.");
            }
        } else {
            System.out.println("Harap masukkan angka bilangan bulat.");
        }
        
        scanner.close();
    }
}
