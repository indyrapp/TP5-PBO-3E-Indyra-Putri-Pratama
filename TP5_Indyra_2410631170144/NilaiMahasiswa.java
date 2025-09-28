/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TP5_Indyra_2410631170144;

/**
 *
 * @author INDYRA
 */
public class NilaiMahasiswa {
   public static String tentukanNilai(double nilaiAkhir) {
        if (nilaiAkhir >= 76) {
            return "A";
        } else if (nilaiAkhir >= 66) {
            return "B";
        } else if (nilaiAkhir >= 56) {
            return "C";
        } else if (nilaiAkhir >= 46) {
            return "D";
        } else {
            return "E";
        }
    }

    public static String tentukanKeterangan(double nilaiAkhir) {
        if (nilaiAkhir >= 76) {
            return "ISTIMEWA";
        } else if (nilaiAkhir >= 66) {
            return "BAIK";
        } else if (nilaiAkhir >= 56) {
            return "CUKUP";
        } else if (nilaiAkhir >= 46) {
            return "KURANG";
        } else {
            return "KURANG SEKALI";
        }
    } 
}
