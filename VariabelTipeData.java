import java.util.Scanner;

public class VariabelTipeData {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Bagian Konversi
        System.out.print("Masukkan angka");
        int nilai = input.nextInt();
        String grade;

        grade = (nilai >= 85 && nilai <= 100) ? "A" :
                (nilai >= 75 && nilai <= 84) ? "B" :
                (nilai >= 65 && nilai <= 74) ? "C" :
                (nilai >= 55 && nilai <= 64) ? "D" : "E";

        System.out.println("Grade: " + grade);    
        //Konversi nilai
        
        //Bagian aritmatika
        System.out.print ("Isikan bilangan 1: ");
        int bil1 = input.nextInt();
        System.out.print("Isikan bilangan 2: ");
        int bil2 = input.nextInt();
        //operator aritmatika

        int hasiljumlah = bil1 + bil2;
        int hasilpengurangan = bil1 - bil2;
        int hasilkali = bil1 * bil2;
        double hasilbagi = (double) bil1 / bil2;
        int hasilmodulus = bil1 % bil2;

        System.out.println("Hasil penjumlahan: " + hasiljumlah);
        System.out.println("Hasil pengurangan: " + hasilpengurangan);
        System.out.println("Hasil perkalian: " + hasilkali);
        System.out.println("Hasil pembagian: " + hasilbagi);
        System.out.println("Hasil modulus: " + hasilmodulus);

        input.close();
    }
}

