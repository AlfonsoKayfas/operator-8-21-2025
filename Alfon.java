

import java.util.Scanner;


class Alfon {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
  
    System.out.println("masukan nama barang");
    String nama_barang = input.nextLine();
    System.out.println("masukan harga barang ");
    int hargabarang = input.nextInt();

    System.out.println("====");
    System.out.println("barang yang dibeli :"+nama_barang +hargabarang);

    input.close();
   }

}