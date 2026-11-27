
import java.util.Scanner;

class Treatment {
    private String namaPemilik, namaHewan, jenisHewan, jenisTreatment;
    private int harga;

    public Treatment(String pemilik, String hewan, String jenis,
                    String treatment, int harga) {
        this.namaPemilik = pemilik;
        this.namaHewan = hewan;
        this.jenisHewan = jenis;
        this.jenisTreatment = treatment;
        this.harga = harga;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getJenisTreatment() {
        return jenisTreatment;
    }

    public int getHarga() {
        return harga;
    }

    protected String getJenisHewan() {
        return jenisHewan;
    }

    public void tampilkanData() {
        System.out.println("\n=== DETAIL PESANAN ===");
        System.out.println("Nama Pemilik: " + getNamaPemilik());
        System.out.println("Nama Hewan: " + getNamaHewan());
        System.out.println("Jenis Hewan: " + getJenisHewan());
        System.out.println("Treatment: " + getJenisTreatment());
        System.out.println("Total Biaya: Rp" + getHarga());
    }
}

// LEVEL 2: Kelas anak dari Treatment
class TreatmentHewan extends Treatment {

    private String statusPesanan;

    public TreatmentHewan(String pemilik, String hewan, String jenis,
                         String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
        statusPesanan = "Pesanan berhasil";
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Status: " + statusPesanan);
    }
}

// LEVEL 3: Kelas anak dari TreatmentHewan
class PesananTreatment extends TreatmentHewan {

    public PesananTreatment(String pemilik, String hewan, String jenis,
                           String treatment, int harga) {
        super(pemilik, hewan, jenis, treatment, harga);
    }

    public void tampilkanPesanan() {
        tampilkanData();
    }
}

public class pertemuan9 {

    static Scanner input = new Scanner(System.in);

    // A. A Typical Calling Sequence
    public static void tampilkanMenu() {
       System.out.println("\n===== MENU TREATMENT HEWAN =====");
      System.out.println("1. Mandi - Rp35000");
      System.out.println("2. Potong Bulu - Rp50000");
      System.out.println("3. Potong Kuku - Rp15000");
      System.out.println("4. Pembersihan Telinga - Rp20000");
      System.out.println("5. Keluar");
      System.out.print("Pilih treatment: ");
    }

    public static void pesanTreatment(int pilihan) {

        // B. Call Frames - Simple Variables
        String treatment = "";
        int harga = 0;

        switch (pilihan) {
            case 1:
                treatment = "Mandi";
                harga = 35000;
                break;
            case 2:
                treatment = "Potong Bulu";
                harga = 50000;
                break;
            case 3:
                treatment = "Potong Kuku";
                harga = 15000;
                break;
            case 4:
                treatment = "Pembersihan Telinga";
                harga = 20000;
                break;
        }

        // C. Call Frames - Reference Variables
        System.out.print("Nama pemilik: ");
        String pemilik = input.nextLine();

        System.out.print("Nama hewan: ");
        String hewan = input.nextLine();

        System.out.print("Jenis hewan (Kucing/Anjing): ");
        String jenis = input.nextLine();

        if (!jenis.equalsIgnoreCase("Kucing")
                && !jenis.equalsIgnoreCase("Anjing")) {
            System.out.println("Jenis hewan tidak tersedia!");
            return;
        }

        // Membuat objek dari kelas tingkat ketiga
        PesananTreatment data = new PesananTreatment(
            pemilik, hewan, jenis, treatment, harga
        );

        System.out.println("\nPesanan berhasil!");
        data.tampilkanPesanan();
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan >= 1 && pilihan <= 4) {
                pesanTreatment(pilihan);
            } else if (pilihan == 5) {
                System.out.println(
                    "Terima kasih telah menggunakan layanan kami!"
                );
            } else {
                System.out.println("Pilihan menu tidak tersedia!");
            }

        } while (pilihan != 5);

        input.close();
    }
}
