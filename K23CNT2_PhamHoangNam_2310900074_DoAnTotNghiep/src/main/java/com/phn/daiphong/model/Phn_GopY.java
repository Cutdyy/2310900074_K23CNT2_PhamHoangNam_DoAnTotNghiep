package com.phn.daiphong.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "phn_gop_y")
public class Phn_GopY {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long phn_id;

    @Column(name = "phn_ho_ten", nullable = false, length = 150)
    private String phn_hoTen;

    @Column(name = "phn_email", length = 150)
    private String phn_email;

    @Column(name = "phn_loai", nullable = false, length = 100)
    private String phn_loai;

    @Column(name = "phn_danh_gia", nullable = false)
    private int phn_danhGia = 5;

    @Column(name = "phn_noi_dung", nullable = false, columnDefinition = "TEXT")
    private String phn_noiDung;

    @Column(name = "phn_ngay_gui", nullable = false, length = 30)
    private String phn_ngayGui;

    public Phn_GopY() {
    }

    public Long getPhn_id() {
        return phn_id;
    }

    public void setPhn_id(Long phn_id) {
        this.phn_id = phn_id;
    }

    public String getPhn_hoTen() {
        return phn_hoTen;
    }

    public void setPhn_hoTen(String phn_hoTen) {
        this.phn_hoTen = phn_hoTen;
    }

    public String getPhn_email() {
        return phn_email;
    }

    public void setPhn_email(String phn_email) {
        this.phn_email = phn_email;
    }

    public String getPhn_loai() {
        return phn_loai;
    }

    public void setPhn_loai(String phn_loai) {
        this.phn_loai = phn_loai;
    }

    public int getPhn_danhGia() {
        return phn_danhGia;
    }

    public void setPhn_danhGia(int phn_danhGia) {
        this.phn_danhGia = phn_danhGia;
    }

    public String getPhn_noiDung() {
        return phn_noiDung;
    }

    public void setPhn_noiDung(String phn_noiDung) {
        this.phn_noiDung = phn_noiDung;
    }

    public String getPhn_ngayGui() {
        return phn_ngayGui;
    }

    public void setPhn_ngayGui(String phn_ngayGui) {
        this.phn_ngayGui = phn_ngayGui;
    }
}