package org.jayjay;

class Motor {
    private void prosesPembakaran(){
        System.out.println("Alirkan bahan bakar");
        System.out.println("jalankan proses pembakaran");
    }
    private void jalankanDiskbrake (){
        System.out.println("jalankan disk brake");
    }
    public void gas(){
        prosesPembakaran();
        System.out.println("Motor bergerak");
    }
    public void rem(){
        jalankanDiskbrake();
        System.out.println("Motor berhenti");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Motor Yamaha = new Motor();
        Yamaha.gas();
        Yamaha.rem();
    }
}
