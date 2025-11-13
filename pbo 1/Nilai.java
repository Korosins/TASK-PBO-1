public class Nilai {
    public String NIM;
    public String Nama;
    public double nilaiAbsen;
    public double nilaiTugas;
    public double nilaiUTS;
    public double nilaiUAS;

    public Nilai(String nim, String nama, double absen, double tugas, double uts, double uas) {
        this.NIM = nim;
        this.Nama = nama;
        this.nilaiAbsen = absen;
        this.nilaiTugas = tugas;
        this.nilaiUTS = uts;
        this.nilaiUAS = uas;
    }

    public double hitungNilaiAkhir() {
        double absen = nilaiAbsen * 0.10;
        double tugas = nilaiTugas * 0.20;
        double uts = nilaiUTS * 0.30;
        double uas = nilaiUAS * 0.40;
        
        return absen + tugas + uts + uas;
    }

    public void CetakNilai() {
        double nilaiAkhir = hitungNilaiAkhir();
        
        System.out.println("NIM            : " + NIM);
        System.out.println("Nama           : " + Nama);
        System.out.println("Nilai Absen[10%] : " + String.format("%.2f", nilaiAbsen));
        System.out.println("Nilai Tugas[20%] : " + String.format("%.2f", nilaiTugas));
        System.out.println("Nilai UTS[30%]   : " + String.format("%.2f", nilaiUTS));
        System.out.println("Nilai UAS[40%]   : " + String.format("%.2f", nilaiUAS));
        System.out.println("------------------------------");
        System.out.println("Nilai Akhir    : " + String.format("%.2f", nilaiAkhir));
    }
}