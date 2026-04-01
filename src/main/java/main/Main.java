package main;

import models.Notas;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String status="";
        String nombre=JOptionPane.showInputDialog("Bienvenido al sistema de gestion de notas\n" +
                "Ingrese el nombre del estudiante: ");
        String asignatura=JOptionPane.showInputDialog("Ingrese la asigantura");
        int cortes=Integer.parseInt(JOptionPane.showInputDialog("numero de cortes: "));
        Notas datos=new Notas(asignatura,nombre,cortes);
        double grades=0;

        for (int i = 1; i <=cortes ; i++) {
            grades=Double.parseDouble(JOptionPane.showInputDialog("Ingrese calificacion: "+i));
            datos.agregarnota(grades);
        }
        double prom=datos.promedio();
        if(datos.Estado()){
            status+="Aprobado";
        }else {
            status+="Reprobado";
        }
        JOptionPane.showMessageDialog(null,"Resumen: \n"+
                "Nombre: "+datos.getNombre()+"\n"+
                "Asignatura: "+datos.getAsignatura() +"\n"+
                "El promedio es: "+prom+"\n"+
                " Estado: "+status+"\n");
    }
}
