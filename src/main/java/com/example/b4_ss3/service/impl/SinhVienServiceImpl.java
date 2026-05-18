package com.example.b4_ss3.service.impl;

import com.example.b4_ss3.model.entity.SinhVien;
import com.example.b4_ss3.repository.StudentRepository;
import com.example.b4_ss3.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class SinhVienServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    @Override
    public List<SinhVien> getSinhVien() {
        return studentRepository.findAll();
    }

    @Override
    public SinhVien getSinhVienById(Long svId) {
        return studentRepository.findById(svId).orElseThrow(() ->  new NoSuchElementException("Khong ton tai id"));
    }

    @Override
    public SinhVien insertSinhVien(SinhVien sinhVien) {
        return studentRepository.save(sinhVien);
    }

    @Override
    public SinhVien updateSinhVien(Long id, SinhVien sinhVien) {
        studentRepository.findById(id).orElseThrow(() ->  new NoSuchElementException("Khong ton tai id"));
        sinhVien.setMaSV(id);
        return  studentRepository.save(sinhVien);
    }

    @Override
    public Boolean deleteSinhVienId(Long id) {
        studentRepository.findById(id).orElseThrow(() ->  new NoSuchElementException("Khong ton tai id"));
        studentRepository.deleteById(id);
        return true;
    }

    @Override
    public List<SinhVien> getSinhVienByName(String sinhVienName) {
        return List.of();
    }
}
