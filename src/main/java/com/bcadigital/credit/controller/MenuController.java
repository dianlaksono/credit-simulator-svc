package com.bcadigital.credit.controller;

import org.springframework.stereotype.Component;

@Component
public class MenuController {
    public void displayMainMenu() {
        System.out.println("\n=======================================");
        System.out.println("       CREDIT SIMULATOR APP            ");
        System.out.println("=======================================");
        System.out.println("Silakan pilih menu berikut:");
        System.out.println("1. Calculate new loan (Hitung Simulasi)");
        System.out.println("2. Load existing calculation from API");
        System.out.println("3. Load existing calculation from Hostory");
        System.out.println("4. Show all commands (Bantuan/Panduan)");
        System.out.println("5. Exit application (Keluar)");
        System.out.println("=======================================");
        System.out.print("Masukkan pilihan Anda (1-5): ");
    }

    public void displayCommands() {
        System.out.println("\n--- DAFTAR PERINTAH ---");
        System.out.println("1 : Memasukkan data kendaraan dan menghitung cicilan baru.");
        System.out.println("2 : Mengambil data simulasi default yang tersedia dari API eksternal.");
        System.out.println("3 : Mengambil data simulasi yang tersedia dari History perhitungan.");
        System.out.println("4 : Menampilkan penjelasan dari setiap menu.");
        System.out.println("5 : Menghentikan aplikasi.");
        System.out.println("-----------------------");
    }
}
