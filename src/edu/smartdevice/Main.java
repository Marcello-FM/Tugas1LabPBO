package edu.smartdevice;

public class Main {
    public static void main(String[] args) {
        SmartWatch sw = new SmartWatch();

        sw.chargeBattery(45);
        sw.connectWifi("Jaringan_Rumah");

        System.out.println("Battery Level: " + sw.getBatteryLevel() + "%");
        System.out.println("Is Connected: " + sw.isConnected());
        System.out.println("SSID: " + sw.getSsid());
    }
}