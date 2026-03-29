package edu.university.staff;

public class Main {
    public static void main(String[] args) {
        Pegawai[] daftarPegawai = new Pegawai[2];
        daftarPegawai[0] = new Dosen("Dr. Eka", 5000000, 10);
        daftarPegawai[1] = new StafAdministrasi("Fajar", 3000000, 5);

        for (Pegawai p : daftarPegawai) {
            System.out.println("Nama: " + p.getNama() + ", Gaji Total: " + p.hitungGaji());
        }
    }
}