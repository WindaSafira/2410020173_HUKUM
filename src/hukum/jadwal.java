package hukum;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class jadwal {

    private String IDJadwal , IDPerkara, IDPanitera, TanggalSidang, JamSidang, Ruangan, Agenda;
    
    private ArrayList<String> dataIDJadwal;
    private ArrayList<String> dataIDPerkara;
    private ArrayList<String> dataIDPanitera;
    private ArrayList<String> dataTanggalSidang;
    private ArrayList<String> dataJamSidang;
    private ArrayList<String> dataRuangan;
    private ArrayList<String> dataAgenda;

    public jadwal() {
        this.dataIDJadwal = new ArrayList<>();
        this.dataIDPerkara = new ArrayList<>();
        this.dataIDPanitera = new ArrayList<>();
        this.dataTanggalSidang = new ArrayList<>();
        this.dataJamSidang = new ArrayList<>();
        this.dataRuangan = new ArrayList<>();
        this.dataAgenda = new ArrayList<>();
    } // Konstruktor 1

    public jadwal(String IDJadwal, String IDPerkara, String IDPanitera, String TanggalSidang, String JamSidang, String Ruangan, String Agenda) {
        this.IDJadwal = IDJadwal;
        this.IDPerkara = IDPerkara;
        this.IDPanitera = IDPanitera;
        this.TanggalSidang = TanggalSidang;
        this.JamSidang = JamSidang;
        this.Ruangan = Ruangan;
        this.Agenda = Agenda;
        this.dataIDJadwal = new ArrayList<>();
        this.dataIDPerkara = new ArrayList<>();
        this.dataIDPanitera = new ArrayList<>();
        this.dataTanggalSidang = new ArrayList<>();
        this.dataJamSidang = new ArrayList<>();
        this.dataRuangan= new ArrayList<>();
        this.dataAgenda = new ArrayList<>();
    }
    
    public void inputDataIDJadwal(String isi) {
        this.dataIDJadwal.add(isi);
    }
    public void inputDataIDPerkara(String isi) {
        this.dataIDPerkara.add(isi);
    }
    public void inputDataIDPanitera(String isi) {
        this.dataIDPanitera.add(isi);
    }
    public void inputDataTanggalSidang(String isi) {
        this.dataTanggalSidang.add(isi);
    }
    public void inputDataJamSidang(String isi) {
        this.dataJamSidang.add(isi);
    }
    public void inputDataRuangan(String isi) {
        this.dataRuangan.add(isi);
    }
    public void inputDataAgenda(String isi) {
        this.dataAgenda.add(isi);
    }

    public ArrayList<String> listDataIDJadwal() {
        return this.dataIDJadwal;
    }
    public ArrayList<String> listDataIDPerkara() {
        return this.dataIDPerkara;
    }
    public ArrayList<String> listDataIDPanitera() {
        return this.dataIDPanitera;
    }
    public ArrayList<String> listDataTanggalSidang() {
        return this.dataTanggalSidang;
    }
    public ArrayList<String> listDataJamSidang() {
        return this.dataJamSidang;
    }
    public ArrayList<String> listDataRuangan() {
        return this.dataRuangan;
    }
    public ArrayList<String> listDataAgenda() {
        return this.dataAgenda;
    }

    public String getIDJadwal() { 
        return this.IDJadwal; 
    }
    
    public String getIDPerkara() { 
        return this.IDPerkara; 
    }
    
    public String getIDPanitera() { 
        return this.IDPanitera; 
    }
    
    public String getTanggalSidang() { 
        return this.TanggalSidang; 
    }
    public String getJamSidang() { 
        return this.JamSidang; 
    }
    
    public String getRuangan() { 
        return this.Ruangan; 
    }
    
    public String getAgenda() { 
        return this.Agenda; 
    }

    
    public void setIDJadwal(String IDJadwal) { 
        this.IDJadwal = IDJadwal; 
    }
    public void setIDPerkara(String IDPerkara) {
        this.IDPerkara = IDPerkara; 
    }
    public void setIDPanitera (String IDPanitera) {
        this.IDPanitera = IDPanitera;
    }
    public void setTanggalSidang(String TanggalSidang) { 
        this.TanggalSidang = TanggalSidang; 
    }
    public void setJamSidang(String JamSidang) { 
        this.JamSidang = JamSidang; 
    }
    public void setAgenda(String Agenda) { 
        this.Agenda = Agenda; 
    }
    public void setRuangan(String Ruangan) { 
        this.Ruangan = Ruangan; 
    }
    

    public void cekData() {
        String pesan = listDataIDJadwal()+"\n"+listDataIDPerkara()+"\n"+listDataIDPanitera()+"\n"+listDataTanggalSidang()+"\n"+listDataJamSidang()+"\n"+listDataRuangan()+"\n"+listDataAgenda();
        JOptionPane.showMessageDialog(null, pesan);
    }
    

    public int getIndexArray(String IDJadwal) {
        int i = this.dataIDJadwal.indexOf(IDJadwal);
        if (i < 0) {
           // JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
            i = -1;
        }
        return i;
    }
    

    public void ubahDataArray(String IDJadwal, String IDPerkara, String IDPanitera, String TanggalSidang, String JamSidang, String Ruangan, String Agenda) {
        int i = getIndexArray(IDJadwal);
        if (i != -1) {
            this.dataIDJadwal.remove(i);
            this.dataIDPerkara.remove(i);
            this.dataIDPanitera.remove(i);
            this.dataTanggalSidang.remove(i);
            this.dataJamSidang.remove(i);
            this.dataRuangan.remove(i);
            this.dataAgenda.remove(i);
            inputDataIDJadwal(IDJadwal);
            inputDataIDPerkara(IDPerkara);
            inputDataIDPanitera(IDPanitera);
            inputDataTanggalSidang(TanggalSidang);
            inputDataJamSidang(JamSidang);
            inputDataRuangan(Ruangan);
            inputDataAgenda(Agenda);
        }
    }

    public void hapusDataArray(String idPanitera) {
        int i = getIndexArray(idPanitera);
        if (i != -1) {
            this.dataIDJadwal.remove(i);
            this.dataIDPerkara.remove(i);
            this.dataIDPanitera.remove(i);
            this.dataTanggalSidang.remove(i);
            this.dataJamSidang.remove(i);
            this.dataRuangan.remove(i);
            this.dataAgenda.remove(i);
        }
    }
}