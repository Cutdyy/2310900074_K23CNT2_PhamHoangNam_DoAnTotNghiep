package com.phn.daiphong.repository;

import com.phn.daiphong.model.Phn_GopY;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Phn_GopYRepository extends JpaRepository<Phn_GopY, Long> {

    @Query("SELECT g FROM Phn_GopY g ORDER BY g.phn_id DESC")
    List<Phn_GopY> Phn_LayDanhSachMoiNhat();
}