package com.example.TH07432_THI;

public class kiemTraMatKhau {

        public boolean kiemTraMK(String matKhau){

            if (matKhau == null){
                throw new IllegalArgumentException("Mat khau khong duoc null.");
            }

            if (matKhau.length() < 8 || matKhau.length() > 20){
                return false;
            }

            boolean chuHoa = false;
            boolean chuSo = false;
            for (char c : matKhau.toCharArray()){
                if (c >= 'A' && c <= 'Z'){
                    chuHoa = true;
                }
                if (c >= '0' && c <= '9'){
                    chuSo = true;
                }
            }
            return chuHoa && chuSo;
        }
    }

