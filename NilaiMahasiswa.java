public class NilaiMahasiswa extends Mahasiswa {
    private int nilai;
    private char grade;
    private boolean lulus;

    public NilaiMahasiswa(String nim, String nama, int nilai) {
        super(nim, nama);
        this.nilai = nilai;
        setGrade();
    }

    private void setGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = 'A';
            lulus = true;
        } else if (nilai >= 70) {
            grade = 'B';
            lulus = true;
        } else if (nilai >= 60) {
            grade = 'C';
            lulus = true;
        } else if (nilai >= 50) {
            grade = 'D';
            lulus = false;
        } else if (nilai >= 0) {
            grade = 'E';
            lulus = false;
        } else {
            System.out.println("Input nilai anda salah");
        }
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
            "\nNilai : " + nilai +
            "\nGrade : " + grade +
            "\n=====================================";
    }

    public int getNilai() {
        return nilai;
    }

    public char getGrade() {
        return grade;
    }

    public boolean isLulus() {
        return lulus;
    }
}