import java.util.Scanner;
public class Tugas123 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();
        input.nextLine();
        int nilaiMahasiswa [] = new int[jumlahMahasiswa];
        int totalNilai = 0;

        for(int i=0; i<nilaiMahasiswa.length; i++){
            System.out.print("Masukkan nilai mahasiswa ke-"+(i+1)+": ");
            nilaiMahasiswa[i] = input.nextInt();
            totalNilai += nilaiMahasiswa[i];
        }

        int tertinggi = nilaiMahasiswa[0];
        int terendah = nilaiMahasiswa[0];
        for(int i=0; i<nilaiMahasiswa.length; i++){
            if (nilaiMahasiswa[i]>tertinggi) tertinggi = nilaiMahasiswa[i];
            if (nilaiMahasiswa[i]<terendah) terendah = nilaiMahasiswa[i];
        }
        double rata = (double) totalNilai/nilaiMahasiswa.length;

        System.out.println("");

        for(int i=0; i<nilaiMahasiswa.length; i++){
            String status = (nilaiMahasiswa[i]>70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiMahasiswa[i] + " (" +status + ")");
        }

        System.out.println("\nRata rata nilai: "+rata);
        System.out.println("Nilai tertinggi: "+tertinggi);
        System.out.println("Nilai terendah : "+terendah);
        input.close();
    }
}
