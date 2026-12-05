import java.util.Scanner;
public class PerbaikanUAP_5002261057 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyak pertemuan : ");
        int n = input.nextInt();

        int[] arr = new int[n];
        int SumHadir = 0;
        int SumIzin = 0;
        int SumAlfa = 0;

        System.out.print("Masukkan kode kehadiran (1=Hadir, 2=Izin, 3=Alfa) : ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
          
            switch (arr[i]) {
                case 1:
                    SumHadir++;
                    break;
                case 2:
                    SumIzin++;
                    break;
                case 3:
                    SumAlfa++;
                    break;
            }
        }

        double persentase = (double) SumHadir * 100 / n;

        System.out.println("Hadir : " + SumHadir);
        System.out.println("Izin : " + SumIzin);
        System.out.println("Alfa : " + SumAlfa);
        System.out.println("Persentase kehadiran : " + persentase + "%");

        if (persentase >= 75) {
            System.out.println("Status : Boleh UAP");
        } else {
            System.out.println("Status : Tidak Boleh UAP");
        }

        input.close();
    }
}