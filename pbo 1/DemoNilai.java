public class DemoNilai {
    public static void main(String[] args) {
        String nim = "19200045";
        String nama = "Budi Hartono";
        double absen = 95.0;
        double tugas = 80.0;
        double uts = 75.0;
        double uas = 85.0;

        Nilai dataMahasiswa = new Nilai(nim, nama, absen, tugas, uts, uas);

        System.out.println("===== HASIL PERHITUNGAN NILAI =====");
        
        dataMahasiswa.CetakNilai();
        
        System.out.println("===================================");
    }
}