import java.util.Scanner;
public class LatihanCustomException{
    public static void verifikasiPemilih(int usia) {
        if (usia < 17) {
            throw new InvalidAgeException( 
                "Usia " + usia + " Belum cukup. Minimal 17 tahun untuk memilih."
            );
        }
        System.out.println("Pemilih dengan usia " + usia + " diperbolehkan memilih");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan usia Anda: ");

        try {
            int usia = Integer.parseInt(sc.nextLine());
            verifikasiPemilih(usia);
        }catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
        }catch (InvalidAgeException e) {
            System.out.println("Gagal Verifikasi: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
