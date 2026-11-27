
import java.util.Scanner;

class Hewan {
    private String namaPemilik, namaHewan, jenisHewan;

    public Hewan(String pemilik, String hewan, String jenis) {
        namaPemilik = pemilik;
        namaHewan = hewan;
        jenisHewan = jenis;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getJenisHewan() {
        return jenisHewan;
    }
}

class Treatment extends Hewan {
    private String jenisTreatment;
    private int harga;

    public Treatment(String pemilik, String hewan, String jenis,
                    String treatment, int harga) {
        super(pemilik, hewan, jenis);
        this.jenisTreatment = treatment;
        this.harga = harga;
    }

    public String getJenisTreatment() {
        return jenisTreatment;
    }

    public int getHarga() {
        return harga;
    }

    public void tampilkanData() {
        System.out.println("\n===== DATA PESANAN TREATMENT =====");
        System.out.println("Nama Pemilik   : " + getNamaPemilik());
        System.out.println("Nama Hewan     : " + getNamaHewan());
        System.out.println("Jenis Hewan    : " + getJenisHewan());
        System.out.println("Treatment      : " + jenisTreatment);
        System.out.println("Harga          : Rp" + harga);
        System.out.println("Status         : Pesanan berhasil");
    }
}

public class pertemuan8 {
    static Scanner input = new Scanner(System.in);

    static void tampilkanMenu() {
        System.out.println("\n===== MENU TREATMENT HEWAN =====");
        System.out.println("1. Mandi - Rp35000");
        System.out.println("2. Potong Bulu - Rp50000");
        System.out.println("3. Potong Kuku - Rp15000");
        System.out.println("4. Pembersihan Telinga - Rp20000");
        System.out.println("5. Keluar");
        System.out.print("Pilih treatment: ");
    }

    static String pilihTreatment(int pilihan) {
        switch (pilihan) {
            case 1:
                return "Mandi";
            case 2:
                return "Potong Bulu";
            case 3:
                return "Potong Kuku";
            case 4:
                return "Pembersihan Telinga";
            default:
                return "";
        }
    }

    static int pilihHarga(int pilihan) {
        switch (pilihan) {
            case 1:
                return 35000;
            case 2:
                return 50000;
            case 3:
                return 15000;
            case 4:
                return 20000;
            default:
                return 0;
        }
    }

    static void pesanTreatment(int pilihan) {
        input.nextLine();

        System.out.print("Nama pemilik: ");
        String pemilik = input.nextLine();

        System.out.print("Nama hewan: ");
        String hewan = input.nextLine();

        System.out.print("Jenis hewan (Kucing/Anjing): ");
        String jenis = input.nextLine();

        if (jenis.equalsIgnoreCase("Kucing")
                || jenis.equalsIgnoreCase("Anjing")) {

            Treatment data = new Treatment(
                pemilik,
                hewan,
                jenis,
                pilihTreatment(pilihan),
                pilihHarga(pilihan)
            );

            data.tampilkanData();

            // Referensi objek dilepas
            data = null;

        } else {
            System.out.println("Jenis hewan tidak valid!");
        }
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = input.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                pesanTreatment(pilihan);
            } else if (pilihan == 5) {
                System.out.println("Terima kasih!");
            } else {
                System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);

        input.close();
    }
}
