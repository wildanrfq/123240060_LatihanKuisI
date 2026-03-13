/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author wildanrfq
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
    static ArrayList<PesananKopi> daftarPesanan = new ArrayList<>();
    static int jumlahPelanggan = 0;
    static Scanner sc = new Scanner(System.in); // untuk input
    
    public static void main(String[] args) {
        int pil = 0;
        while (pil != 2) {
            System.out.println("=== SISTEM KASIR KEDAI KOPI - KopiKita ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            pil = sc.nextInt();
            sc.nextLine();
            
            if (pil == 1) tambahPesanan();
            
        }
        tampilkanRekap();
        sc.close();
    }
    
    static void tambahPesanan() {
        System.out.println("\n--- Data Pelanggan ---");
        
        System.out.print("Nama\t\t: ");
        String nama = sc.nextLine();
        System.out.print("Nomor Meja\t: ");
        String nomorMejaRaw = sc.nextLine();
        
        if (!nomorMejaRaw.matches("\\d+")) { // regex untuk validasi nomor meja adalah angka
            System.out.println("[ ERROR ] Nomor meja hanya boleh berupa angka!\n");
            return;
        }
        
        int nomorMeja = Integer.parseInt(nomorMejaRaw);
        
        System.out.println("\n--- Data Pesanan ---");
        
        System.out.print("Harga Dasar\t: ");
        double hargaDasar = sc.nextDouble();
       
        if (hargaDasar <= 0) {
            System.out.println("[ ERROR ] Harga dasar harus lebih dari 0!\n");
            return;
        }
        
        System.out.print("Jenis Kopi (1. Reguler / 2. Spesial): ");
        int jenisKopi = sc.nextInt();
        
        // proses pesanan
        try {
            PesananKopi pesanan;
            
            switch (jenisKopi) {
                case 1 -> pesanan = new KopiReguler(hargaDasar);
                case 2 -> pesanan = new KopiSpesial(hargaDasar);
                default -> {
                    System.out.println("[ ERROR ] Jenis kopi tidak valid!\n");
                    return;
                }
            }
            
            daftarPelanggan.add(new Pelanggan(String.format("C%03d", jumlahPelanggan++), nama, nomorMeja));
            daftarPesanan.add(pesanan);
            System.out.println("\n[ OK ] Pesanan berhasil ditambahkan!\n");
        } catch (DataPesananTidakValidException e) {
            System.out.println("[ ERROR ] " + e.getMessage());
        }
    }
    
    static void tampilkanRekap() {
        System.out.println("========== REKAP PESANAN ==========\n");
        
        if (jumlahPelanggan > 0) {
            for (int i = 0; i < daftarPelanggan.size(); i++) {
                Pelanggan pelanggan = daftarPelanggan.get(i);
                PesananKopi pesanan = daftarPesanan.get(i);

                System.out.println("Pelanggan\t: " + pelanggan.getNama());
                System.out.println("Pesanan\t\t: " + pesanan.getNamaKopi());
                // format harga menjadi Rp. 15,000
                System.out.printf("Total Harga\t: Rp. %,.0f%n", pesanan.hitungTotalHarga());
                if (pesanan instanceof Refill) {
                    System.out.print("Refill\t\t: ");
                    ((Refill) pesanan).cetakInfoRefill();
                } else {
                    System.out.println("Refill\t\t: -");
                }
                System.out.println("----------");
            }
        } else {
            System.out.println("Belum ada pelanggan yang terrekap.\n");
        }
        
        System.out.println("===================================");
    }
}