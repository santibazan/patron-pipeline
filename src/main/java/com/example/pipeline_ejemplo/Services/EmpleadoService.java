package com.example.pipeline_ejemplo.Services;

import com.example.pipeline_ejemplo.Models.Empleado;

import java.util.List;
import java.util.stream.Collectors;

public class EmpleadoService {
    public List<Empleado> ordenarPorSalarioDesc(List<Empleado> empleados){
        return empleados.stream()
                .sorted((e1, e2) -> Double.compare(e2.getSalario(), e1.getSalario()))
                .collect(Collectors.toList());
    }

    public List<Empleado> ordenarPorSalarioAsce(List<Empleado> empleados){
        return empleados.stream()
                .sorted((e1, e2) -> Double.compare(e1.getSalario(), e2.getSalario()))
                .collect(Collectors.toList());
    }

    public List<Empleado> filtrarPorSectorTecnologia(List<Empleado> empleados) {
        return empleados.stream()
                .filter(e -> e.getSector().equalsIgnoreCase("Tecnologia"))
                .collect(Collectors.toList());
    }

    public List<Empleado> aumentoDeSalario(List<Empleado> empleados){
        return empleados.stream()
                .map(empleado -> {
                    empleado.setSalario(empleado.getSalario() * 1.10);
                    return empleado;
                })
                .collect(Collectors.toList());
    }


}
