package org.example;

import com.sun.jdi.connect.Connector;

import java.util.stream.Stream;

public class Calculator {

    private int angka1;
    private int angka2;

    public int penjumlahan(){
        return angka1 + angka2;
    }
    public int pengurangan(){
        return angka1 - angka2;
    }

    public boolean cekEven(int number){return number%2==0; }

    public void setAngka1(int angka1) {
        this.angka1 = angka1;
    }

    public void setAngka2(int angka2) {
        this.angka2 = angka2;
    }

    public int getAngka2() {
        return angka2;
    }

    public int getAngka1() {
        return angka1;
    }



}
