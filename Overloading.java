package overloadingoverriding;

class Mahasiswa {

    void tampilData(String nama) {
        System.out.println("Halo " + nama);
    }

    void tampilData(String nama, int umur) {
        System.out.println(nama + " berumur " + umur + " tahun");
    }

    void tampilData(String nama, double ipk) {
        System.out.println("IPK " + nama + " adalah " + ipk);
    }
}

public class Overloading {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        mhs.tampilData("Caca");
        mhs.tampilData("Caca", 19);
        mhs.tampilData("Caca", 3.95);
    }
}

