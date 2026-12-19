package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopServiceTest {
    private LaptopService sv;
    @BeforeEach
    void setUp(){
        sv = new LaptopService();
        sv.themLaptop(new Laptop("AA1","ABC","Lenovo",16,20000.0f));
    }
    @Test
    public void Test1(){
        Laptop laptop = new Laptop("AA1","ABC","Lenovo",4,10000.0f);
    }
    @Test
    public void Test2(){
        Laptop laptop = new Laptop("AA1","ABC","Lenovo",64,10000.0f);
    }
    @Test
    public void Test3(){
        Laptop laptop = new Laptop("AA1","ABC","Lenovo",8,10000.0f);
    }
    @Test
    public void Test4(){
        Laptop laptop = new Laptop("AA1","ABC","Lenovo",60,10000.0f);
    }
    @Test
    public void Test5(){
        Laptop laptop = new Laptop("AA1","ABC","Lenovo",128,10000.0f);
        assertThrows(IllegalArgumentException.class,()-> sv.suaLaptop(laptop));
    }
}