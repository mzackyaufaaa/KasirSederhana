import java.util.Scanner;

public class KasirSederhana {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double harga, jumlah, total;
        String namaBarang;
        final double PAJAK = 0.12;

        System.out.println("#### Struk Belanja Warung Jackz ####");
        System.out.print("nama barang : ");
        namaBarang = input.nextLine();

        System.out.print("Harga : ");
        harga = input.nextDouble();
        input.nextLine();

        System.out.print("jumlah : ");
        jumlah = input.nextDouble();

        total = (jumlah * harga) * (1 + PAJAK);

        System.out.format("Pajak : %.0f%%%n", PAJAK * 100);
        System.out.format("Total : Rp. %.2f%n", total);
    }
}