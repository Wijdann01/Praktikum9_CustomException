import java.util.Scanner;
public class LatihanMultipleCatch {
    public static void main(String[] argrs) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan sebuah angka: ");
        String input = sc.nextLine();

        try {
            int angka = Integer.parseInt(input);
           
            int hasil = 100 / angka;

            int [] arr = new int[5];
            arr[angka] = 99;

            System.out.println("Hasil : " + hasil);

        } catch (NumberFormatException e) {
            System.out.println("Input bukan angka valid: (" + e.getMessage() + ")");
        } catch (ArithmeticException e) {
            System.out.println("Error aritmatika: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index array di luar batas: " + e.getMessage());
        } finally {
            System.out.println(">> Blok finally dijalankan. Scanner ditutup");
            sc.close();
        }
    }
}
