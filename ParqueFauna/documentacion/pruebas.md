# Pruebas de funcionamiento

Casos 1–15 ejecutados con `pruebas/Pruebas.java`; caso 16 ejecutado por consola con entradas 99 y 0. Véase resultados.txt.

| N.º | Caso | Resultado esperado | Resultado observado |
|---|---|---|---|
| 1 | Registrar animal válido | Registro exitoso | Conforme |
| 2 | ID existente | Rechazado | Conforme |
| 3 | Edad negativa | Rechazada | Conforme |
| 4 | Peso negativo | Rechazado | Conforme |
| 5 | Buscar animal inexistente | Mensaje informativo | Conforme |
| 6 | Pato vuela con energía 100 | 85 | Conforme |
| 7 | Elefante intenta volar | Capacidad no soportada | Conforme |
| 8 | Delfín nada con energía 5 | Energía insuficiente | Conforme |
| 9 | Alimentar con energía 90 | 100 | Conforme |
| 10 | Descansar 30 min con energía 80 | 100 | Conforme |
| 11 | Duplicar animal | Objeto independiente | Conforme |
| 12 | Modificar copia | Original sin cambios | Conforme |
| 13 | Eliminar animal | Colecciones actualizadas | Conforme |
| 14 | Clasificar varias capacidades | Listas correspondientes | Conforme |
| 15 | Estadísticas sin animales | Sin errores | Conforme |
| 16 | Opción inválida | Mensaje y retorno al menú | Conforme |
