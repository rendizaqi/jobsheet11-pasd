public class MahasiswaTugas {
    String nim;
    String nama;

    public MahasiswaTugas(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "NIM: " + nim + ", Nama: " + nama;
    }
}