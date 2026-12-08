import java.util.Scanner;
public class Tugas223 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        do{
            System.out.print("Masukkan nama makanan/minuman (0 untuk langsung membeli): ");
            String namaMakanan = input.nextLine();
            if(namaMakanan.equalsIgnoreCase("0")){
                break;
            }
            boolean ditemukan = false;
            for (int i=0; i<menu.length; i++){
                if(menu[i].equalsIgnoreCase(namaMakanan)){
                    System.out.println("Menu "+namaMakanan+" tersedia dengan harga Rp."+harga[i]);
                    ditemukan = true;
                }
            }
            if(!ditemukan){
                System.out.println("Menu "+namaMakanan+" tidak tersedia.");
            }
        } while (true);
        

        System.out.print("Jumlah item yang ingin dibeli: ");
        int jumlahItem = input.nextInt();
        input.nextLine();

        String pesanan []= new String[jumlahItem];
        int hargaPesanan []= new int[jumlahItem];
        int totalBiaya = 0;

        for(int i=0; i<jumlahItem; i++){
            boolean valid = false;
            while(!valid){
                System.out.print("Masukkan nama item ke-"+(i+1)+" yang ingin dibeli: ");
                String namaPesanan = input.nextLine();
                
                int indexPesanan = -1;
                for (int j=0; j<menu.length; j++){
                    if(menu[j].equalsIgnoreCase(namaPesanan)){
                        indexPesanan = j;
                        break;
                    }
                }

                if(indexPesanan != -1){
                    pesanan[i] = menu[indexPesanan];
                    hargaPesanan[i] = harga[indexPesanan];
                    totalBiaya += harga[indexPesanan];
                    valid = true;
                }
            }
        }

        for(int i=0; i<pesanan.length; i++){
            System.out.println("Nama: "+pesanan[i]+". Harga Rp."+hargaPesanan[i]);
        }
        System.out.println("Total harga: Rp."+totalBiaya);
        input.close();

    }
}
