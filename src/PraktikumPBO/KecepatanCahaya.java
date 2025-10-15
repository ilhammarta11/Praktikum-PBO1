package PraktikumPBO;

public class KecepatanCahaya {
    public static void main(String[] args) {
        double jarakBulan = 384400; // km
        double jarakMatahari = 152.1e6; // km
        double kecepatanCahaya = 300000; // km/s

        double waktuKeBulan = jarakBulan / kecepatanCahaya;
        double waktuKeMatahari = jarakMatahari / kecepatanCahaya;

        System.out.println("Waktu tempuh cahaya ke Bulan = " + waktuKeBulan + " detik");
        System.out.println("Waktu tempuh cahaya ke Matahari = " + waktuKeMatahari + " detik");
    }
}

    

