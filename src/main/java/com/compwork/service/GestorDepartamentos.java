/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.compwork.service;

import com.compwork.model.Departamento;
import com.compwork.model.Empleado;
import java.util.*;
/**
 *
 * @author JULIAN MUÑOZ
 */
public class GestorDepartamentos {
    private Map<Integer, Departamento> departamentos = new HashMap<>();
    private int nextId = 1;

    public Departamento crearDepartamento(String nombre) {
        Departamento d = new Departamento(nextId++, nombre);
        departamentos.put(d.getId(), d);
        return d;
    }

    public boolean actualizarDepartamento(int id, String nombre) {
        Departamento d = departamentos.get(id);
        if (d == null) return false;
        d.setNombre(nombre);
        return true;
    }

    public boolean eliminarDepartamento(int id) {
        Departamento d = departamentos.remove(id);
        if (d == null) return false;
        // desconectar empleados
        for (Empleado e : new ArrayList<>(d.getEmpleados())) {
            d.removeEmpleado(e);
        }
        return true;
    }

    public Departamento getById(int id) { return departamentos.get(id); }
    public List<Departamento> listar() { return new ArrayList<>(departamentos.values()); }
}