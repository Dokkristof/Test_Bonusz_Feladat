package com.example;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Bonusz_Feladat_Test {

    @Test
    public void teszt45Pont() {
    String eredmeny = Bonusz_Feladat.minosites(45);
    Assert.assertEquals(eredmeny, "Megfelelt"); 
    }

     @Test
    public void teszt60Pont() {
        String eredmeny = Bonusz_Feladat.minosites(60);
        Assert.assertEquals(eredmeny, "Elégséges");
    }

    @Test
    public void teszt75Pont() {
        String eredmeny = Bonusz_Feladat.minosites(75);
        Assert.assertEquals(eredmeny, "Közepes");
    }

}