public class Nilai {
    public static void main(String[] args) {
        Mahasiswa[] data = {
            new Mahasiswa("King Zaki", 95),
            new Mahasiswa("Prince Ardi", 85),
            new Mahasiswa("Ajudan Farrash", 60)};       
        System.out.println("Daftar Mahasiswa:");
        for (Mahasiswa mhs : data) {
            System.out.println("Nama: " + mhs.getNama() + " - Nilai: " + mhs.getNilai());
        }
        Mahasiswa tertinggi = data[0];
        System.out.println("Mahasiswa dengan nilai tertinggi: " 
                + tertinggi.getNama() + " (" + tertinggi.getNilai() + ")");
    }
}