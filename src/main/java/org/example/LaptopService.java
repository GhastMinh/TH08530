package org.example;

import java.util.ArrayList;
import java.util.List;

public class LaptopService {
    List<Laptop> list = new ArrayList<>();
    public void themLaptop(Laptop lp){
        list.add(lp);
    }
    public void suaLaptop(Laptop lpMoi){
        if(lpMoi == null){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(lpMoi.getTen() == null || lpMoi.getTen().trim().isEmpty() || lpMoi.getMa() == null || lpMoi.getMa().trim().isEmpty() || lpMoi.getHang() == null || lpMoi.getHang().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(lpMoi.getRam() < 4 || lpMoi.getRam() > 64){
            throw new IllegalArgumentException("Ram chi co khoang 4-64GB");
        }
        for (Laptop lp : list){
            if(lp.getMa().equals(lpMoi.getMa())){
                throw new IllegalArgumentException("Laptop bi trung");
            }
        }
    }
}