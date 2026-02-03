package org.jayjay ;

//nama class
public class Mobil {

    //atribut atau properties
    String merk, warna, tipe;

    int kapasitasMesin;

    //CONSTRUCTOR method yg harus ditentukan initial value nya
    public Mobil(String merk, String warna, String tipe, int kapasitasMesin) {
        //gunakan "this" untuk menetapkan nilai ke variabel class
        this.merk = merk;
        this.warna = warna;
        this.tipe = tipe;
        this.kapasitasMesin = kapasitasMesin;
    }

    // Method atau fungsionalitas dari si Mobil (tanpa return dan parameter)
    void gas() {
//        System.out.println("Brooom");
        System.out.println("Nama : " + this.merk);
    }

    void rem() {
        System.out.println("Ckiiiit");
    }

    void sein () {
        System.out.println("tiktik");
    }
}

