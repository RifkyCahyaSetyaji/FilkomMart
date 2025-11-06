
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int jumlah =0;
        int harga =0;
        int diskon =0;
        int totalHarga =0;
        double totalDiskon =0;
        double hargaBayar =0;
        String jenis = "";
        String[][] kereta = {
            {"Ekonomi", "50000", "2", "Tidak Ada", "Tidak Ada"},
            {"Bisnis", "100000", "5", "Ada", "Tidak Ada"},
            {"Eksekutif", "200000", "7", "Ada", "Tidak Ada"},
            {"Pariwisata", "300000", "10", "Ada", "Ada"}
        };
        while (true) {
            System.out.println("------ SELAMAT DATANG DI MENU TIKET KERETA API ------");
            System.out.println("1. Melihat Daftar Kereta Api");
            System.out.println("2. Melihat Daftar Kereta Api yang ada AC");
            System.out.println("3. Melihat Daftar Kereta Api yang ada Colokan");
            System.out.println("0. Memesan Tiket Kereta Api");
            System.out.println("5. Melihat Pesanan Tiket");
            System.out.println("6. Keluar");
            System.out.print("Masukkan nilai : ");
            int n = scanner.nextInt();
            switch (n) {
                case 1:
                    System.out.println(" --------DAFTAR KERETA API-------- ");
                    for (int i = 0; i < 68; i++) {
                        System.out.println("-");
                    }
                        for (int i = 0; i < 68; i++) {
                            System.out.printf("| %-15s | %-10s | %-6s | %-10s | %-10s |%n", kereta[i][0], kereta[i][1], kereta[i][2] + "%", kereta[i][3], kereta[i][4]);
                        }
                            for (int i = 0; i < 68; i++) {
                                System.out.println("-");
                            }
                break;
                case 2:
                    System.out.println(" --------DAFTAR KERETA API YANG ADA AC-------- ");
                    for (int i = 0; i < 68; i++) {
                        System.out.println("-");
                        if (kereta[i][3] == "ada"){
                            System.out.printf("| %-15s | %-10s | %-6s | %-10s | %-10s |%n", kereta[i][0], kereta[i][1], kereta[i][2] + "%", kereta[i][3], kereta[i][4]);
                        }
                            for (int j = 0; j < 68; j++) {
                                System.out.println("-");
                            }
                    }
                break;
                case 3:
                    System.out.println(" --------DAFTAR KERETA API YANG ADA COLOKAN--------");
                    for (int i = 0; i < 68; i++) {
                        System.out.println("-");
                        if (kereta [i][4] == "ada"){
                            System.out.printf("| %-15s | %-10s | %-6s | %-10s | %-10s |%n", kereta[i][0], kereta[i][1], kereta[i][2] + "%", kereta[i][3], kereta[i][4]);
                        }
                            for (int j = 0; j < 68; j++) {
                                System.out.println("-");
                            }
                    }
                break;
                case 4:
                    System.out.println(" --------MEMESAN TIKET KERETA API--------");
                    System.out.print("Masukkan Jenis Kereta (Ekonomi/Bisnis/Eksekutif/Pariwisata): ");
                        jenis = scanner.next();
                    System.out.print("Masukkan Jumlah Tiket: ");
                    jumlah = scanner.nextInt();

                    for (int i = 0; i < 4; i++) {
                        if (kereta[i][0].equalsIgnoreCase(jenis)) {
                            jenis = kereta[i][0];
                        } else {
                            System.out.println("Jenis kereta tidak ditemukan.");
                    
                    harga =  Integer.parseInt(kereta[i][1]);
                    diskon =  Integer.parseInt(kereta[i][2]);
                    totalHarga = harga * jumlah;
                    totalDiskon = (diskon / 100) * totalHarga;
                    hargaBayar = totalHarga - totalDiskon;}
                    }

                    System.out.println("Total Harga: " + totalHarga);
                    System.out.println("Total Diskon: " + totalDiskon);
                    System.out.println("Harga yang harus dibayar: " + hargaBayar);
                    System.out.println("Tiket berhasil dipesan!");
                break;
                case 5: 
                    System.out.println(" --------PESANAN TIKET KERETA API--------");
                    System.out.println("Jenis Kereta: " + jenis);
                    System.out.println("Jumlah Tiket: " + jumlah);
                break;
                default:
                    System.out.println("Terima kasih telah menggunakan layanan kami.");
                break;
            }
        }
    }
}
