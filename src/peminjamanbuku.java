import java.util.Scanner;

public class peminjamanbuku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM Mahasiswa     : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama Mahasiswa    : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        System.out.print("Jumlah buku yang dipinjam  : ");
        int jumlah = input.nextInt();
        input.nextLine(); // clear buffer

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData Buku ke-" + (i + 1));
            System.out.print("Masukkan ISBN  : ");
            String isbn = input.nextLine();

            System.out.print("Masukkan Judul : ");
            String judul = input.nextLine();

            mhs.pinjam(new Buku(isbn, judul));
        }

        // OUTPUT
        System.out.println("\n======================================================");
        System.out.println("NIM   : " + mhs.getNim());
        System.out.println("Nama  : " + mhs.getNama());
        System.out.println("------------------------------------------------------");
        System.out.printf("| %-3s | %-30s | %-40s |\n", "No", "ISBN", "Judul Buku");
        System.out.println("------------------------------------------------------");

        int no = 1;
        for (Buku b : mhs.getDaftarBuku()) {
            System.out.printf("| %-3d | %-30s | %-40s |\n",
                    no++, b.getIsbn(), b.getJudul());
        }

        System.out.println("------------------------------------------------------");
    }
}

