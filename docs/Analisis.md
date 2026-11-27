# Análisis del problema - AulaLogic

## Datos generales

- Estudiante: Antony Sebastián Casillas Ochoa
- Carrera: Ingeniería de Software
- Asignatura: Algoritmos y Lógica de Programación
- Universidad: Universidad Técnica de Ambato

## 1. Descripción del problema

Desarrollar un sistema de consola en Java que permita registrar,
consultar, procesar y almacenar las calificaciones de los
estudiantes de una asignatura.

## 2. Entradas

- Código del estudiante.
- Nombre completo.
- Tres calificaciones enteras entre 0 y 20.
- Opción del menú principal.

## 3. Procesos

- Validación de datos y códigos duplicados.
- Registro de estudiantes mediante ArrayList.
- Almacenamiento de notas mediante arreglos.
- Cálculo del promedio, nota máxima y nota mínima.
- Determinación del estado académico.
- Búsqueda de estudiantes por código.
- Ordenamiento de mayor a menor promedio.
- Generación de indicadores académicos.
- Lectura y escritura de archivos de texto.

## 4. Salidas

- Información de los estudiantes registrados.
- Promedio individual y general.
- Cantidad de aprobados y reprobados.
- Porcentaje de aprobación.
- Estudiantes con mayor y menor promedio.
- Listado ordenado por promedio.
- Mensajes de validación.
- Archivo estudiantes.txt con los registros almacenados.

## 5. Arquitectura del sistema

| Clase | Responsabilidad |
|-------|-----------------|
| Estudiante | Representar los datos y calcular las calificaciones. |
| GestionAcademica | Administrar estudiantes y generar reportes. |
| GestorArchivos | Guardar y recuperar registros. |
| Main | Controlar el menú y la interacción con el usuario. |

## 6. Límite de aprobación

Se utiliza provisionalmente un promedio mínimo de 14 puntos.
Este valor puede modificarse mediante la constante LIMITE_APROBACION.