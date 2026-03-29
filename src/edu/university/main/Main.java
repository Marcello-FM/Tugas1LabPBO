package edu.university.main;

import edu.university.model.Mahasiswa;

public class Main {
    public static void main(String[] args) {
        Mahasiswa[] daftarMahasiswa = new Mahasiswa[3];
        daftarMahasiswa[0] = new Mahasiswa("101", "Andi", 3.8);
        daftarMahasiswa[1] = new Mahasiswa("102", "Budi", 3.2);
        daftarMahasiswa[2] = new Mahasiswa("103", "Citra", 2.4);

        for (Mahasiswa mhs : daftarMahasiswa) {
            System.out.println("NIM: " + mhs.getNim() + ", Nama: " + mhs.getNama() + ", IPK: " + mhs.getIpk() + " (" + mhs.getKategoriIPK() + ")");
        }
    }
}