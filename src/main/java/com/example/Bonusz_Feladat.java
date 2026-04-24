package com.example;

public class Bonusz_Feladat {
    public static String minosites(int pontszam) {
        if (pontszam > 80) {
        return "Jeles";
        } else if (pontszam > 60) {
        return "Jó";
        } else {
        return "Megfelelt";
        }
    }

}