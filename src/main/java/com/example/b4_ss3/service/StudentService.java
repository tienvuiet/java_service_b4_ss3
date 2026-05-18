package com.example.b4_ss3.service;

import com.example.b4_ss3.model.entity.SinhVien;

import java.util.List;

public interface StudentService {
    List<SinhVien> getSinhVien();
    SinhVien getSinhVienById(Long svId);
    SinhVien insertSinhVien(SinhVien sinhVien);
    SinhVien updateSinhVien(Long id, SinhVien sinhVien);
    Boolean  deleteSinhVienId(Long id);
    List<SinhVien> getSinhVienByName(String sinhVienName);
}
