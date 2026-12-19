package com.example.TH07432_THI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kiemTraMatKhauTest {
        private kiemTraMatKhau kiemTra;

        @BeforeEach
        void setUp(){
            kiemTra = new kiemTraMatKhau();
        }

        //Bien

        @Test
        public void HL_bien8(){
            assertTrue(kiemTra.kiemTraMK("Abchjk12"));
        }

        @Test
        public void HL_bien20(){
            assertTrue(kiemTra.kiemTraMK("Ajkertulorhe12345678"));
        }

        @Test
        public void KHL_bien7(){
            assertFalse(kiemTra.kiemTraMK("Abcko12"));
        }

        @Test
        public void KHL_bien21(){
            assertFalse(kiemTra.kiemTraMK("Aajkmhghijklmnlppyz12"));
        }

        //Phan vung tuong duong

        @Test public void HL_tuongDuong10(){
            assertTrue(kiemTra.kiemTraMK("Aoikogo891"));
        }

        @Test
        public void KHL_thieuChuHoa(){
            assertFalse(kiemTra.kiemTraMK("abcddlk1"));
        }

        @Test public void KHL_thieuChuSo(){
            assertFalse(kiemTra.kiemTraMK("Abgbgg"));
        }

        @Test
        public void KHL_null(){
        assertThrows(IllegalArgumentException.class, ()->kiemTra.kiemTraMK(null));
        }
    }
