package com.example.TH07432_THI;

import java.util.*;

public class LapTopService {
    private final List<LapTop> dsLapTop = new ArrayList<>();

    private boolean laChuoiRong(String s){
        return s == null || s.trim().isEmpty();
    }

    //validate:
    private void validate(LapTop lt){
        if(lt == null){
            throw new IllegalArgumentException("LapTop khong duoc null");
        }

        if(laChuoiRong(lt.getMa()) || laChuoiRong(lt.getTen())
        || laChuoiRong(lt.getHang())){
            throw new IllegalArgumentException("Ma, ten, hang khong duoc de trong!");
        }

        if(lt.getRam() < 4 || lt.getRam() > 64){
            throw new IllegalArgumentException("Ram phai nam trong khoang 4-64!");
        }

        if(lt.getGia() <= 0.0f){
            throw new IllegalArgumentException("Gia phai lon hon 0!");
        }
    }

    public boolean themLT(LapTop lt){
        validate(lt);
        for (LapTop item: dsLapTop){
            if(item.getMa().equals(lt.getMa())){
                throw new IllegalArgumentException("Ma lapTop da ton tai!");
            }
        }
        dsLapTop.add(lt);
        return true;
    }

    public boolean suaLT(LapTop lt){
        validate(lt);
        for (LapTop item: dsLapTop){
            if(item.getMa().equals(lt.getMa())){
                item.setTen(lt.getTen());
                item.setHang(lt.getHang());
                item.setRam(lt.getRam());
                item.setGia(lt.getGia());
                return true;
            }
        }
        throw new IllegalArgumentException("Ma lapTop khong ton tai!");
    }
}
