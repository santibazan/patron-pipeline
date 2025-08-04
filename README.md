# Ejercicio con Pipeline  - Empleados y Streams en Java

Este proyecto es una pequeña demostración del uso del API de Streams de Java para realizar operaciones sobre una lista de empleados. Fue desarrollado como práctica para aplicar el patrón **pipeline** y comprender el poder de los streams en la programación funcional con Java.

---

## 📌 Objetivos del proyecto

- Practicar el uso de **Java Streams**.
- Aplicar el **patrón pipeline** para procesar datos.
- Ordenar, transformar y filtrar una lista de objetos (`Empleado`).
- Implementar buenas prácticas de programación funcional en Java.

---

## 🛠️ Tecnologías usadas

- Java 17+
- Spring Boot (mínimamente usado solo para estructura)
- Maven
- IDE: IntelliJ IDEA

---

## 📄 Estructura del proyecto

- `Empleado.java`  
  Clase modelo que representa a un empleado con `nombre`, `sector` y `salario`.

- `EmpleadoService.java`  
  Contiene métodos que trabajan con streams para:
    - Ordenar empleados por salario (ascendente y descendente).
    - Aplicar un aumento del 10% al salario.
    - Filtrar empleados por sector.

- `PipelineEjemploApplication.java`  
  Clase principal que crea una lista de empleados, instancia el servicio y muestra los resultados por consola.

---

## ✅ Funcionalidades implementadas

1. **Ordenar empleados por salario descendente**
   ```java
   service.ordenarPorSalarioDesc(empleados)

2. **Ordenar empleados por salario ascendente**
   ```java
   service.ordenarPorSalarioAsce(empleados)
   
3. **Aplicar aumento del 10% al salario de todos los empleados**
   ```java
    service.aumentoDeSalaria(empleados)

4. **Filtrar empleados por sector (por ejemplo, Tecnología)**
   ```java
    service.filtrarPorSector(empleados, "Tecnologia")

## 📦 Cómo ejecutar
1. Clona este repositorio:

    git clone https://github.com/tu-usuario/PipelineEjemplo.git

2. Abre el proyecto con tu IDE favorito.

3. Ejecuta la clase PipelineEjemploApplication.

4. Verás los resultados impresos en consola con las distintas transformaciones aplicadas a la lista de empleados.

## ✍️ Autor
Santiago Nahuel Bazan.