import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            // --- Data Menu ---
            Menu[] menu = {
                new Menu("Nasi Goreng", 25000, "Makanan"),
                new Menu("Ayam Bakar", 30000, "Makanan"),
                new Menu("Sate Ayam", 28000, "Makanan"),
                new Menu("Mie Goreng", 22000, "Makanan"),
                new Menu("Es Teh", 8000, "Minuman"),
                new Menu("Jus Jeruk", 12000, "Minuman"),
                new Menu("Kopi Hitam", 10000, "Minuman"),
                new Menu("Air Mineral", 6000, "Minuman")
            };

            // --- Tampilkan Menu ---
            System.out.println("===== MENU RESTORAN =====");
            System.out.println(">> Makanan:");
            System.out.println("1. " + menu[0].nama + " - Rp " + menu[0].harga);
            System.out.println("2. " + menu[1].nama + " - Rp " + menu[1].harga);
            System.out.println("3. " + menu[2].nama + " - Rp " + menu[2].harga);
            System.out.println("4. " + menu[3].nama + " - Rp " + menu[3].harga);
            System.out.println("\n>> Minuman:");
            System.out.println("5. " + menu[4].nama + " - Rp " + menu[4].harga);
            System.out.println("6. " + menu[5].nama + " - Rp " + menu[5].harga);
            System.out.println("7. " + menu[6].nama + " - Rp " + menu[6].harga);
            System.out.println("8. " + menu[7].nama + " - Rp " + menu[7].harga);
            System.out.println("==========================");

            // --- Input Pesanan ---
            System.out.println("\nMasukkan pesanan Anda (maksimal 4 menu):");
            System.out.println("Format: Nama Menu = Jumlah");
            System.out.println("Contoh: Nasi Goreng = 2");
            System.out.println("(Kosongkan Apabila tidak ingin memesan)");
            
            System.out.print("Pesanan 1: ");
            String input1 = input.nextLine();
            String pesanan1 = "";
            int jumlah1 = 0;
            if (!input1.trim().isEmpty()) {
                String[] parts1 = input1.split("=");
                if (parts1.length == 2) {
                    pesanan1 = parts1[0].trim();
                    try {
                        jumlah1 = Integer.parseInt(parts1[1].trim());
                        if (!isValidPesanan(menu, pesanan1)) {
                            System.out.println("Pesanan tidak valid! Diabaikan.");
                            pesanan1 = "";
                            jumlah1 = 0;
                        } else if (jumlah1 <= 0) {
                            System.out.println("Jumlah harus lebih dari 0! Diabaikan.");
                            pesanan1 = "";
                            jumlah1 = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Format input salah! Diabaikan.");
                        pesanan1 = "";
                        jumlah1 = 0;
                    }
                } else {
                    System.out.println("Format input salah! Gunakan: Nama Menu = Jumlah");
                }
            }

            System.out.print("Pesanan 2: ");
            String input2 = input.nextLine();
            String pesanan2 = "";
            int jumlah2 = 0;
            if (!input2.trim().isEmpty()) {
                String[] parts2 = input2.split("=");
                if (parts2.length == 2) {
                    pesanan2 = parts2[0].trim();
                    try {
                        jumlah2 = Integer.parseInt(parts2[1].trim());
                        if (!isValidPesanan(menu, pesanan2)) {
                            System.out.println("Pesanan tidak valid! Diabaikan.");
                            pesanan2 = "";
                            jumlah2 = 0;
                        } else if (jumlah2 <= 0) {
                            System.out.println("Jumlah harus lebih dari 0! Diabaikan.");
                            pesanan2 = "";
                            jumlah2 = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Format input salah! Diabaikan.");
                        pesanan2 = "";
                        jumlah2 = 0;
                    }
                } else {
                    System.out.println("Format input salah! Gunakan: Nama Menu = Jumlah");
                }
            }

            System.out.print("Pesanan 3: ");
            String input3 = input.nextLine();
            String pesanan3 = "";
            int jumlah3 = 0;
            if (!input3.trim().isEmpty()) {
                String[] parts3 = input3.split("=");
                if (parts3.length == 2) {
                    pesanan3 = parts3[0].trim();
                    try {
                        jumlah3 = Integer.parseInt(parts3[1].trim());
                        if (!isValidPesanan(menu, pesanan3)) {
                            System.out.println("Pesanan tidak valid! Diabaikan.");
                            pesanan3 = "";
                            jumlah3 = 0;
                        } else if (jumlah3 <= 0) {
                            System.out.println("Jumlah harus lebih dari 0! Diabaikan.");
                            pesanan3 = "";
                            jumlah3 = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Format input salah! Diabaikan.");
                        pesanan3 = "";
                        jumlah3 = 0;
                    }
                } else {
                    System.out.println("Format input salah! Gunakan: Nama Menu = Jumlah");
                }
            }

            System.out.print("Pesanan 4: ");
            String input4 = input.nextLine();
            String pesanan4 = "";
            int jumlah4 = 0;
            if (!input4.trim().isEmpty()) {
                String[] parts4 = input4.split("=");
                if (parts4.length == 2) {
                    pesanan4 = parts4[0].trim();
                    try {
                        jumlah4 = Integer.parseInt(parts4[1].trim());
                        if (!isValidPesanan(menu, pesanan4)) {
                            System.out.println("Pesanan tidak valid! Diabaikan.");
                            pesanan4 = "";
                            jumlah4 = 0;
                        } else if (jumlah4 <= 0) {
                            System.out.println("Jumlah harus lebih dari 0! Diabaikan.");
                            pesanan4 = "";
                            jumlah4 = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Format input salah! Diabaikan.");
                        pesanan4 = "";
                        jumlah4 = 0;
                    }
                } else {
                    System.out.println("Format input salah! Gunakan: Nama Menu = Jumlah");
                }
            }

            // --- Hitung Total ---1
            double subtotal = 0;
            subtotal += hitungSubtotal(menu, pesanan1, jumlah1);
            subtotal += hitungSubtotal(menu, pesanan2, jumlah2);
            subtotal += hitungSubtotal(menu, pesanan3, jumlah3);
            subtotal += hitungSubtotal(menu, pesanan4, jumlah4);

            // Hitung pajak dari subtotal
            double pajak = subtotal * 0.10;
            double biayaLayanan = 20000;
            
            boolean adaDiskon = false;
            boolean adaPromoMinuman = false;
            double diskon = 0;
            double potonganPromo = 0;

            // --- Struktur Keputusan Diskon & Promo ---
            if (subtotal > 100000) {
                adaDiskon = true;
                // Diskon 10% dari subtotal
                diskon = subtotal * 0.10;
            } else if (subtotal > 50000) {
                // Cek apakah ada minuman yang dipesan
                if (adaMinumanDipesan(menu, pesanan1, pesanan2, pesanan3, pesanan4)) {
                    adaPromoMinuman = true;
                    // promo B1G1 (gratis 1 minuman termurah)
                    potonganPromo = cariMinumanTermurah(menu);
                }
            }

            // Hitung total akhir
            double totalSetelahPajak = subtotal + pajak + biayaLayanan - diskon - potonganPromo;

            // --- Cetak Struk ---
            System.out.println("\n========= STRUK PEMBAYARAN =========");
            cetakPesanan(menu, pesanan1, jumlah1);
            cetakPesanan(menu, pesanan2, jumlah2);
            cetakPesanan(menu, pesanan3, jumlah3);
            cetakPesanan(menu, pesanan4, jumlah4);

            System.out.println("------------------------------------");
            System.out.println("Subtotal\t: Rp " + formatRupiah(subtotal));
            System.out.println("Pajak (10%)\t: Rp " + formatRupiah(pajak));
            System.out.println("Biaya Layanan\t: Rp " + formatRupiah(biayaLayanan));

            if (adaDiskon) {
                System.out.println("Diskon 10%\t: -Rp " + formatRupiah(diskon));
            } else if (adaPromoMinuman) {
                System.out.println("Promo B1G1 Minuman\t: -Rp " + formatRupiah(potonganPromo));
            }

            System.out.println("------------------------------------");
            System.out.println("TOTAL BAYAR\t: Rp " + formatRupiah(totalSetelahPajak));
            System.out.println("Terima kasih telah memesan!");
            System.out.println("====================================");

            input.close();
        }
    }

    // --- Method Hitung Subtotal ---
    static double hitungSubtotal(Menu[] menu, String namaPesanan, int jumlah) {
        if (namaPesanan.equalsIgnoreCase(menu[0].nama)) return menu[0].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[1].nama)) return menu[1].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[2].nama)) return menu[2].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[3].nama)) return menu[3].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[4].nama)) return menu[4].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[5].nama)) return menu[5].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[6].nama)) return menu[6].harga * jumlah;
        else if (namaPesanan.equalsIgnoreCase(menu[7].nama)) return menu[7].harga * jumlah;
        else return 0;
    }

    // --- Method Cetak Pesanan ---
    static void cetakPesanan(Menu[] menu, String namaPesanan, int jumlah) {
        double subtotal = hitungSubtotal(menu, namaPesanan, jumlah);
        if (subtotal > 0)
            System.out.println(namaPesanan + " x" + jumlah + "\t= Rp " + formatRupiah(subtotal));
    }

    // --- Method Cari Minuman Termurah (untuk promo B1G1) ---
    static double cariMinumanTermurah(Menu[] menu) {
        double min = menu[4].harga; // minuman pertama
        if (menu[5].harga < min) min = menu[5].harga;
        if (menu[6].harga < min) min = menu[6].harga;
        if (menu[7].harga < min) min = menu[7].harga;
        return min;
    }

    // --- Method Format Rupiah ---
    static String formatRupiah(double nilai) {
        return String.format("%.0f", nilai);
    }

    // --- Method Cek Apakah Ada Minuman Dipesan ---
    static boolean adaMinumanDipesan(Menu[] menu, String pesanan1, String pesanan2, String pesanan3, String pesanan4) {
        // Cek apakah ada minuman yang dipesan (indeks 4-7 adalah minuman)
        return (pesanan1.equalsIgnoreCase(menu[4].nama) || pesanan1.equalsIgnoreCase(menu[5].nama) ||
                pesanan1.equalsIgnoreCase(menu[6].nama) || pesanan1.equalsIgnoreCase(menu[7].nama)) ||
                (pesanan2.equalsIgnoreCase(menu[4].nama) || pesanan2.equalsIgnoreCase(menu[5].nama) ||
                pesanan2.equalsIgnoreCase(menu[6].nama) || pesanan2.equalsIgnoreCase(menu[7].nama)) ||
                (pesanan3.equalsIgnoreCase(menu[4].nama) || pesanan3.equalsIgnoreCase(menu[5].nama) ||
                pesanan3.equalsIgnoreCase(menu[6].nama) || pesanan3.equalsIgnoreCase(menu[7].nama)) ||
                (pesanan4.equalsIgnoreCase(menu[4].nama) || pesanan4.equalsIgnoreCase(menu[5].nama) ||
                pesanan4.equalsIgnoreCase(menu[6].nama) || pesanan4.equalsIgnoreCase(menu[7].nama));
    }

    // --- Method Validasi Pesanan ---
    static boolean isValidPesanan(Menu[] menu, String namaPesanan) {
        for (Menu item : menu) {
            if (item.nama.equalsIgnoreCase(namaPesanan)) {
                return true;
            }
        }
        return false;
    }
}
