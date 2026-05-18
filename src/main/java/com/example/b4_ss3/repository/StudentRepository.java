package com.example.b4_ss3.repository;

import com.example.b4_ss3.model.entity.SinhVien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<SinhVien, Long> {

}
