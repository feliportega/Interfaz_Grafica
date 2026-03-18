package com.naruto.interfazgrafica1.model;

public class Tematica {
    private String fecha;
    private String resultado;
    private String estudiante;
    private String laboratorio;
    private int cod;

    public Tematica(String fecha, String resultado, String estudiante, String laboratorio){
        this.fecha=fecha;
        this.resultado=resultado;
        this.estudiante=estudiante;
        this.laboratorio=laboratorio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    @Override
    public String toString() {
        return "Tematica{" +
                "fecha='" + fecha + '\'' +
                ", resultado='" + resultado + '\'' +
                ", estudiante='" + estudiante + '\'' +
                ", laboratorio='" + laboratorio + '\'' +
                '}';
    }

    public Tematica() {
    }
}



