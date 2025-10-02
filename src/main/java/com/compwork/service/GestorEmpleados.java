/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.compwork.service;

import com.compwork.model.Empleado;
import com.compwork.model.Departamento;
import java.util.*;
/**
 *
 * @author JULIAN MUÑOZ
 */
public class GestorEmpleados {
    private Map<Integer, Empleado> empleados = new HashMap<>();
    private int nextId = 1;
    private GestorDepartamentos gestorDepartamentos;

    public GestorEmpleados(GestorDepartamentos gd) {
        this.gestorDepartamentos = gd;
    }

    public Empleado crearEmpleado(String nombre, String cargo, double salario, String tipo) {
        Empleado e = new Empleado(nextId++, nombre, cargo, salario, tipo);
        empleados.put(e.getId(), e);
        return e;
    }

    public boolean actualizarEmpleado(int id, String nombre, String cargo, double salario, String tipo) {
        Empleado e = empleados.get(id);
        if (e == null) return false;
        e.setNombre(nombre);
        e.setCargo(cargo);
        e.setSalario(salario);
        e.setTipo(tipo);
        return true;
    }

    public boolean eliminarEmpleado(int id) {
        Empleado e = empleados.remove(id);
        if (e == null) return false;
        Departamento d = e.getDepartamento();
        if (d != null) d.removeEmpleado(e);
        return true;
    }

    public boolean asignarDepartamento(int empId, int deptId) {
        Empleado e = empleados.get(empId);
        Departamento d = gestorDepartamentos.getById(deptId);
        if (e == null || d == null) return false;
        Departamento actual = e.getDepartamento();
        if (actual != null) actual.removeEmpleado(e);
        d.addEmpleado(e);
        return true;
    }

    public List<Empleado> listarPorDepartamento(int deptId) {
        Departamento d = gestorDepartamentos.getById(deptId);
        if (d == null) return Collections.emptyList();
        return d.getEmpleados();
    }

    public Empleado getById(int id) { return empleados.get(id); }
    public List<Empleado> listarTodos() { return new ArrayList<>(empleados.values()); }

    public String generarReporteEmpleado(int empId) {
        Empleado e = empleados.get(empId);
        if (e == null) return "Empleado no encontrado";
        StringBuilder sb = new StringBuilder();
        sb.append("Reporte empleado: ").append(e.getNombre()).append("\n");
        sb.append("ID: ").append(e.getId()).append("\n");
        sb.append("Cargo: ").append(e.getCargo()).append("\n");
        sb.append("Salario: ").append(String.format("%.2f", e.getSalario())).append("\n");
        sb.append("Tipo: ").append(e.getTipo()).append("\n");
        sb.append("Departamento: ").append(e.getDepartamento() == null ? "Ninguno" : e.getDepartamento().getNombre()).append("\n");
        sb.append("Promedio evaluaciones: ").append(String.format("%.2f", e.promedioEvaluaciones())).append("\n");
        sb.append("Evaluaciones: ").append(e.getEvaluaciones()).append("\n");
        return sb.toString();
    }

    public String generarReporteDepartamento(int deptId) {
        Departamento d = gestorDepartamentos.getById(deptId);
        if (d == null) return "Departamento no encontrado";
        StringBuilder sb = new StringBuilder();
        sb.append("Reporte departamento: ").append(d.getNombre()).append("\n");
        sb.append("ID: ").append(d.getId()).append("\n");
        sb.append("Empleados:\n");
        for (Empleado e : d.getEmpleados()) {
            sb.append(" - ").append(e.getId()).append(" ").append(e.getNombre())
              .append(" | cargo: ").append(e.getCargo())
              .append(" | promedio eval: ").append(String.format("%.2f", e.promedioEvaluaciones())).append("\n");
        }
        return sb.toString();
    }
}