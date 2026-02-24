/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asignaturas;

/**
 *
 * @author fercho
 */
public class Asignatura {

    private int codigo;
    private String nombre;
    private int semestre;
    private int creditos;

    public Asignatura(int codigo, String nombre, int semestre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.semestre = semestre;
        this.creditos = creditos;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSemestre() {
        return semestre;
    }

    public int getCreditos() {
        return creditos;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | Semestre: " + semestre + " | Créditos: " + creditos;
    }
}
