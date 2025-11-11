package com.mycompany.eternals_karate_class;

import java.util.ArrayList;
import java.util.List;

public class Eternals_Competition_Class {
    private List<String> peserta = new ArrayList<>();
    private String namaKelas = "ETERNALS COMPETITION CLASS";
    private String level = "Menengah ke atas";
    private String durasi = "Sepanjang musim kompetisi";

    public void tampilkanInfo() {
        System.out.println("=== " + namaKelas + " ===");
        System.out.println("Level: " + level);
        System.out.println("Durasi: " + durasi);
        System.out.println("Tujuan: Mempersiapkan atlet Karate untuk kompetisi daerah, nasional, dan internasional.");
        System.out.println("Fokus Latihan:");
        System.out.println("- Strategi pertandingan");
        System.out.println("- Taktik menyerang & bertahan");
        System.out.println("- Simulasi kejuaraan");
        System.out.println("- Evaluasi teknik & mental kompetisi");
        System.out.println();
    }

    // CREATE
    public void tambahPeserta(String nama) {
        peserta.add(nama);
        System.out.println("✅ Peserta '" + nama + "' berhasil ditambahkan.");
    }

    // READ
    public void tampilkanPeserta() {
        System.out.println("📋 Daftar Peserta Competition Class:");
        if (peserta.isEmpty()) {
            System.out.println("Belum ada peserta terdaftar.");
        } else {
            for (int i = 0; i < peserta.size(); i++) {
                System.out.println((i + 1) + ". " + peserta.get(i));
            }
        }
        System.out.println();
    }

    // UPDATE
    public void ubahPeserta(int index, String namaBaru) {
        if (index >= 0 && index < peserta.size()) {
            String namaLama = peserta.get(index);
            peserta.set(index, namaBaru);
            System.out.println("✏️ Peserta '" + namaLama + "' diubah menjadi '" + namaBaru + "'.");
        } else {
            System.out.println("❌ Index peserta tidak valid.");
        }
    }

    // DELETE
    public void hapusPeserta(int index) {
        if (index >= 0 && index < peserta.size()) {
            String nama = peserta.remove(index);
            System.out.println("🗑️ Peserta '" + nama + "' berhasil dihapus.");
        } else {
            System.out.println("❌ Index peserta tidak valid.");
        }
    }
}
