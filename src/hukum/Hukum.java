package hukum;

import java.util.ArrayList;
import ui.frameUtama; 

/**
 *
 * @author acer
 */
public class Hukum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        /*panitera uji = new panitera(1, "8901234", "Naima", "Panitera Pengganti", "Jl. Adyaksa No. 5", "1998-12-12", "Banjarmasin");
        uji.setNama("Naima, S.H.");
        uji.setJabatan("Panitera Muda Pidana");
        uji.setAlamat("Jl. Sultan Adam No. 45");
        
        System.out.println("=== DATA UJI PANITERA ===");
        System.out.println("Nama    : " + uji.getNama());
        System.out.println("NIP     : " + uji.getNip_panitera());
        System.out.println("Jabatan : " + uji.getJabatan());
        System.out.println();

        
        /*String dataRuangan[] = new String[5];
        dataRuangan[0] = "Ruang Sidang Utama";
        dataRuangan[1] = "Ruang Cakra";
        dataRuangan[2] = "Ruang Kartika";
        dataRuangan[3] = "Ruang Tirta";
        dataRuangan[4] = "Ruang Garuda";
        
        System.out.println("=== DATA ARRAY RUANGAN ===");
        System.out.println("Jumlah Ruangan : " + dataRuangan.length);
        System.out.println("Ruangan Indeks 4: " + dataRuangan[4]);
        System.out.println();

        
        ArrayList<String> jamSidang = new ArrayList<>();
        ArrayList<String> agendaSidang = new ArrayList<>();
        
        jamSidang.add("09:00:00"); 
        jamSidang.add("10:30:00"); 
        jamSidang.add("13:00:00"); 
        jamSidang.add("14:30:00"); 

        agendaSidang.add("Pembacaan Dakwaan");
        agendaSidang.add("Eksepsi");
        agendaSidang.add("Pemeriksaan Saksi");
        agendaSidang.add("Pembacaan Putusan");
        
        jamSidang.remove(1); 
        
        System.out.println("=== DATA ARRAYLIST JADWAL ===");
        System.out.println("Daftar Jam Sidang    : " + jamSidang);
        System.out.println("Jam pada indeks ke-2 : " + jamSidang.get(2)); 
        System.out.println("Daftar Agenda Sidang : " + agendaSidang);
        System.out.println();*/
        
       
        new frameUtama().setVisible(true);
    }
}