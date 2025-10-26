import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan Kode Golongan (1-4): ");
        int kode = input.nextInt();
        System.out.print("Masukkan Jumlah Anak: ");
        int anak = input.nextInt();

        double gajiPokok = 0, tunjanganPasangan = 0, tunjanganAnak = 0;

        
        switch (kode) {
            case 1:
                gajiPokok = 1200000;
                tunjanganPasangan = 0.10 * gajiPokok;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 1750000;
                break;
            case 4:
                gajiPokok = 2000000;
                tunjanganPasangan = 0.10 * gajiPokok;
                tunjanganAnak = 0.05 * gajiPokok * anak;
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                return;
        }

        double totalTunjangan = tunjanganPasangan + tunjanganAnak;
        double gajiBersih = gajiPokok + totalTunjangan;

        System.out.println("\n===== RINCIAN GAJI =====");
        System.out.println("NIK               : " + nik);
        System.out.println("Nama              : " + nama);
        System.out.println("Kode Golongan     : " + kode);
        System.out.println("Gaji Pokok        : Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan: Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak    : Rp" + tunjanganAnak);
        System.out.println("Total Tunjangan   : Rp" + totalTunjangan);
        System.out.println("Gaji Bersih       : Rp" + gajiBersih);

        input.close();
    }
}