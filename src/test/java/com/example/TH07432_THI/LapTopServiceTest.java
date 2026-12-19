package com.example.TH07432_THI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LapTopServiceTest {
    private LapTopService service;

    @BeforeEach
    public void setUp(){
        service = new LapTopService();
        service.themLT(new LapTop("LT01", "vivobook", "ASUS", 6, 1000.0f));
    }

    //Bien

    @Test
    public void HL_Bien4(){
        assertTrue(service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 4, 1000.0f)));
    }

    @Test
    public void HL_Bien63(){
        assertTrue(service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 63, 1000.0f)));
    }

    @Test
    public void HL_Bien64(){
        assertTrue(service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 64, 1000.0f)));
    }

    @Test
    public void KHL_Bien3(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 3, 1000.0f));});
    }

    @Test
    public void KHL_Bien65(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 65, 1000.0f));});
    }

    //phan vung tuong duong

    @Test
    public void HL_Bien44(){
        assertTrue(service.suaLT(new LapTop("LT01", "vivobook", "ASUS", 44, 1000.0f)));
    }

    @Test
    public void KHL_BienAm1(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT01", "vivobook", "ASUS", -1, 1000.0f));});
    }

    //validate
    @Test
    public void maKhongTT(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT02", "vivobook", "ASUS", 62, 1000.0f));});
    }

    @Test
    public void trongMa(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("", "vivobook", "ASUS", 62, 1000.0f));});
    }

    @Test
    public void trongTen(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT01", "", "ASUS", 62, 1000.0f));});
    }

    @Test
    public void trongHang(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("LT01", "vivobook", "", 62, 1000.0f));});
    }

    @Test
    public void giaBeHon0(){
        assertThrows(IllegalArgumentException.class, ()->
        {service.suaLT(new LapTop("", "vivobook", "ASUS", 62, -1000.0f));});
    }
}