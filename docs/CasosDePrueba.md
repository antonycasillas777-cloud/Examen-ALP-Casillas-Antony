# Casos de prueba - AulaLogic

## Matriz de pruebas funcionales

| Caso | Entrada | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|
| CP01 | E001, Mateo Paredes, 18, 19, 20 | Registro exitoso | Estudiante registrado correctamente | Aprobado |
| CP02 | Código E001 nuevamente | Rechazar código duplicado | El código ya existe | Aprobado |
| CP03 | Calificación de 25 | Solicitar nuevamente la nota | Se solicita una nota entre 0 y 20 | Aprobado |
| CP04 | Notas 14, 14, 14 | Promedio 14 y estado APROBADO | Promedio 14 y estado APROBADO | Aprobado |
| CP05 | Buscar E001 | Mostrar información del estudiante | Se muestran los datos de Mateo Paredes | Aprobado |
| CP06 | Buscar E999 | Informar que no existe | Estudiante no encontrado | Aprobado |
| CP07 | Generar reporte con lista vacía | Mostrar mensaje informativo | No existen estudiantes para generar el reporte | Aprobado |
| CP08 | Guardar y reiniciar el programa | Recuperar registros almacenados | Registros recuperados correctamente | Aprobado |

## Resultados generales

- Pruebas realizadas: 8
- Pruebas exitosas: 8
- Pruebas fallidas: 0
- Porcentaje de éxito: 100%

## Conclusión

El sistema AulaLogic cumple satisfactoriamente los casos de
prueba funcionales establecidos, incluyendo las validaciones,
los cálculos académicos y la persistencia de los registros.
