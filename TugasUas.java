import java.util.Scanner;
public class TugasUas {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try (Scanner input = new Scanner(System.in)) {
			
//			bikin data barang
			String[] barang = {"Silver Queen", "Aqua", "Sosis Kenzler"};
			int[] harga = {25000, 5000, 9000};
			int[] stok = {10, 15, 20};
			
			int menu;
			boolean jalan = true;
			
			while (jalan) {
				System.out.println("\nSistem Kasir");
				System.out.println("1. Beli Barang");
				System.out.println("2. Lihat Stok");
				System.out.println("3. Keluar");
				System.out.print("Pilih menu (1-3): ");
				menu = input.nextInt();
				
				switch (menu) {
				case 1:
					int total = 0;
					char lagi = 'y';
					
					while (lagi == 'y' || lagi == 'Y') {
						System.out.println("\nDaftar Barang");
						for (int i = 0; i < barang.length; i++) {
							System.out.println((i + 1) + ". " + barang[i] + " | Harga " + harga[i] + " | Stok: " + stok[i]);
							
						}
						
						System.out.print("Pilih Barang: ");
						int pilih = input.nextInt() - 1;
						
						System.out.print("Jumlah Beli: ");
						int jumlah = input.nextInt();
						
						if (pilih >= 0 && pilih < barang.length) {

						    if (jumlah <= stok[pilih] && jumlah > 0) {

						        int subtotal = jumlah * harga[pilih];
						        total += subtotal;
						        stok[pilih] -= jumlah;

						        System.out.println("\nSubtotal: " + subtotal);

						    } else {
						        System.out.println("Stok tidak cukup atau jumlah salah");
						    }

						} else {
						    System.out.println("Barang Tidak ada");
						}

						System.out.print("Tambah barang lain? (y/n): ");
						lagi = input.next().charAt(0);

						System.out.println("\nTotal Bayar: " + total);

						
					}
					break;
					
				case 2:
					System.out.println("\nStok Barang");
					for (int i = 0; i < barang.length; i++) {
						System.out.println(barang[i] + " : " + stok[i]);
					}
					break;
					
				case 3:
					System.out.println("Program berakhir, Terimakasih");
					jalan = false;
					break;
				
				default:
					System.out.println("Menu tidak tersedia");
				}
			}
		}
	}
}