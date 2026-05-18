package com.example.b4_ss3.controller;

import com.example.b4_ss3.model.dto.response.ApiDataRespose;
import com.example.b4_ss3.model.entity.SinhVien;
import com.example.b4_ss3.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<ApiDataRespose<List<SinhVien>>> getSinhVien(){
        return new ResponseEntity<>(new ApiDataRespose<>(
                true,
                "lay danh sach sinh vien thanh cong",
                 studentService.getSinhVien(),
                HttpStatus.OK
        ),
        HttpStatus.OK );
    }


    @PostMapping
    public ResponseEntity<ApiDataRespose<SinhVien>> insertSinhVien(
            @RequestBody SinhVien sinhVien
    ){
        return new ResponseEntity<>(
                new ApiDataRespose<>(
                        true,
                        "them moi nhan vien thanh cong",
                        studentService.insertSinhVien(sinhVien),
                        HttpStatus.CREATED
                ),
                HttpStatus.CREATED
        );
    }
}
