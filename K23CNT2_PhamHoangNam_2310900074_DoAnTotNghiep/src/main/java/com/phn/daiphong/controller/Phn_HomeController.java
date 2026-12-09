package com.phn.daiphong.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Phn_HomeController {

    @GetMapping({"/", "/Phn_Index"})
    public String Phn_IndexPage() {
        return "Phn_Index";
    }

    @GetMapping("/Phn_GioiThieu")
    public String Phn_GioiThieuPage() {
        return "Phn_GioiThieu";
    }

    @GetMapping("/Phn_HuongDan")
    public String Phn_HuongDanPage() {
        return "Phn_HuongDan";
    }

    @GetMapping("/Phn_TaiGame")
    public String Phn_TaiGamePage() {
        return "Phn_TaiGame";
    }
}