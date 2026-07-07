package hukum;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class panitera {

    private String id, nip, nama, jabatan, alamat, tglLahir, tmptLahir;
    
    private ArrayList<String> dataId;
    private ArrayList<String> dataNip;
    private ArrayList<String> dataNama;
    private ArrayList<String> dataJabatan;
    private ArrayList<String> dataAlamat;
    private ArrayList<String> dataTglLahir;
    private ArrayList<String> dataTmptLahir;

    public panitera() {
        this.dataId = new ArrayList<>();
        this.dataNip = new ArrayList<>();
        this.dataNama = new ArrayList<>();
        this.dataJabatan = new ArrayList<>();
        this.dataAlamat = new ArrayList<>();
        this.dataTglLahir = new ArrayList<>();
        this.dataTmptLahir = new ArrayList<>();
    } // Konstruktor 1

    public panitera(String id, String nip, String nama, String jabatan, String alamat, String tglLahir, String tmptLahir) {
        this.id = id;
        this.nip = nip;
        this.nama = nama;
        this.jabatan = jabatan;
        this.alamat = alamat;
        this.tglLahir = tglLahir;
        this.tmptLahir = tmptLahir;
        this.dataId = new ArrayList<>();
        this.dataNip = new ArrayList<>();
        this.dataNama = new ArrayList<>();
        this.dataJabatan = new ArrayList<>();
        this.dataAlamat = new ArrayList<>();
        this.dataTglLahir = new ArrayList<>();
        this.dataTmptLahir = new ArrayList<>();
    }
    
    public void inputDataIDPanitera(String isi) {
        this.dataId.add(isi);
    }
    public void inputDataNIP(String isi) {
        this.dataNip.add(isi);
    }
    public void inputDataNama(String isi) {
        this.dataNama.add(isi);
    }
    public void inputDataJabatan(String isi) {
        this.dataJabatan.add(isi);
    }
    public void inputDataAlamat(String isi) {
        this.dataAlamat.add(isi);
    }
    public void inputDataTanggalLahir(String isi) {
        this.dataTglLahir.add(isi);
    }
    public void inputDataTempatLahir(String isi) {
        this.dataTmptLahir.add(isi);
    }

    public ArrayList<String> listDataIDPanitera() {
        return this.dataId;
    }
    public ArrayList<String> listDataNIP() {
        return this.dataNip;
    }
    public ArrayList<String> listDataNama() {
        return this.dataNama;
    }
    public ArrayList<String> listDataJabatan() {
        return this.dataJabatan;
    }
    public ArrayList<String> listDataAlamat() {
        return this.dataAlamat;
    }
    public ArrayList<String> listDataTanggalLahir() {
        return this.dataTglLahir;
    }
    public ArrayList<String> listDataTempatLahir() {
        return this.dataTmptLahir;
    }

    public String getId() { 
        return this.id; 
    }
    
    public String getNip() { 
        return this.nip; 
    }
    
    public String getNama() { 
        return this.nama; 
    }
    
    public String getJabatan() { 
        return this.jabatan; 
    }
    public String getAlamat() { 
        return this.alamat; 
    }
    
    public String getTglLahir() { 
        return this.tglLahir; 
    }
    
    public String getTmptLahir() { 
        return this.tmptLahir; 
    }

    
    public void setId(String id) { 
        this.id = id; 
    }
    public void setNip(String nip) { 
        this.nip = nip; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }
    public void setJabatan(String jabatan) { 
        this.jabatan = jabatan; 
    }
    public void setAlamat(String alamat) { 
        this.alamat = alamat; 
    }
    public void setTglLahir(String tglLahir) { 
        this.tglLahir = tglLahir; 
    }
    public void setTmptLahir(String tmptLahir) { 
        this.tmptLahir = tmptLahir; 
    }
    

    public void cekData() {
        String pesan = listDataIDPanitera()+"\n"+listDataNIP()+"\n"+listDataNama()+"\n"+listDataJabatan()+"\n"+listDataAlamat()+"\n"+listDataTanggalLahir()+"\n"+listDataTempatLahir();
        JOptionPane.showMessageDialog(null, pesan);
    }
    

    public int getIndexArray(String idPanitera) {
        int i = this.dataId.indexOf(idPanitera);
        if (i < 0) {
           // JOptionPane.showMessageDialog(null, "Data tidak ditemukan!");
            i = -1;
        }
        return i;
    }
    

    public void ubahDataArray(String id, String nip, String nama, String jabatan, String alamat, String tglLahir, String tmptLahir) {
        int i = getIndexArray(id);
        if (i != -1) {
            this.dataId.remove(i);
            this.dataNip.remove(i);
            this.dataNama.remove(i);
            this.dataJabatan.remove(i);
            this.dataAlamat.remove(i);
            this.dataTglLahir.remove(i);
            this.dataTmptLahir.remove(i);
            inputDataIDPanitera(id);
            inputDataNIP(nip);
            inputDataNama(nama);
            inputDataJabatan(jabatan);
            inputDataAlamat(alamat);
            inputDataTanggalLahir(tglLahir);
            inputDataTempatLahir(tmptLahir);
        }
    }

    public void hapusDataArray(String idPanitera) {
        int i = getIndexArray(idPanitera);
        if (i != -1) {
            this.dataId.remove(i);
            this.dataNip.remove(i);
            this.dataNama.remove(i);
            this.dataJabatan.remove(i);
            this.dataAlamat.remove(i);
            this.dataTglLahir.remove(i);
            this.dataTmptLahir.remove(i);
        }
    }
}