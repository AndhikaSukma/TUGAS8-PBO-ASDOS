import java.util.Scanner;

public class TokoSerbaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kodeBarang = {"a001", "a002", "a003"};
        String[] namaBarang = {"Buku", "Pensil", "Pulpen"};
        int[] hargaBarang = {3000, 4000, 5000};

        System.out.println("TOKO SERBA ADA");
        System.out.println("===============");
        System.out.print("Masukkan Item Barang : ");
        int jmlItem = input.nextInt();

        String[] kodeInput = new String[jmlItem];
        int[] jmlBeli = new int[jmlItem];
        String[] nama = new String[jmlItem];
        int[] harga = new int[jmlItem];
        int[] jmlBayar = new int[jmlItem];

        for (int i = 0; i < jmlItem; i++) {
            System.out.println("\nData ke " + (i + 1));
            System.out.print("Masukkan Kode : ");
            kodeInput[i] = input.next();
            System.out.print("Masukkan Jumlah Beli : ");
            jmlBeli[i] = input.nextInt();

            for (int j = 0; j < kodeBarang.length; j++) {
                if (kodeInput[i].equalsIgnoreCase(kodeBarang[j])) {
                    nama[i] = namaBarang[j];
                    harga[i] = hargaBarang[j];
                    jmlBayar[i] = harga[i] * jmlBeli[i];
                }
            }
        }

        // Output tabel hasil
        System.out.println("\nTOKO SERBA ADA");
        System.out.println("===============================");
        System.out.printf("%-3s %-8s %-10s %-8s %-10s %-10s\n",
                "No", "Kode", "Nama Barang", "Harga", "Jumlah", "Jumlah Bayar");
        System.out.println("--------------------------------------------------");

        int total = 0;
        for (int i = 0; i < jmlItem; i++) {
            System.out.printf("%-3d %-8s %-10s %-8d %-10d %-10d\n",
                    (i + 1), kodeInput[i], nama[i], harga[i], jmlBeli[i], jmlBayar[i]);
            total += jmlBayar[i];
        }

        System.out.println("--------------------------------------------------");
        System.out.println("Total Bayar\t\t\t\t\t : " + total);
    }
}