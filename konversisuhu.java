import java.util.Scanner;

public class konversisuhu {

    // Method Celsius ke Fahrenheit
    static double fahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Method Celsius ke Kelvin
    static double kelvin(double celsius) {
        return celsius + 273.15;
    }

    // Method Celsius ke Reamur
    static double reamur(double celsius) {
        return celsius * 4 / 5;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;

        System.out.print("Masukkan suhu Celsius: ");
        celsius = input.nextDouble();

        System.out.println("\n=== HASIL KONVERSI SUHU ===");
        System.out.println("Fahrenheit : " + fahrenheit(celsius));
        System.out.println("Kelvin     : " + kelvin(celsius));
        System.out.println("Reamur     : " + reamur(celsius));

        input.close();
    }
}