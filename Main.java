import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<NilaiMahasiswa> data = new ArrayList<>();

        int total = 0;
        int A = 0, B = 0, C = 0, D = 0, E = 0;

        String lulusNama = "";
        String tidakLulusNama = "";
        String detailNilai = "";

        String namaA="", namaB="", namaC="", namaD="", namaE="";

        while (true) {
            System.out.print("\nNIM (kosongkan untuk berhenti): ");
            String nim = input.nextLine();

            if (nim.isEmpty()) break;

            System.out.print("Nama  : ");
            String nama = input.nextLine();

            System.out.print("Nilai : ");
            int nilai = input.nextInt();
            input.nextLine();

            if (nilai < 0 || nilai > 100) {
                System.out.println("Input nilai anda salah!");
                continue;
            }

            NilaiMahasiswa mhs = new NilaiMahasiswa(nim, nama, nilai);
            data.add(mhs);

            total += nilai;
            detailNilai += nilai + "+";

            if (mhs.isLulus()) {
                lulusNama += nama + ", ";
            } else {
                tidakLulusNama += nama + ", ";
            }

            switch (mhs.getGrade()) {
                case 'A': 
                    A++; 
                    namaA += nama + ", ";
                    break;
                case 'B': 
                    B++; 
                    namaB += nama + ", ";
                    break;
                case 'C': 
                    C++; 
                    namaC += nama + ", ";
                    break;
                case 'D': 
                    D++; 
                    namaD += nama + ", ";
                    break;
                case 'E': 
                    E++; 
                    namaE += nama + ", ";
                    break;
            }
        }

        System.out.println("\n=====================================");

        for (NilaiMahasiswa m : data) {
            System.out.println(m.getInfo());
        }

        int jumlah = data.size();
        double rata = jumlah > 0 ? (double) total / jumlah : 0;

        if (!lulusNama.isEmpty())
            lulusNama = lulusNama.substring(0, lulusNama.length() - 2);

        if (!tidakLulusNama.isEmpty())
            tidakLulusNama = tidakLulusNama.substring(0, tidakLulusNama.length() - 2);

        if (!namaA.isEmpty()) namaA = namaA.substring(0, namaA.length()-2);
        if (!namaB.isEmpty()) namaB = namaB.substring(0, namaB.length()-2);
        if (!namaC.isEmpty()) namaC = namaC.substring(0, namaC.length()-2);
        if (!namaD.isEmpty()) namaD = namaD.substring(0, namaD.length()-2);
        if (!namaE.isEmpty()) namaE = namaE.substring(0, namaE.length()-2);

        if (!detailNilai.isEmpty())
            detailNilai = detailNilai.substring(0, detailNilai.length() - 1);

        int jumlahLulus = A + B + C;
        int jumlahTidakLulus = D + E;

        System.out.println("Jumlah Mahasiswa : " + jumlah);
        System.out.println("Jumlah Mahasiswa yg Lulus : " + jumlahLulus + " yaitu " + lulusNama);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + jumlahTidakLulus + " yaitu " + tidakLulusNama);

        if (A > 0)
            System.out.println("Jumlah Mahasiswa dengan Nilai A = " + A + " yaitu " + namaA);
        if (B > 0)
            System.out.println("Jumlah Mahasiswa dengan Nilai B = " + B + " yaitu " + namaB);
        if (C > 0)
            System.out.println("Jumlah Mahasiswa dengan Nilai C = " + C + " yaitu " + namaC);
        if (D > 0)
            System.out.println("Jumlah Mahasiswa dengan Nilai D = " + D + " yaitu " + namaD);
        if (E > 0)
            System.out.println("Jumlah Mahasiswa dengan Nilai E = " + E + " yaitu " + namaE);

        System.out.println("Rata-rata nilai mahasiswa adalah : " 
                + detailNilai + " / " + jumlah + " = " + rata);
    }
}