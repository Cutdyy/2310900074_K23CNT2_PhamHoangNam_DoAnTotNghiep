package com.phn.daiphong.controller;

import com.phn.daiphong.model.Phn_GopY;
import com.phn.daiphong.repository.Phn_GopYRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class Phn_LienHeController {

    private final Phn_GopYRepository phn_gopYRepository;

    public Phn_LienHeController(Phn_GopYRepository phn_gopYRepository) {
        this.phn_gopYRepository = phn_gopYRepository;
    }

    @GetMapping("/Phn_LienHe")
    public String Phn_ShowLienHe(Model phn_model) {
        phn_model.addAttribute("phn_gopY", new Phn_GopY());
        phn_model.addAttribute("phn_danhSachGopY", phn_gopYRepository.Phn_LayDanhSachMoiNhat());
        return "Phn_LienHe";
    }

    @PostMapping("/Phn_LienHe")
    public String Phn_GuiGopY(@ModelAttribute("phn_gopY") Phn_GopY phn_gopY, RedirectAttributes phn_redirect) {
        if (phn_gopY.getPhn_hoTen() == null || phn_gopY.getPhn_hoTen().trim().isEmpty()
                || phn_gopY.getPhn_noiDung() == null || phn_gopY.getPhn_noiDung().trim().isEmpty()) {
            phn_redirect.addFlashAttribute("phn_thongBaoLoi", "Vui lòng nhập đầy đủ họ tên và nội dung góp ý.");
            return "redirect:/Phn_LienHe";
        }

        phn_gopY.setPhn_hoTen(phn_gopY.getPhn_hoTen().trim());
        phn_gopY.setPhn_noiDung(phn_gopY.getPhn_noiDung().trim());
        if (phn_gopY.getPhn_email() != null) {
            phn_gopY.setPhn_email(phn_gopY.getPhn_email().trim());
        }
        if (phn_gopY.getPhn_loai() == null || phn_gopY.getPhn_loai().isEmpty()) {
            phn_gopY.setPhn_loai("Góp ý lối chơi");
        }
        if (phn_gopY.getPhn_danhGia() < 1 || phn_gopY.getPhn_danhGia() > 5) {
            phn_gopY.setPhn_danhGia(5);
        }

        String phn_thoiGian = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        phn_gopY.setPhn_ngayGui(phn_thoiGian);

        phn_gopYRepository.save(phn_gopY);
        phn_redirect.addFlashAttribute("phn_thongBaoThanhCong", "Cảm ơn bạn đã gửi góp ý cho dự án Đại Phong!");
        return "redirect:/Phn_LienHe";
    }
}