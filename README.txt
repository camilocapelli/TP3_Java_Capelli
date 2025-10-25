# TP3 - Introducción a la Programación Orientada a Objetos

Alumno: Camilo Capelli  
Carrera: Tecnicatura Universitaria en Programación (UTN)  
Año: 2025  

Este repositorio contiene el Trabajo Práctico N°3 de la materia **Programación II**, donde se aplican los fundamentos de la **Programación Orientada a Objetos (POO)** en Java.

El objetivo principal es modelar entidades mediante **clases**, **objetos**, **atributos** y **métodos**, aplicando los principios de **encapsulamiento**, **estado**, **identidad** y **comportamiento**.

---

## Contenido

Cada ejercicio representa una clase y su instancia dentro del programa principal:

###Clase `Estudiante`
- Atributos: `nombre`, `apellido`, `curso`, `calificación`.  
- Métodos: `mostrarInfo()`, `subirCalificacion(puntos)`, `bajarCalificacion(puntos)`.  
- Objetivo: gestionar la información y notas de un estudiante.

###Clase `Mascota`
- Atributos: `nombre`, `especie`, `edad`.  
- Métodos: `mostrarInfo()`, `cumplirAnios()`.  
- Objetivo: simular el envejecimiento y mostrar el estado de una mascota.

###Clase `Libro`
- Atributos privados: `titulo`, `autor`, `anioPublicacion`.  
- Métodos: `getters`, `setters` (con validación de año).  
- Objetivo: aplicar **encapsulamiento** y control de acceso mediante `getters` y `setters`.

###Clase `Gallina`
- Atributos: `idGallina`, `edad`, `huevosPuestos`.  
- Métodos: `ponerHuevo()`, `envejecer()`, `mostrarEstado()`.  
- Objetivo: evidenciar **estado e identidad independientes** en distintos objetos.

###Clase `NaveEspacial`
- Atributos: `nombre`, `combustible`, `capacidadMaxima`, `despego`.  
- Métodos: `despegar()`, `avanzar(distancia)`, `recargarCombustible(cantidad)`, `mostrarEstado()`.  
- Objetivo: implementar reglas de negocio y validaciones sobre el **estado interno**.

---

## Conclusiones

- Se comprendió la diferencia entre **clases** (molde) y **objetos** (instancias).  
- Se aplicó el **encapsulamiento** con `private`, `getters` y `setters`.  
- Se definieron **métodos** que modifican el estado del objeto.  
- Se manejó el **estado** y la **identidad** de cada instancia correctamente.  
- Se emplearon **buenas prácticas** y **estructura modular** para lograr código reutilizable y claro.  

---

## Estructura del Proyecto

