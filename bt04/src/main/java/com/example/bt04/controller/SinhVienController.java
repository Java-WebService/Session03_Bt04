package com.example.bt04.controller;

import com.example.bt04.entities.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/sinhvien")
public class SinhVienController {

    @GetMapping(
            produces = {
            "application/json",
            "application/xml"
        }
    )
    public List<SinhVien> getAllSinhVien(){
        List<SinhVien> list = new ArrayList<>();

        list.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        list.add(new SinhVien("SV002", "Tran Thi B", 7.8));
        list.add(new SinhVien("SV003", "Le Van C", 9.1));

        return list;
    }
}
