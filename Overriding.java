package overloadingoverriding;

class MahasiswaOverride {
    void aktivitas() {
        System.out.println("Mahasiswa sedang belajar");
    }
}

class MahasiswaAktif extends MahasiswaOverride {
    @Override
    void aktivitas() {
        System.out.println("Mahasiswa aktif mengikuti organisasi");
    }
}

class MahasiswaMalas extends MahasiswaOverride {
    @Override
    void aktivitas() {
        System.out.println("Mahasiswa malas sering tidur");
    }
}

class MahasiswaRajin extends MahasiswaOverride {
    @Override
    void aktivitas() {
        System.out.println("Mahasiswa rajin belajar dan mengerjakan tugas");
    }
}

public class Overriding {
    public static void main(String[] args) {
        
        MahasiswaOverride m1 = new MahasiswaAktif();
        MahasiswaOverride m2 = new MahasiswaMalas();
        MahasiswaOverride m3 = new MahasiswaRajin();

        System.out.println("Contoh Method Overriding:\n");

        m1.aktivitas();
        m2.aktivitas();
        m3.aktivitas();
    }
}
