import java.util.Scanner;

// Superclass RumahSakit
class RumahSakit {
    public String namaRs;

    public void setNamaRS(String namaRs) {
        this.namaRs = namaRs;
    }
}

// Subclass Pasien
class Pasien extends RumahSakit {
    public String nama;
    public String penyakit;
    public String noKamar;
    public int ktp;

    public void setData(String nama, String penyakit, String noKamar, int ktp, String namaRs) {
        this.nama = nama;
        this.penyakit = penyakit;
        this.noKamar = noKamar;
        this.ktp = ktp;
        setNamaRS(namaRs); 
    }

    public int getKTP() {
        return this.ktp;
    }

    public void tampil() {
        System.out.println("RUMAH SAKIT     : " + namaRs);
        System.out.println("Nomer KTP       : " + ktp);
        System.out.println("Nama Pasien     : " + nama);
        System.out.println("Penyakit Pasien : " + penyakit);
        System.out.println("nomer Kamar     : " + noKamar);
    }
}

// Subclass Dokter
class Dokter extends RumahSakit {
    public String nama;
    public String spesialis;

    public void setData(String nama, String spesialis, String namaRs) {
        this.nama = nama;
        this.spesialis = spesialis;
        setNamaRS(namaRs); 
    }

    public void tampil() {
        System.out.println("Nama Dokter     : " + nama);
        System.out.println("Spesialis       : " + spesialis);
    }
}

// KELEAS UTAMA (Sudah diubah menjadi Pendataan)
public class Pendataan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Perbaikan sintaksis deklarasi array [new Pasien[100]]
        Pasien[] daftarPasien = new Pasien[100];
        Dokter[] daftarDokter = new Dokter[100];
        int jumlahData = 0;
        
        int pilihan = 0;
        
        while (pilihan != 4) {
            System.out.println("1.input");
            System.out.println("2.update");
            System.out.println("3.view");
            System.out.println("4.exit");
            System.out.print("pilihan : ");
            pilihan = input.nextInt();
            input.nextLine(); 
            
            switch (pilihan) {
                case 1: 
                    if (jumlahData < 100) {
                        daftarPasien[jumlahData] = new Pasien();
                        daftarDokter[jumlahData] = new Dokter();
                        
                        System.out.print("Masukkan Nama Rumah Sakit: ");
                        String rs = input.nextLine();
                        System.out.print("Masukkan Nomer KTP       : ");
                        int ktp = input.nextInt();
                        input.nextLine();
                        System.out.print("Masukkan Nama Pasien     : ");
                        String namaPasien = input.nextLine();
                        System.out.print("Masukkan Penyakit Pasien : ");
                        String penyakit = input.nextLine();
                        System.out.print("Masukkan nomer Kamar     : ");
                        String kamar = input.nextLine();
                        System.out.print("Masukkan Nama Dokter     : ");
                        String namaDokter = input.nextLine();
                        System.out.print("Masukkan Spesialis       : ");
                        String spesialis = input.nextLine();
                        
                        daftarPasien[jumlahData].setData(namaPasien, penyakit, kamar, ktp, rs);
                        daftarDokter[jumlahData].setData(namaDokter, spesialis, rs);
                        
                        jumlahData++;
                    } else {
                        System.out.println("Array penuh!");
                    }
                    break;
                    
                case 2: 
                    System.out.print("Masukkan nomor KTP data yang ingin diupdate: ");
                    int cariKtp = input.nextInt();
                    input.nextLine();
                    
                    int indeksDitemukan = -1;
                    for (int i = 0; i < jumlahData; i++) {
                        if (daftarPasien[i].getKTP() == cariKtp) {
                            indeksDitemukan = i;
                            break;
                        }
                    }
                    
                    if (indeksDitemukan != -1) {
                        System.out.println("\n--- Mengedit Data KTP: " + cariKtp + " ---");
                        System.out.print("Masukkan Nama Rumah Sakit Baru: ");
                        String rsBaru = input.nextLine();
                        System.out.print("Masukkan Nama Pasien Baru     : ");
                        String namaPasienBaru = input.nextLine();
                        System.out.print("Masukkan Penyakit Pasien Baru : ");
                        String penyakitBaru = input.nextLine();
                        System.out.print("Masukkan nomer Kamar Baru     : ");
                        String kamarBaru = input.nextLine();
                        System.out.print("Masukkan Nama Dokter Baru     : ");
                        String namaDokterBaru = input.nextLine();
                        System.out.print("Masukkan Spesialis Baru       : ");
                        String spesialisBaru = input.nextLine();
                        
                        daftarPasien[indeksDitemukan].setData(namaPasienBaru, penyakitBaru, kamarBaru, cariKtp, rsBaru);
                        daftarDokter[indeksDitemukan].setData(namaDokterBaru, spesialisBaru, rsBaru);
                        System.out.println("Data berhasil diperbarui!\n");
                    } else {
                        System.out.println("Data dengan nomor KTP tersebut tidak ditemukan.\n");
                    }
                    break;
                    
                case 3: 
                    if (jumlahData == 0) {
                        System.out.println("Belum ada data pasien.");
                    } else {
                        for (int i = 0; i < jumlahData; i++) {
                            System.out.println("---" + (i + 1) + "---");
                            daftarPasien[i].tampil();
                            daftarDokter[i].tampil();
                        }
                    }
                    System.out.println();
                    break;
                    
                case 4: 
                    System.out.println("Keluar dari program.");
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        input.close();
    }
}
