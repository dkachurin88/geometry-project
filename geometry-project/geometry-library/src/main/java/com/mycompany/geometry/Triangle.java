package com.mycompany.geometry;

public class Triangle {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = Math.sqrt(sideA * sideA + sideB * sideB);
    }

    public double calculateArea() {
        return (sideA * sideB) / 2;
    }

    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    public double getSideA() { return sideA; }
    public void setSideA(double sideA) { this.sideA = sideA; }
    public double getSideB() { return sideB; }
    public void setSideB(double sideB) { this.sideB = sideB; }
    public double getSideC() { return sideC; }
}