import java.util.ArrayList;
public class ValidatorMahasiswa {
    public static void validasi(Mahasiswa mhs)
            throws NimFormatException, UsiaTidakValidException, JurusanNotFoundException {
        // Validasi NIM
        String nim = mhs.getNim();
        if (nim == null || nim.length() != 10){
            throw new NimFormatException("NIM harus terdiri dari 10 karakter.");
        }
        // Validasi Usia
        if (mhs.getUsia() < 17 || mhs.getUsia() > 30) {
            throw new UsiaTidakValidException("Usia harus antara 17 hingga 30 tahun.");
        }
        // Validasi Jurusan
        ArrayList<String> jurusanValid = new ArrayList<>();
        jurusanValid.add("SI");
        jurusanValid.add("TI");
        jurusanValid.add("SK");
        jurusanValid.add("MI");
        jurusanValid.add("KA");

        if(!jurusanValid.contains(mhs.getJurusan())){
            throw new JurusanNotFoundException("Jurusan Tidak Valid.");
        }
    }
}
