package model;

public class Prodi {

    // Pilihan khusus untuk filter: tidak membatasi prodi (kode kosong).
    public static final Prodi SEMUA = new Prodi("", "Semua Prodi");

    private final String kodeProdi, namaProdi;

    public Prodi(String kode, String nama) {
        this.kodeProdi = kode;
        this.namaProdi = nama;
    }

    public String getKodeProdi() { return kodeProdi; }
    public String getNamaProdi() { return namaProdi; }

    public boolean isSemua() {
        return kodeProdi.isEmpty();
    }

    @Override
    public String toString() {
        return isSemua() ? namaProdi : kodeProdi + " - " + namaProdi;
    }
}
