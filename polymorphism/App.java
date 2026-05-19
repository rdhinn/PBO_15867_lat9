package polymorphism;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        BangunDatar bd;
        Scanner inputan = new Scanner(System.in);
        
        // --- 1. PROSES PERSEGI PANJANG ---
        SegiEmpat persegiPanjang = new SegiEmpat();
        bd = persegiPanjang; 
        System.out.print("Masukkan Panjang: ");
        bd.panjang = inputan.nextDouble();
        
        System.out.print("Masukkan Lebar: ");
        bd.lebar = inputan.nextDouble();
        
        double luas = bd.luas();
        bd.cetakLuas("Persegi panjang", luas);
        System.out.println("----------------------------------------");
        
        // --- 2. PROSES SEGITIGA SIKU-SIKU ---
        Segitiga sikusiku = new Segitiga();
        bd = sikusiku; 
        
        System.out.print("Masukkan Panjang (Alas): ");
        bd.panjang = inputan.nextDouble();
        
        System.out.print("Masukkan Tinggi: ");
        bd.tinggi = inputan.nextDouble();
        
        double luas1 = bd.luas(bd.panjang, bd.tinggi);
        bd.cetakLuas("Segitiga siku-siku", luas1);
        System.out.println("----------------------------------------");
        
        // --- 3. PROSES PERSEGI (SISI x SISI) ---
        SegiEmpat persegi = new SegiEmpat();
        System.out.print("Masukkan Sisi: ");
        int sisi = inputan.nextInt();
        
        int luas2 = persegi.luas(sisi);
        persegi.cetakLuas("Persegi", luas2);
        System.out.println("----------------------------------------");

        // --- 4. PROSES LINGKARAN (KREASI BARU POIN C) ---
        Lingkaran bunder = new Lingkaran();
        bd = bunder; 
        
        System.out.print("Masukkan Jari-jari: ");
        double r = inputan.nextDouble();
        
        double luas3 = ((Lingkaran) bd).luas(r); 
        bd.cetakLuas("Lingkaran", luas3);
        System.out.println("========================================");
        
        inputan.close();
    }
}