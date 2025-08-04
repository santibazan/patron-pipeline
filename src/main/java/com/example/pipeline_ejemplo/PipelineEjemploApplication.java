package com.example.pipeline_ejemplo;

import com.example.pipeline_ejemplo.Models.Empleado;
import com.example.pipeline_ejemplo.Services.EmpleadoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class PipelineEjemploApplication {

	public static void main(String[] args) {
		SpringApplication.run(PipelineEjemploApplication.class, args);

		List<Empleado> empleados = List.of(
				new Empleado("Santiago", "Tecnologia", 10000),
				new Empleado("Jorge", "Marketing", 11000),
				new Empleado("Matias", "Tecnologia", 9000)
		);

		EmpleadoService service = new EmpleadoService();
		System.out.println("Empleados ordenados por salario descendente: ");
		service.ordenarPorSalarioDesc(empleados)
				.forEach((System.out::println));

		System.out.println("Empleados ordenados por salario ascendente: ");
		service.ordenarPorSalarioAsce(empleados)
				.forEach((System.out::println));

		System.out.println("Empleados del sector tecnologia: ");
		service.filtrarPorSectorTecnologia(empleados)
				.forEach(System.out::println);

		System.out.println("Empleados con aumento del 10% en su salario: ");
		service.aumentoDeSalario(empleados)
				.forEach(System.out::println);

	}
}
