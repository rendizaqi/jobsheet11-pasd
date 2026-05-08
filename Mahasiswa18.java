public class Mahasiswa18 {
    String nim, nama, kelas;
    double ipk;

    public Mahasiswa18() {
    }

    public Mahasiswa18(String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk;
    }

    public void tampilInformasi() {
        System.out.print(nama + "\t\t" + nim + "\t\t" + kelas + "\t\t" + ipk + "\n");
    }
}