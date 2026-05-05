package com.app.spring.app1.apptec.models;

public class Alumno {
   private String nombreCompleto;
    private String numeroControl;
    private int semestre;
    private String carrera;
    private double promedio;


    public Alumno(String nombreCompleto, String numeroControl, int semestre, String carrera, double promedio) {
        this.nombreCompleto = nombreCompleto;
        this.numeroControl = numeroControl;
        this.semestre = semestre;
        this.carrera = carrera;
        this.promedio = promedio;
        
    



}
    public String getNombreCompleto() {
        return nombreCompleto;
    }


    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }


    public String getNumeroControl() {
        return numeroControl;
    }


    public void setNumeroControl(String numeroControl) {
        this.numeroControl = numeroControl;
    }


    public int getSemestre() {
        return semestre;
    }


    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }


    public String getCarrera() {
        return carrera;
    }


    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }


    public double getPromedio() {
        return promedio;
    }


    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
}
