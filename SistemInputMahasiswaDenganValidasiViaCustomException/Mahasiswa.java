public class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;
    private int usia;

    public Mahasiswa(String nim, String nama, String jurusan, int usia) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.usia = usia;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public int getUsia() {
        return usia;
    }
}
