package edu.transport;

public class Main {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Mobil A", 100);
        Motor motor1 = new Motor("Motor B", 100);

        double jarak = 120;

        System.out.println("Waktu tempuh " + mobil1.getNama() + " : " + mobil1.hitungWaktuTempuh(jarak) + " jam");
        System.out.println("Waktu tempuh " + motor1.getNama() + " : " + motor1.hitungWaktuTempuh(jarak) + " jam");
    }
}