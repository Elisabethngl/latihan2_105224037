import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan suhu dalam Celcius: ");
        double celcius = input.nextDouble();
      
        double fahrenheit = (9.0 / 5.0) * celcius + 32;
        double kelvin = celcius + 273.15;
        double reamur = (4.0 / 5.0) * celcius;

        System.out.println("\n--- Hasil Konversi Suhu ---");
        
        System.out.print("Fahrenheit: ");
        System.out.printf("%.2f\n", fahrenheit);
        
        System.out.print("Kelvin    : ");
        System.out.printf("%.2f\n", kelvin);
        
        System.out.print("Reamur    : ");
        System.out.printf("%.2f\n", reamur);

        input.close();
    }
}
