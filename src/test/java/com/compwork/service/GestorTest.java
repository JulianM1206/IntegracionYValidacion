/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.compwork.service;

import com.compwork.model.Departamento;
import com.compwork.model.Empleado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 *
 * @author JULIAN MUÑOZ
 */
public class GestorTest {
    private GestorDepartamentos gd;
    private GestorEmpleados ge;

    @BeforeEach
    public void setup() {
        gd = new GestorDepartamentos();
        ge = new GestorEmpleados(gd);
    }

    @Test
    public void testCrearYListarDepartamento() {
        Departamento d = gd.crearDepartamento("RRHH");
        assertNotNull(d);
        assertEquals("RRHH", gd.getById(d.getId()).getNombre());
    }

    @Test
    public void testCrearEmpleadoAsignarDepartamento() {
        Departamento d = gd.crearDepartamento("TI");
        Empleado e = ge.crearEmpleado("Juan Perez", "Analista", 1500.0, "Permanente");
        assertTrue(ge.asignarDepartamento(e.getId(), d.getId()));
        List<Empleado> list = ge.listarPorDepartamento(d.getId());
        assertEquals(1, list.size());
        assertEquals("Juan Perez", list.get(0).getNombre());
    }

    @Test
    public void testEvaluacionesPromedio() {
        Empleado e = ge.crearEmpleado("Ana Gomez", "Auxiliar", 1200.0, "Temporal");
        e.addEvaluacion(80);
        e.addEvaluacion(90);
        assertEquals(85.0, e.promedioEvaluaciones(), 0.0001);
    }

    @Test
    public void testGenerarReportes() {
        Departamento d = gd.crearDepartamento("Ventas");
        Empleado e = ge.crearEmpleado("Luis R", "Vendedor", 1000, "Permanente");
        ge.asignarDepartamento(e.getId(), d.getId());
        e.addEvaluacion(75);
        String repDept = ge.generarReporteDepartamento(d.getId());
        assertTrue(repDept.contains("Ventas"));
        assertTrue(repDept.contains("Luis R"));
    }
}