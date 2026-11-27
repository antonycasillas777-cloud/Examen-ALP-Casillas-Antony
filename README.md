# 🎓 AulaLogic - Sistema de Rendimiento Académico

## 👨‍💻 Información del estudiante

- Estudiante: Antony Sebastián Casillas Ochoa
- Universidad: Universidad Técnica de Ambato
- Facultad: FISEI
- Carrera: Ingeniería de Software
- Asignatura: Algoritmos y Lógica de Programación
- Nivel: Primer semestre
- Variante: Pendiente de asignación
- Límite provisional de aprobación: 14/20

## 📌 Descripción

AulaLogic es un sistema desarrollado en Java que permite
registrar, consultar, procesar y almacenar las calificaciones
de los estudiantes de una asignatura mediante consola.

## ⚙️ Funcionalidades

- Registro y listado de estudiantes.
- Validación de códigos duplicados y calificaciones.
- Búsqueda por código.
- Cálculo de promedios, máximos y mínimos.
- Determinación del estado académico.
- Generación de reportes académicos.
- Ordenamiento por promedio.
- Guardado y recuperación de registros.

## 💻 Tecnologías utilizadas

- Java
- Apache NetBeans
- Programación orientada a objetos
- Arreglos y ArrayList
- Archivos de texto
- Git y GitHub

## 🚀 Compilación y ejecución

Desde NetBeans:

1. Abrir el proyecto AulaLogic.
2. Ejecutar la clase Main o presionar F6.
3. Seleccionar una opción del menú.

Desde la terminal, en la carpeta del proyecto:

```bash
javac -encoding UTF-8 -d build src/aulalogic/*.java
java -cp build aulalogic.Main
```

## 📊 Casos de prueba

Se realizaron ocho pruebas funcionales obligatorias,
obteniendo resultados satisfactorios.

[Consultar casos de prueba](docs/CasosDePrueba.md)

## 📝 Análisis

[Consultar análisis del problema](docs/Analisis.md)

## 📸 Evidencia de ejecución

![Ejecución del sistema](evidencias/Ejecucion.png)

## ⚠️ Limitaciones

El sistema funciona mediante consola y utiliza archivos
de texto como mecanismo de almacenamiento.