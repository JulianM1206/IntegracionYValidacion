/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.compwork.app;

import com.compwork.model.*;
import com.compwork.service.*;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author JULIAN MUÑOZ
 */
public class Main {
    public static void main(String[] args) {
        GestorDepartamentos gd = new GestorDepartamentos();
        GestorEmpleados ge = new GestorEmpleados(gd);
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\nCompuWork - Sistema");
            System.out.println("1 Crear departamento");
            System.out.println("2 Listar departamentos");
            System.out.println("3 Crear empleado");
            System.out.println("4 Listar empleados");
            System.out.println("5 Asignar empleado a departamento");
            System.out.println("6 Agregar evaluacion a empleado");
            System.out.println("7 Generar reporte empleado");
            System.out.println("8 Generar reporte departamento");
            System.out.println("9 Eliminar empleado");
            System.out.println("10 Eliminar departamento");
            System.out.println("0 Salir");
            System.out.print("Opcion: ");
            int op;
            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (Exception ex) {
                System.out.println("Opcion no valida");
                continue;
            }
            switch (op) {
                case 1:
                    System.out.print("Nombre departamento: ");
                    String nombre = sc.nextLine();
                    Departamento d = gd.crearDepartamento(nombre);
                    System.out.println("Creado: " + d);
                    break;
                case 2:
                    List<Departamento> deps = gd.listar();
                    System.out.println("Departamentos:");
                    for (Departamento dep : deps) System.out.println(dep);
                    break;
                case 3:
                    System.out.print("Nombre empleado: ");
                    String nomb = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();
                    System.out.print("Salario: ");
                    double sal;
                    try { sal = Double.parseDouble(sc.nextLine()); } catch (Exception ex) { sal = 0; }
                    System.out.print("Tipo (Permanente/Temporal): ");
                    String tipo = sc.nextLine();
                    Empleado e = ge.crearEmpleado(nomb, cargo, sal, tipo);
                    System.out.println("Creado: " + e);
                    break;
                case 4:
                    List<Empleado> emps = ge.listarTodos();
                    System.out.println("Empleados:");
                    for (Empleado emp : emps) System.out.println(emp);
                    break;
                case 5:
                    System.out.print("ID empleado: ");
                    int idEmp = Integer.parseInt(sc.nextLine());
                    System.out.print("ID departamento: ");
                    int idDep = Integer.parseInt(sc.nextLine());
                    boolean ok = ge.asignarDepartamento(idEmp, idDep);
                    System.out.println(ok? "Asignado correctamente" : "Error al asignar");
                    break;
                case 6:
                    System.out.print("ID empleado: ");
                    int idE = Integer.parseInt(sc.nextLine());
                    System.out.print("Puntaje evaluacion (0-100): ");
                    double p = Double.parseDouble(sc.nextLine());
                    Empleado emp = ge.getById(idE);
                    if (emp != null) { emp.addEvaluacion(p); System.out.println("Evaluacion agregada"); } else System.out.println("Empleado no encontrado");
                    break;
                case 7:
                    System.out.print("ID empleado: ");
                    int idRep = Integer.parseInt(sc.nextLine());
                    System.out.println(ge.generarReporteEmpleado(idRep));
                    break;
                case 8:
                    System.out.print("ID departamento: ");
                    int idRepD = Integer.parseInt(sc.nextLine());
                    System.out.println(ge.generarReporteDepartamento(idRepD));
                    break;
                case 9:
                    System.out.print("ID empleado: ");
                    int idDelEmp = Integer.parseInt(sc.nextLine());
                    boolean delE = ge.eliminarEmpleado(idDelEmp);
                    System.out.println(delE? "Empleado eliminado" : "No se pudo eliminar");
                    break;
                case 10:
                    System.out.print("ID departamento: ");
                    int idDelDep = Integer.parseInt(sc.nextLine());
                    boolean delD = gd.eliminarDepartamento(idDelDep);
                    System.out.println(delD? "Departamento eliminado" : "No se pudo eliminar");
                    break;
                case 0:
                    salir = true; break;
                default:
                    System.out.println("Opcion no valida");
            }
        }
        sc.close();
    }
}