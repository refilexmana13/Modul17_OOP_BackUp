package org.jayjay;

//ENCAPSULATION = menggabungkan data dengan method secara bersamaan

class siswa {
    private String nama;
    private String hobbi;

    // Getter
    public String getNama(){return this.nama;}
    //Setter
    public void setNama(String nama){this.nama = nama;}

    public String getHobby(){return this.hobbi;}
    public void setHobby(String hobby){this.hobbi = hobby; }
}

public class Encapsulation {
    public static void main(String[] args) {

        siswa namaSiswa = new siswa();
        siswa hobbiSiswa = new siswa();

        namaSiswa.setNama("Ubaidillah Reindra yuza");
        System.out.println(namaSiswa.getNama());

        hobbiSiswa.setHobby("Mobil-mobilan");
        System.out.print(" punya hobbi main " + hobbiSiswa.getHobby());

    }
}
