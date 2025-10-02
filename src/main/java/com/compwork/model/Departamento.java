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
public class Departamento {
    private int id;
    private String nombre;
    private List<Empleado> empleados;

    public Departamento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Empleado> getEmpleados() { return empleados; }

    public void addEmpleado(Empleado e) {
        if (!empleados.contains(e)) {
            empleados.add(e);
        }
        e.setDepartamento(this);
    }

    public void removeEmpleado(Empleado e) {
        empleados.remove(e);
        if (e.getDepartamento() == this) e.setDepartamento(null);
    }

    @Override
    public String toString() {
        return String.format("Departamento{id=%d, nombre='%s'}", id, nombre);
    }
}