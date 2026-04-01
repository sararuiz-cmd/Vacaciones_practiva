package models;

import javax.swing.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class Notas {
    /*
    En una institución educativa, los docentes requieren un sistema que les permita gestionar de manera eficiente las calificaciones de sus estudiantes...

El sistema debe permitir al docente ingresar múltiples notas utilizando una estructura repetitiva, permitiendo agregar datos hasta finalizar el proceso.

Una vez finalizado el ingreso de datos, se calculará el promedio y el estado académico del estudiante.

Finalmente, el sistema mostrará un resumen completo del estudiante y sus resultados.
     */
    private String nombre;
    private List<Double> nota;
    private String asignatura;
    private int cortes;

    public Notas(String asignatura, String nombre, int cortes) {
        this.asignatura = asignatura;
        this.nombre = nombre;
        this.cortes = cortes;
        this.nota=new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Double> getNota() {
        return nota;
    }

    public void setNota(List<Double> nota) {
        this.nota = nota;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public int getCortes() {
        return cortes;
    }

    public void setCortes(int cortes) {
        this.cortes = cortes;
    }

    @Override
    public String toString() {
        return "Notas{" +
                "nombre='" + nombre + '\'' +
                ", nota=" + nota +
                ", asignatura='" + asignatura + '\'' +
                ", cortes=" + cortes +
                '}';
    }
    public double promedio(){
        double suma=0;
        for (int i = 0; i <nota.size() ; i++) {
            suma+=nota.get(i);
        }
        return suma/nota.size();
    }
    public boolean Estado(){
        double promedio=promedio();
        if(promedio>=70 && promedio<=100){
            return true;
        }else {
            return false;
        }
    }
    public void agregarnota(double calificaciones){
        nota.add(calificaciones);
    }
}
