package org.jayjay;

// INHERITANCE adalah menggunakan method dari parent class nya
class Hewan{ //parent class
    public void makan(){
        System.out.println("hewan makan"); //Semua hewan bisa makan
    }
    //POLYMHORPISM sebuah method bisa menghasilkan proses yg berbeda
    public void berkembangBiak(){
        System.out.println("hewan berkembang biak");
    }
}

class Burung extends Hewan {//child class 1
    public void terbang(){
        System.out.println("Burung Terbang"); // hanya burung yg punya method terbang (namun jika ditulis "extend" hewan akan ada tambahan method
    }
    //POLYMHORPISM sebuah method bisa menghasilkan proses yg berbeda
    public void berkembangBiak(){
        System.out.println("Burung Bertelur");
    }
}

class Kucing extends Hewan { // child class 2
    public void mengeong(){
        System.out.println("Miawwww"); //hanya kucing yg punya method mengeong (namun jika ditulis "extend" hewan akan ada tambahan method
    }
    //POLYMHORPISM sebuah method bisa menghasilkan proses yg berbeda
    public void berkembangBiak(){
        System.out.println("Kucing Melahirkan");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Burung kakatua = new Burung();
        kakatua.terbang(); // saat ketik kakatua. method yg keluar hanya terbang
        kakatua.makan();//setelah ditambah keyword extend maka method makan dari class hewan akan muncul
        kakatua.berkembangBiak();//setelah ditambahkan polymhorpism ada method berkebambangBiak

        Kucing oren = new Kucing();
        oren.mengeong(); // saat ketik oren. method yg keluar hanya mengeong
        oren.makan();//setelah ditambah keyword extend maka method makan dari class hewan akan muncul
        oren.berkembangBiak();//setelah ditambahkan polymhorpism ada method berkebambangBiak
    }
}
