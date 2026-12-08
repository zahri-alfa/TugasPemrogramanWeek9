import java.util.Scanner;

public class persegipanjang {

    // Method menghitung luas
    static double luas(double panjang, double lebar) {
        return panjang * lebar;
    }

    // Method menghitung keliling
    static double keliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double panjang, lebar;

        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        lebar = input.nextDouble();

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Luas persegi panjang: " + luas(panjang, lebar));
        System.out.println("Keliling persegi panjang: " + keliling(panjang, lebar));

        input.close();
    }
}