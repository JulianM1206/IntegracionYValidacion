/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.compwork.model;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author JULIAN MUÑOZ
 */
public class Empleado {
    private int id;
    private String nombre;
    private String cargo;
    private double salario;
    private String tipo; 
    private Departamento departamento;
    private List<Double> evaluaciones;

    public Empleado(int id, String nombre, String cargo, double salario, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
        this.tipo = tipo;
        this.evaluaciones = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }
    public void addEvaluacion(double score) { evaluaciones.add(score); }
    public List<Double> getEvaluaciones() { return evaluaciones; }

    public double promedioEvaluaciones() {
        if (evaluaciones.isEmpty()) return 0.0;
        double s = 0;
        for (double v : evaluaciones) s += v;
        return s / evaluaciones.size();
    }

    @Override
    public String toString() {
        return String.format("Empleado{id=%d, nombre='%s', cargo='%s', salario=%.2f, tipo='%s', depto=%s}",
            id, nombre, cargo, salario, tipo,
            departamento == null ? "Ninguno" : departamento.getNombre());
    }
}