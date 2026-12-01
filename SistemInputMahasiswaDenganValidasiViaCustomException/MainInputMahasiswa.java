import java.util.Scanner;
public class MainInputMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Boolean dataValid = false;
        Mahasiswa mhs = null;

        while(!dataValid) {
            System.out.println("Sistem Input Data Mahasiswa");
            try{
                System.out.print("Masukkan Nim (10 DIGIT ANGKA) : ");
                String nim = sc.nextLine();

                System.out.print("Masukkan Nama : ");
                String nama = sc.nextLine();

                System.out.print("Masukkan Jurusan (SI/TI/SK/MI/KA) : ");
                String jurusan = sc.nextLine().toUpperCase();

                System.out.print("Masukkan Usia : ");
                int usia = Integer.parseInt(sc.nextLine().trim());

            
                mhs = new Mahasiswa(nim, nama, jurusan, usia);
                ValidatorMahasiswa.validasi(mhs);

                dataValid = true;
            } catch (NimFormatException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (UsiaTidakValidException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (JurusanNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("---------------------------------");
        System.out.println("Data Mahasiswa Berhasil Disimpan!");
        System.out.println("NIM: " + mhs.getNim());
        System.out.println("Nama: " + mhs.getNama());
        System.out.println("Jurusan: " + mhs.getJurusan());
        System.out.println("Usia: " + mhs.getUsia());
        System.out.println("---------------------------------");

        sc.close();
    }
}
