package PraktikumPBO;

public class KonversiSuhu {

    public static void main(String[] args) {
        double C = 10;
        double F = 15;

        double cToF = (C * 9/5) + 32;
        double fToC = (F - 32) * 5/9;
        double cToR = C * 4/5;
        double rToC = cToR * 5/4; // balik ke Celcius
        double fToR = (F - 32) * 4/9;
        double rToF = (cToR * 9/4) + 32;

        System.out.println("Celsius ke Fahrenheit: " + cToF);
        System.out.println("Fahrenheit ke Celsius: " + fToC);
        System.out.println("Celsius ke Reamur: " + cToR);
        System.out.println("Reamur ke Celsius: " + rToC);
        System.out.println("Fahrenheit ke Reamur: " + fToR);
        System.out.println("Reamur ke Fahrenheit: " + rToF);
    }
}
