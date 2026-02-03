package org.jayjay;

//Membuat OBJECT
 public class Main {
    public static void main(String[] args) {

        Mobil hondaJazz = new Mobil ("honda", "Merah", "Jazz", 1500);
        Mobil wulingConfero = new Mobil("Wuling", "Putih", "Confer", 1500);

//        System.out.println(hondaJazz.warna);
//        System.out.println(hondaJazz.kapasitasMesin);
//        System.out.println(wulingConfero.warna);
//        System.out.println(wulingConfero.merk);

        hondaJazz.gas();
        hondaJazz.rem();
        wulingConfero.gas();
        wulingConfero.sein();
    }
}
