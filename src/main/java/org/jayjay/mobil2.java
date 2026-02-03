package org.jayjay;

//mobil versi encapsulation
public class mobil2 {
    //atribut disembunyikan
    private String merk;
    private String warna;
    private String tipe;
    private int kapasitasMesin;

    //constructor
    public mobil2(String merk, String warna, String tipe, int kapasitasMesin){
        this.merk = merk;
        this.warna = warna;
        this.tipe = tipe;
        this.kapasitasMesin = kapasitasMesin;
    }
    // Getter (ambil data)
    public String getMerk(){
        return merk;
    }
    public  String getWarna(){
        return warna;
    }
    public String getTipe(){
        return tipe;
    }
    public int getKapasitasMesin(){
        return kapasitasMesin;
    }

    public void infoMobil(){
        System.out.println("=====Yaris Cross=====");
        System.out.println("Merk     : " + merk);
        System.out.println("Warna    : " + warna);
        System.out.println("Tipe     : " + tipe);
        System.out.println("Kapasitas Mesin: " + kapasitasMesin + "cc");
    }

    // Method prilaku
    public void gas(){
        System.out.println("Injak pedal gas");
    }
    public void rem(){
        System.out.println("Injak pedal Rem");
    }
    public void sein(){
        System.out.println("tekan tombol sein");
    }

    public static void main(String[] args) {
        mobil2 yarisCross = new mobil2("Toyota", "Hitam", "SUV", 1500);

        System.out.println(yarisCross.getMerk() + " Yaris Cross");
        System.out.println("cara gas "); yarisCross.gas();
        yarisCross.infoMobil();
    }
}



