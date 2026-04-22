public class HandPhone {
    String jenis_hp;
    int tahun_pembuatan;

    // Perbaikan: Urutan public void dan penamaan parameter
    public void setDataHP(String jenis, int tahun) {
        jenis_hp = jenis;
        tahun_pembuatan = tahun;
    }

    // Perbaikan: Menambahkan isi method dan return value
    public String getJenisHP() {
        return jenis_hp;
    }

    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    public static void main(String[] args) {
        HandPhone hp = new HandPhone();
        
        // Perbaikan: Memberikan nilai string dan angka yang valid
        hp.setDataHP("Samsung S24", 2024);
        
        // Perbaikan: Mencetak hasil agar terlihat di terminal
        System.out.println("Jenis HP: " + hp.getJenisHP());
        System.out.println("Tahun Pembuatan: " + hp.getTahunPembuatan());
    }
}
