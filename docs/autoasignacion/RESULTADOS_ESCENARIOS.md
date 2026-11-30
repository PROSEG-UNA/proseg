# Resultados de pruebas - Autoasignación de choferes y vehículos

Pruebas hechas el 29 de noviembre de 2026 sobre la rama `develop` (versión `3f6eae66`). Son 78 casos en 11 escenarios, ejecutando el programa real con datos inventados.

## Respuesta corta: dónde está el límite

El programa **garantiza haber revisado todas las combinaciones** solo cuando se cumplen las dos condiciones:

1. En todo el mes hay **16 giras movibles o menos**.
2. Los repartos completos que tiene que puntuar **no pasan de unos 500 000**.

La segunda suele llegar antes. Con giras de un día que se pueden mover libremente:

| Choferes | Revisa todo hasta (2 giras por día que se cruzan) | Revisa todo hasta (2 giras por día que no se cruzan) |
|---|---|---|
| 2 | 16 giras | 16 giras |
| 3 | 14 giras | 10 giras |
| 4 | 10 giras | 8 giras |
| 5 | 8 giras | 8 giras |
| 6 | 6 giras | 6 giras |
| 8 | 6 giras | 6 giras |
| 10 o 12 | 4 giras | 4 giras |

El número exacto depende de los datos:

- **Más giras a la misma hora** dejan menos combinaciones válidas y el límite sube. En el escenario 6 (14 giras y 4 choferes) revisó todo en cuatro casos.
- **Giras que nadie puede tomar** (por ejemplo, de fin de semana sin el 95 % de sobresueldo) obligan a revisar muchas más combinaciones y el límite baja. El quinto caso de ese mismo escenario ya no se completó.

## Qué pasa cuando no revisa todo

| Situación | Casos |
|---|---|
| El programa garantizó haber revisado todo | 57 |
| ... y la comprobación independiente lo confirmó o no había nada que mover | 57 |
| El programa **no** lo garantizó | 21 |
| ... pero se comprobó que igual era el mejor reparto | 3 |
| ... y se encontró un reparto mejor | 6 |
| ... y no se encontró nada mejor (sin poder demostrarlo) | 12 |

- Los repartos mejores encontrados mejoran **solo detalles de equilibrio**: descanso entre giras, horas más parejas o un día de doble gira menos.
- **Corrección del 30 de noviembre:** la búsqueda al azar de estas pruebas no halló repartos que atendieran más giras, pero una prueba posterior con un motor de optimización **sí los halló en meses grandes** (E11-B, E11-E y meses de 500 y 700 giras). Por eso, los "No se halló mejor" de este documento no significan que el resultado sea el mejor. El mismo motor halló mejores también en E10-B, E10-C y E10-E, solo en detalles de equilibrio.
- Con un mes de **441 giras y 12 choferes**, el reparto de choferes tardó entre 3 y 30 segundos en esta computadora.
- Con los mismos datos, los 78 casos dieron **el mismo resultado** al repetirlos.
- En ningún resultado se rompió una regla (cruces, permisos de vehículo, cupo, 12 horas por día, 60 horas extra, fines de semana), salvo la excepción prevista de las obligatorias de fin de semana, que se asignan sin el 95 % de sobresueldo.
- Cuando faltaron choferes (casos D), se respetó el orden de prioridad en todos los días.

## Cómo leer cada caso

- **Datos:** choferes, vehículos y giras. Mayo de 2026; los días 2, 3, 9, 10, 16, 17, 23, 24, 30 y 31 son fin de semana.
- **Pasos del programa:** cuánto hizo en cada etapa y, desplegando, cada decisión y combinación. En casos grandes se muestran solo las primeras líneas y se indica cuántas faltan.
- **Cómo va quedando el reparto:** `G1=C2` significa gira 1 con el chofer 2; `-` significa sin chofer; `G1.2` es el segundo viaje de la gira 1.
- **Prioridad interna:** orden en que atiende las giras: 0 es prioridad 1 con menos de 5 pasajeros; 1, Servicios Generales con prioridad 6 o 7; 2, prioridad 1 grande; luego 3, 4, 5 y siguientes.
- **Combinaciones:** un "reparto completo puntuado" es una forma de repartir todas las giras movibles que el programa llegó a calificar. Las que dejarían giras sin atender sin necesidad, o que ya rompen una regla a medio armar, las descarta antes.
- **Gira movible:** la que el programa puede cambiar de chofer. No lo son las ya puestas a mano, las del responsable, las de Periféricas, las obligatorias de fin de semana ni las de varios vehículos.
- **Comprobaciones independientes:** revisión de reglas sobre el resultado y búsqueda aparte de un reparto mejor.

### Cómo compara el programa dos repartos (en este orden)

1. Más giras atendidas, empezando por las de mayor prioridad.
2. Menos horas faltantes para que cada chofer llegue al 95 % de sobresueldo.
3. Menos días con dos giras para la misma persona.
4. Horas extra más parejas.
5. Más espacio entre las giras de cada chofer.
6. Sobresueldo y extras en conjunto más parejos.

Solo cambia de reparto si el nuevo es estrictamente mejor. Con empate, conserva el que ya tenía.

## Todos los casos de un vistazo

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E1-C01](#e1-c01) | Horarios idénticos | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 3,2 ms | Óptimo comprobado |
| [E1-C02](#e1-c02) | C2 no puede manejar la gira 4 | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 11 | 1,7 ms | Óptimo comprobado |
| [E1-C03](#e1-c03) | Dos restricciones cruzadas | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 9 | 2,1 ms | Óptimo comprobado |
| [E1-C04](#e1-c04) | Restricción cuando la gira no trae vehículo | 2 | 4 | 4 / 3 de 4 | Sí | 4 | 14 | 2,0 ms | Óptimo comprobado |
| [E1-C05](#e1-c05) | Descanso entre un día y otro | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 4,1 ms | Óptimo comprobado |
| [E1-C06](#e1-c06) | Giras del mismo día que no se cruzan | 2 | 4 | 4 / 4 de 4 | Sí | 16 | 14 | 5,1 ms | Óptimo comprobado |
| [E1-C07](#e1-c07) | Nadie puede manejar la gira 4 | 2 | 4 | 3 / 4 de 4 | Sí | 4 | 10 | 1,4 ms | Óptimo comprobado |
| [E1-C08](#e1-c08) | Faltan choferes: decide la prioridad | 2 | 4 | 3 / 3 de 4 | Sí | 4 | 14 | 2,6 ms | Óptimo comprobado |
| [E1-C09](#e1-c09) | Orden especial de prioridades | 2 | 4 | 2 / 2 de 4 | Sí | 2 | 15 | 2,1 ms | Óptimo comprobado |
| [E1-C10](#e1-c10) | Chofer puesto a mano | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 9 | 1,2 ms | Óptimo comprobado |
| [E1-C11](#e1-c11) | El responsable de la gira es chofer | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 9 | 1,2 ms | Óptimo comprobado |
| [E1-C12](#e1-c12) | Descanso contra sobresueldo parejo | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 2,2 ms | Óptimo comprobado |
| [E1-C13](#e1-c13) | Un chofer con horario de tarde | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 2,4 ms | Óptimo comprobado |
| [E1-C14](#e1-c14) | Tope de 12 horas en un día | 2 | 4 | 2 / 2 de 4 | Sí | 24 | 46 | 3,0 ms | Óptimo comprobado |
| [E1-C15](#e1-c15) | Fin de semana sin sobresueldo acumulado | 2 | 4 | 0 / 0 de 4 | Sí | 49 | 12 | 1,5 ms | Óptimo comprobado |
| [E1-C16](#e1-c16) | Obligatorias de fin de semana | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 0 | 2,0 ms | Nada que mover |
| [E1-C17](#e1-c17) | Tope de fines de semana | 2 | 4 | 3 / 4 de 4 | Sí | 1 | 2 | 1,4 ms | Óptimo comprobado |
| [E1-C18](#e1-c18) | Tope de 60 horas extra | 2 | 4 | 2 / 4 de 4 | Sí | 1 | 4 | 1,5 ms | Óptimo comprobado |
| [E1-C19](#e1-c19) | Periféricas | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 0 | 1,6 ms | Nada que mover |
| [E1-C20](#e1-c20) | Gira de varios días | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 14 | 1,4 ms | Óptimo comprobado |
| [E1-C21](#e1-c21) | Giras que no participan | 2 | 4 | 1 / 1 de 2 | Sí | 2 | 2 | 0,8 ms | Óptimo comprobado |
| [E1-C22](#e1-c22) | Choferes que no participan | 2 | 4 | 2 / 2 de 4 | Sí | 4 | 11 | 1,0 ms | Óptimo comprobado |
| [E1-C23](#e1-c23) | Gira que necesita dos choferes a la vez | 2 | 4 | 3 / 3 de 5 | Sí | 4 | 9 | 2,5 ms | Óptimo comprobado |
| [E1-C24](#e1-c24) | Gira con dos vehículos y más prioridad | 2 | 4 | 4 / 4 de 5 | Sí | 2 | 8 | 1,4 ms | Óptimo comprobado |
| [E1-C25](#e1-c25) | Viajes repetidos | 2 | 4 | 5 / 5 de 5 | Sí | 4 | 14 | 1,9 ms | Óptimo comprobado |
| [E1-C26](#e1-c26) | Menos vehículos que giras a la vez | 2 | 4 | 4 / 2 de 4 | Sí | 4 | 14 | 1,6 ms | Óptimo comprobado |
| [E1-C27](#e1-c27) | Grupo que no cabe en un vehículo | 2 | 4 | 5 / 5 de 5 | Sí | 16 | 14 | 3,1 ms | Óptimo comprobado |
| [E1-C28](#e1-c28) | Prioridad 1 grande en sábado | 2 | 4 | 4 / 4 de 4 | Sí | 33 | 31 | 2,3 ms | Óptimo comprobado |
| [E2-A](#e2-a) | Horarios iguales | 2 | 6 | 6 / 6 de 6 | Sí | 8 | 27 | 2,1 ms | Óptimo comprobado |
| [E2-B](#e2-b) | Horarios y prioridades variados | 2 | 6 | 6 / 6 de 6 | Sí | 16 | 27 | 4,3 ms | Óptimo comprobado |
| [E2-C](#e2-c) | Restricciones de vehículo | 2 | 6 | 6 / 6 de 6 | Sí | 4 | 23 | 4,3 ms | Óptimo comprobado |
| [E2-D](#e2-d) | Faltan choferes | 2 | 6 | 4 / 4 de 6 | Sí | 8 | 26 | 1,6 ms | Óptimo comprobado |
| [E2-E](#e2-e) | Mes mezclado | 2 | 6 | 3 / 3 de 6 | Sí | 196 | 23 | 2,1 ms | Óptimo comprobado |
| [E3-A](#e3-a) | Horarios iguales | 3 | 8 | 8 / 8 de 8 | Sí | 216 | 52 | 3,4 ms | Óptimo comprobado |
| [E3-B](#e3-b) | Horarios y prioridades variados | 3 | 8 | 8 / 8 de 8 | Sí | 648 | 52 | 10,0 ms | Óptimo comprobado |
| [E3-C](#e3-c) | Restricciones de vehículo | 3 | 8 | 8 / 8 de 8 | Sí | 64 | 39 | 4,1 ms | Óptimo comprobado |
| [E3-D](#e3-d) | Faltan choferes | 3 | 8 | 6 / 6 de 8 | Sí | 108 | 49 | 4,0 ms | Óptimo comprobado |
| [E3-E](#e3-e) | Mes mezclado | 3 | 8 | 5 / 5 de 8 | Sí | 18 171 | 54 | 10 ms | Óptimo comprobado |
| [E4-A](#e4-a) | Horarios iguales | 3 | 10 | 10 / 10 de 10 | Sí | 648 | 75 | 3,2 ms | Óptimo comprobado |
| [E4-B](#e4-b) | Horarios y prioridades variados | 3 | 10 | 10 / 10 de 10 | Sí | 1 296 | 151 | 5,7 ms | Óptimo comprobado |
| [E4-C](#e4-c) | Restricciones de vehículo | 3 | 10 | 10 / 10 de 10 | Sí | 288 | 66 | 3,6 ms | Óptimo comprobado |
| [E4-D](#e4-d) | Faltan choferes | 3 | 10 | 8 / 8 de 10 | Sí | 216 | 70 | 2,8 ms | Óptimo comprobado |
| [E4-E](#e4-e) | Mes mezclado | 3 | 10 | 7 / 7 de 10 | Sí | 71 316 | 103 | 31 ms | Óptimo comprobado |
| [E5-A](#e5-a) | Horarios iguales | 3 | 12 | 12 / 12 de 12 | Sí | 1 296 | 102 | 4,4 ms | Óptimo comprobado |
| [E5-B](#e5-b) | Horarios y prioridades variados | 3 | 12 | 12 / 12 de 12 | Sí | 1 296 | 102 | 6,5 ms | Óptimo comprobado |
| [E5-C](#e5-c) | Restricciones de vehículo | 3 | 12 | 12 / 12 de 12 | Sí | 576 | 159 | 5,5 ms | Óptimo comprobado |
| [E5-D](#e5-d) | Faltan choferes | 3 | 12 | 9 / 9 de 12 | Sí | 864 | 89 | 4,3 ms | Óptimo comprobado |
| [E5-E](#e5-e) | Mes mezclado | 3 | 12 | 6 / 6 de 12 | Sí | 284 373 | 82 | 125 ms | Óptimo comprobado |
| [E6-A](#e6-a) | Horarios iguales | 4 | 14 | 14 / 14 de 14 | Sí | 165 888 | 147 | 151 ms | Óptimo comprobado |
| [E6-B](#e6-b) | Horarios y prioridades variados | 4 | 14 | 14 / 14 de 14 | Sí | 331 776 | 295 | 413 ms | Óptimo comprobado |
| [E6-C](#e6-c) | Restricciones de vehículo | 4 | 14 | 14 / 14 de 14 | Sí | 414 720 | 243 | 640 ms | Óptimo comprobado |
| [E6-D](#e6-d) | Faltan choferes | 4 | 14 | 12 / 12 de 14 | Sí | 13 824 | 132 | 35 ms | Óptimo comprobado |
| [E6-E](#e6-e) | Mes mezclado | 4 | 14 | 8 / 8 de 14 | No (tope de esfuerzo) | 499 905 | 96 | 279 ms | No se halló mejor |
| [E7-A](#e7-a) | Horarios iguales | 2 | 16 | 16 / 16 de 16 | Sí | 256 | 152 | 6,0 ms | Óptimo comprobado |
| [E7-B](#e7-b) | Horarios y prioridades variados | 2 | 16 | 16 / 16 de 16 | Sí | 4 096 | 305 | 27 ms | Óptimo comprobado |
| [E7-C](#e7-c) | Restricciones de vehículo | 2 | 16 | 16 / 16 de 16 | Sí | 1 024 | 305 | 11 ms | Óptimo comprobado |
| [E7-D](#e7-d) | Faltan choferes | 2 | 16 | 11 / 11 de 16 | Sí | 128 | 106 | 3,3 ms | Óptimo comprobado |
| [E7-E](#e7-e) | Mes mezclado | 2 | 16 | 7 / 7 de 16 | Sí | 12 192 | 74 | 13 ms | Óptimo comprobado |
| [E8-A](#e8-a) | Horarios iguales | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 785 | 216 | 486 ms | No se halló mejor |
| [E8-B](#e8-b) | Horarios y prioridades variados | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 785 | 216 | 657 ms | No se halló mejor |
| [E8-C](#e8-c) | Restricciones de vehículo | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 831 | 171 | 519 ms | Hay uno mejor (descanso) |
| [E8-D](#e8-d) | Faltan choferes | 6 | 16 | 12 / 12 de 16 | No (tope de esfuerzo) | 257 473 | 193 | 631 ms | No se halló mejor |
| [E8-E](#e8-e) | Mes mezclado | 6 | 16 | 12 / 12 de 16 | No (tope de esfuerzo) | 499 809 | 192 | 291 ms | No se halló mejor |
| [E9-A](#e9-a) | Horarios iguales | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 192 | 207 | 6,3 ms | Óptimo comprobado |
| [E9-B](#e9-b) | Horarios y prioridades variados | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 1 024 | 832 | 46 ms | Hay uno mejor (horas parejas) |
| [E9-C](#e9-c) | Restricciones de vehículo | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 1 008 | 502 | 14 ms | Óptimo comprobado |
| [E9-D](#e9-d) | Faltan choferes | 3 | 18 | 14 / 14 de 18 | No (solo parejas) | 352 | 176 | 4,7 ms | Óptimo comprobado |
| [E9-E](#e9-e) | Mes mezclado | 3 | 18 | 14 / 14 de 18 | No (solo parejas) | 5 407 | 211 | 46 ms | Hay uno mejor (descanso) |
| [E10-A](#e10-a) | Horarios iguales | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 6 450 | 2 016 | 102 ms | No se halló mejor |
| [E10-B](#e10-b) | Horarios y prioridades variados | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 9 997 | 8 073 | 367 ms | No se halló mejor |
| [E10-C](#e10-c) | Restricciones de vehículo | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 9 882 | 11 310 | 325 ms | No se halló mejor |
| [E10-D](#e10-d) | Faltan choferes | 6 | 60 | 42 / 42 de 60 | No (solo parejas) | 1 845 | 1 474 | 60 ms | No se halló mejor |
| [E10-E](#e10-e) | Mes mezclado | 6 | 60 | 35 / 35 de 60 | No (solo parejas) | 27 224 | 1 722 | 194 ms | No se halló mejor |
| [E11-A](#e11-a) | Horarios iguales | 12 | 441 | 441 / 441 de 441 | No (parejas demasiado grandes) | 0 | 94 419 | 22,1 s | No se halló mejor |
| [E11-B](#e11-b) | Horarios y prioridades variados | 12 | 441 | 377 / 377 de 441 | No (tope en los movimientos) | 0 | 500 141 | 25,8 s | Hay uno mejor (descanso) |
| [E11-C](#e11-c) | Restricciones de vehículo | 12 | 441 | 347 / 359 de 441 | No (parejas demasiado grandes) | 0 | 420 194 | 19,6 s | Hay uno mejor (doble gira) |
| [E11-D](#e11-d) | Faltan choferes | 12 | 441 | 252 / 252 de 441 | No (parejas demasiado grandes) | 0 | 40 346 | 3,4 s | No se halló mejor |
| [E11-E](#e11-e) | Mes mezclado | 12 | 441 | 349 / 349 de 441 | No (tope en los movimientos) | 0 | 500 163 | 29,6 s | Hay uno mejor (descanso) |

## Mapa del límite

Se repitió el reparto variando choferes y giras para ver desde dónde deja de revisar todo.

- **SÍ:** garantiza haber revisado todo.
- **no (tope):** gastó sus 500 000 repartos antes de terminar.
- **no (>16):** hay más de 16 giras movibles y ni siquiera intenta revisar todo.
- El número de abajo es cuántos repartos puntuó.

### Forma 1: cada día hay 2 giras a la misma hora (se cruzan)

| Choferes \ Giras | 4 | 6 | 8 | 10 | 12 | 14 | 16 | 17 | 18 | 20 |
|---|---|---|---|---|---|---|---|---|---|---|
| **2** | SÍ<br>18 | SÍ<br>35 | SÍ<br>60 | SÍ<br>97 | SÍ<br>154 | SÍ<br>247 | SÍ<br>408 | no (>16)<br>673 | no (>16)<br>601 | no (>16)<br>622 |
| **3** | SÍ<br>54 | SÍ<br>249 | SÍ<br>1 mil | SÍ<br>8 mil | SÍ<br>47 mil | SÍ<br>280 mil | no (tope)<br>500 mil | no (>16)<br>1 mil | no (>16)<br>2 mil | no (>16)<br>2 mil |
| **4** | SÍ<br>166 | SÍ<br>2 mil | SÍ<br>21 mil | SÍ<br>249 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>2 mil | no (>16)<br>2 mil | no (>16)<br>4 mil |
| **5** | SÍ<br>426 | SÍ<br>8 mil | SÍ<br>160 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>1 mil | no (>16)<br>1 mil | no (>16)<br>2 mil |
| **6** | SÍ<br>930 | SÍ<br>27 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>902 | no (>16)<br>1 mil | no (>16)<br>2 mil |
| **8** | SÍ<br>3 mil | SÍ<br>176 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>772 | no (>16)<br>893 | no (>16)<br>1 mil |
| **10** | SÍ<br>8 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>780 | no (>16)<br>863 | no (>16)<br>1 mil |
| **12** | SÍ<br>17 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>830 | no (>16)<br>915 | no (>16)<br>1 mil |

Cada casilla dice si el programa garantiza haber revisado todo y cuántos repartos puntuó. La casilla más lenta tardó 0,54 s.

### Forma 2: cada día hay 2 giras que no se cruzan (muchas más combinaciones)

| Choferes \ Giras | 4 | 6 | 8 | 10 | 12 | 14 | 16 | 17 | 18 | 20 |
|---|---|---|---|---|---|---|---|---|---|---|
| **2** | SÍ<br>30 | SÍ<br>91 | SÍ<br>300 | SÍ<br>1 mil | SÍ<br>4 mil | SÍ<br>17 mil | SÍ<br>66 mil | no (>16)<br>1 mil | no (>16)<br>1 mil | no (>16)<br>1 mil |
| **3** | SÍ<br>99 | SÍ<br>762 | SÍ<br>7 mil | SÍ<br>59 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>3 mil | no (>16)<br>3 mil | no (>16)<br>3 mil |
| **4** | SÍ<br>278 | SÍ<br>4 mil | SÍ<br>66 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>3 mil | no (>16)<br>4 mil | no (>16)<br>6 mil |
| **5** | SÍ<br>651 | SÍ<br>16 mil | SÍ<br>391 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>1 mil | no (>16)<br>2 mil | no (>16)<br>3 mil |
| **6** | SÍ<br>1 mil | SÍ<br>47 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>1 mil | no (>16)<br>1 mil | no (>16)<br>2 mil |
| **8** | SÍ<br>4 mil | SÍ<br>262 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>832 | no (>16)<br>985 | no (>16)<br>1 mil |
| **10** | SÍ<br>10 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>822 | no (>16)<br>913 | no (>16)<br>1 mil |
| **12** | SÍ<br>21 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (tope)<br>500 mil | no (>16)<br>864 | no (>16)<br>957 | no (>16)<br>1 mil |

Cada casilla dice si el programa garantiza haber revisado todo y cuántos repartos puntuó. La casilla más lenta tardó 0,52 s.

Con más de 16 giras el número puntuado cae de golpe: deja de revisar el conjunto y solo prueba movimientos y parejas de choferes.

## Todos los topes del programa

| Tope | Valor | Al alcanzarlo |
|---|---|---|
| Giras movibles para revisar todo | 16 | Pasa a revisar por parejas de choferes |
| Repartos puntuados en la búsqueda del mejor reparto | 500 000, compartidos entre movimientos y revisión | Se queda con lo mejor encontrado |
| Pasos internos de la revisión completa | 2 000 000 | Corta la revisión |
| Revisión por parejas | Solo parejas con 30 giras movibles o menos entre ambos; 3 000 pasos por pareja y 60 000 en total | Salta o corta la pareja |
| Reacomodar | 10 000 cambios o 20 vueltas | Deja de reacomodar |
| Vueltas de búsqueda | 4 | Termina |
| Reubicar obligatorias de fin de semana | 12 intentos, 3 por chofer | Deja la asignación como está |
| Último rescate de prioridad 1 | 2 000 pruebas | Descarta ese rescate |
| Gira con varios vehículos | 10 000 intentos por gira | La gira queda sin completar |
| Vehículo para una gira | 10 000 intentos por gira | La gira queda sin vehículo |
| Filas por borrador | 5 000 | No permite agregar más |

Los topes salen de leer el programa. En las pruebas se alcanzaron los de giras movibles, repartos puntuados, parejas, reacomodar y vehículo; los demás no se forzaron.

## Límite de la búsqueda de vehículos

Giras a la misma hora con un vehículo menos del necesario.

| Giras a la vez | Vehículos | Quedan sin vehículo | ¿Agotó su tope de 10 000 intentos? | Tiempo |
|---|---|---|---|---|
| 3 | 2 | 1 | No | 3,52 ms |
| 4 | 3 | 1 | No | 1,06 ms |
| 5 | 4 | 1 | No | 3,05 ms |
| 6 | 5 | 1 | No | 11,35 ms |
| 7 | 6 | 1 | No | 38,53 ms |
| 8 | 7 | 1 | Sí | 117,76 ms |
| 9 | 8 | 1 | Sí | 104,9 ms |
| 10 | 9 | 1 | Sí | 153,18 ms |
| 15 | 14 | 1 | Sí | 196,34 ms |
| 25 | 24 | 1 | Sí | 371,71 ms |
| 40 | 39 | 1 | Sí | 816,82 ms |

Desde 8 giras simultáneas agota sus intentos buscando un acomodo que no existe. El resultado es correcto (una queda sin vehículo), pero el motivo que informa es "se alcanzó el límite de búsqueda" y no "no hay vehículo libre".

## Tiempos según el tamaño del mes

Meses mezclados, medidos en esta computadora. En el servidor pueden ser distintos.

| Giras | Choferes | Con chofer | Tiempo choferes | Con vehículo (de las que tienen chofer) | Tiempo vehículos | ¿Algún tope de esfuerzo? |
|---|---|---|---|---|---|---|
| 60 | 6 | 44 | 0,52 s | 44 de 44 | 0 s | No |
| 150 | 10 | 114 | 3,42 s | 114 de 114 | 0,01 s | No |
| 441 | 12 | 349 | 27,9 s | 349 de 349 | 0,06 s | Sí |
| 800 | 20 | 621 | 34,86 s | 621 de 621 | 0,26 s | Sí |
| 1500 | 30 | 1013 | 49,9 s | 1013 de 1013 | 1,06 s | Sí |
| 3000 | 40 | 1460 | 99,36 s | 1460 de 1460 | 2,46 s | Sí |
| 5000 | 50 | 1897 | 162,37 s | 1897 de 1897 | 4,66 s | Sí |

El programa no se detiene al crecer el mes: tarda más y revisa una parte cada vez menor de las combinaciones.

## Escenario 1: 4 giras y 2 choferes

Es el escenario que armamos juntos, con pocos datos y muchas combinaciones. Los casos C01, C02, C03 y C05 son los que planteaste; del C04 en adelante agrego los que faltaban para cubrir todas las reglas. En todos los casos con giras que se pueden mover, el programa revisó todo y la fuerza bruta independiente no encontró nada mejor.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E1-C01](#e1-c01) | Horarios idénticos | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 3,2 ms | Óptimo comprobado |
| [E1-C02](#e1-c02) | C2 no puede manejar la gira 4 | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 11 | 1,7 ms | Óptimo comprobado |
| [E1-C03](#e1-c03) | Dos restricciones cruzadas | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 9 | 2,1 ms | Óptimo comprobado |
| [E1-C04](#e1-c04) | Restricción cuando la gira no trae vehículo | 2 | 4 | 4 / 3 de 4 | Sí | 4 | 14 | 2,0 ms | Óptimo comprobado |
| [E1-C05](#e1-c05) | Descanso entre un día y otro | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 4,1 ms | Óptimo comprobado |
| [E1-C06](#e1-c06) | Giras del mismo día que no se cruzan | 2 | 4 | 4 / 4 de 4 | Sí | 16 | 14 | 5,1 ms | Óptimo comprobado |
| [E1-C07](#e1-c07) | Nadie puede manejar la gira 4 | 2 | 4 | 3 / 4 de 4 | Sí | 4 | 10 | 1,4 ms | Óptimo comprobado |
| [E1-C08](#e1-c08) | Faltan choferes: decide la prioridad | 2 | 4 | 3 / 3 de 4 | Sí | 4 | 14 | 2,6 ms | Óptimo comprobado |
| [E1-C09](#e1-c09) | Orden especial de prioridades | 2 | 4 | 2 / 2 de 4 | Sí | 2 | 15 | 2,1 ms | Óptimo comprobado |
| [E1-C10](#e1-c10) | Chofer puesto a mano | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 9 | 1,2 ms | Óptimo comprobado |
| [E1-C11](#e1-c11) | El responsable de la gira es chofer | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 9 | 1,2 ms | Óptimo comprobado |
| [E1-C12](#e1-c12) | Descanso contra sobresueldo parejo | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 2,2 ms | Óptimo comprobado |
| [E1-C13](#e1-c13) | Un chofer con horario de tarde | 2 | 4 | 4 / 4 de 4 | Sí | 4 | 14 | 2,4 ms | Óptimo comprobado |
| [E1-C14](#e1-c14) | Tope de 12 horas en un día | 2 | 4 | 2 / 2 de 4 | Sí | 24 | 46 | 3,0 ms | Óptimo comprobado |
| [E1-C15](#e1-c15) | Fin de semana sin sobresueldo acumulado | 2 | 4 | 0 / 0 de 4 | Sí | 49 | 12 | 1,5 ms | Óptimo comprobado |
| [E1-C16](#e1-c16) | Obligatorias de fin de semana | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 0 | 2,0 ms | Nada que mover |
| [E1-C17](#e1-c17) | Tope de fines de semana | 2 | 4 | 3 / 4 de 4 | Sí | 1 | 2 | 1,4 ms | Óptimo comprobado |
| [E1-C18](#e1-c18) | Tope de 60 horas extra | 2 | 4 | 2 / 4 de 4 | Sí | 1 | 4 | 1,5 ms | Óptimo comprobado |
| [E1-C19](#e1-c19) | Periféricas | 2 | 4 | 4 / 4 de 4 | Sí | 1 | 0 | 1,6 ms | Nada que mover |
| [E1-C20](#e1-c20) | Gira de varios días | 2 | 4 | 4 / 4 de 4 | Sí | 2 | 14 | 1,4 ms | Óptimo comprobado |
| [E1-C21](#e1-c21) | Giras que no participan | 2 | 4 | 1 / 1 de 2 | Sí | 2 | 2 | 0,8 ms | Óptimo comprobado |
| [E1-C22](#e1-c22) | Choferes que no participan | 2 | 4 | 2 / 2 de 4 | Sí | 4 | 11 | 1,0 ms | Óptimo comprobado |
| [E1-C23](#e1-c23) | Gira que necesita dos choferes a la vez | 2 | 4 | 3 / 3 de 5 | Sí | 4 | 9 | 2,5 ms | Óptimo comprobado |
| [E1-C24](#e1-c24) | Gira con dos vehículos y más prioridad | 2 | 4 | 4 / 4 de 5 | Sí | 2 | 8 | 1,4 ms | Óptimo comprobado |
| [E1-C25](#e1-c25) | Viajes repetidos | 2 | 4 | 5 / 5 de 5 | Sí | 4 | 14 | 1,9 ms | Óptimo comprobado |
| [E1-C26](#e1-c26) | Menos vehículos que giras a la vez | 2 | 4 | 4 / 2 de 4 | Sí | 4 | 14 | 1,6 ms | Óptimo comprobado |
| [E1-C27](#e1-c27) | Grupo que no cabe en un vehículo | 2 | 4 | 5 / 5 de 5 | Sí | 16 | 14 | 3,1 ms | Óptimo comprobado |
| [E1-C28](#e1-c28) | Prioridad 1 grande en sábado | 2 | 4 | 4 / 4 de 4 | Sí | 33 | 31 | 2,3 ms | Óptimo comprobado |

<a id="e1-c01"></a>

### E1-C01. Horarios idénticos

**Qué se comprueba:** Con todo igual, ver si revisa las 4 combinaciones y cuál conserva (tu caso de prueba 1).

**Qué pasó:** Revisa las 4 opciones, las 4 empatan y conserva la primera que armó: C1 hace las giras 1 y 3, C2 las giras 2 y 4.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4] > C2 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4] > C2 lleva 0,5 h, le sirven [G3,G4]
pone G3 a C1
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C1 G4=C2 -> no mejora
prueba G1=- G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=- -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=- -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 4
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,17 ms, vehículos 0,46 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c02"></a>

### E1-C02. C2 no puede manejar la gira 4

**Qué se comprueba:** Una restricción de vehículo (tu caso de prueba 2, primera parte).

**Qué pasó:** Solo dos combinaciones cubren las 4 giras sin darle la gira 4 a C2. Queda tu opción 4.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: BUS-1 (microbús, 15), CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 | ya trae BUS-1 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 11 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 2; ramas descartadas porque dejarían giras sin atender: 9; ramas descartadas porque rompen una regla: 4 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G1,G2,G3] > C1 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C2
pone G2 a C1
turnos (prioridad interna 3): C2 lleva 0,5 h, le sirven [G3] > C1 lleva 0,5 h, le sirven [G3,G4]
pone G3 a C2
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C2 a C1, G2 de C1 a C2   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 13, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe CAR-1 (intentos: 1)
   G2: recibe BUS-1 (intentos: 1)
   G3: recibe CAR-1 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 2
- Repartos probados moviendo giras en la búsqueda: 11
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | CAR-1 |  |
| 2 | C1 | BUS-1 |  |
| 3 | C2 | CAR-1 |  |
| 4 | C1 | BUS-1 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,74 ms, vehículos 0,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c03"></a>

### E1-C03. Dos restricciones cruzadas

**Qué se comprueba:** C1 no puede con la gira 1 y C2 no puede con la gira 4 (tu caso de prueba 2, segunda parte).

**Qué pasó:** Solo queda una combinación válida que cubra todo, la opción 4, y es la que elige.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | no maneja sedán |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: BUS-1 (microbús, 15), CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 | ya trae CAR-1 |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 | ya trae BUS-1 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 9 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1; ramas descartadas porque dejarían giras sin atender: 5; ramas descartadas porque rompen una regla: 2 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G2,G3,G4] > C2 lleva 0 h, le sirven [G1,G2,G3]
pone G2 a C1
pone G1 a C2
turnos (prioridad interna 3): C2 lleva 0,5 h, le sirven [G3] > C1 lleva 0,5 h, le sirven [G3,G4]
pone G3 a C2
pone G4 a C1
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 10, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe BUS-1 (intentos: 1)
   G3: recibe CAR-1 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 9
- Repartos completos puntuados en la revisión de combinaciones: 1
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | CAR-1 |  |
| 2 | C1 | BUS-1 |  |
| 3 | C2 | CAR-1 |  |
| 4 | C1 | BUS-1 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,11 ms, vehículos 0,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 1 reparto que podía igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c04"></a>

### E1-C04. Restricción cuando la gira no trae vehículo

**Qué se comprueba:** Solo el microbús le alcanza a la gira 4 y C2 no lo maneja, pero el vehículo no viene puesto.

**Qué pasó:** Como el chofer se elige antes que el vehículo, la gira 4 queda con C2 y sin vehículo. Para la gira 2 sí reacomoda: mueve la gira 1 al microbús y libera el sedán para C2. Con la gira 4 intenta partirla en dos viajes, no lo logra (C1 está ocupado) y no le cambia el chofer.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: BUS-1 (microbús, 15), CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 12 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3] > C2 lleva 0 h, le sirven [G1,G2,G3]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3] > C2 lleva 0,5 h, le sirven [G3]
pone G3 a C1
turnos (prioridad interna 4): C2 lleva 0,5 h, le sirven [G4]
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C1 G4=C2 -> no mejora
prueba G1=- G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=- -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=- -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (3 pasadas)</summary>

```text
-- pasada de vehículos
   G1: recibe CAR-1 (intentos: 1)
   G2: recibe CAR-1 (intentos: 2)
   G3: recibe CAR-1 (intentos: 1)
   G4: sin vehículo (intentos: 1)
-- pasada de vehículos
   G4: sin vehículo (intentos: 1)
-- pasada de choferes
   [4. Llenar el sobresueldo]
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [5. Repartir lo que queda]
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [6. Reacomodar]
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G1=C1 G2=C2 G3=C1 G4.1=C2 -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 4
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 3 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | BUS-1 |  |
| 2 | C2 | CAR-1 |  |
| 3 | C1 | CAR-1 |  |
| 4 | C2 | - | El chofer C2 no puede conducir los vehículos con capacidad suficiente para esta gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,03 ms, vehículos 1,37 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c05"></a>

### E1-C05. Descanso entre un día y otro

**Qué se comprueba:** Los horarios cambian el descanso de cada chofer (tu caso de prueba 3).

**Qué pasó:** El primer reparto es tu opción 3; al reacomodar pasa a la opción 4 porque así ambos descansan 19 horas.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 08:00 | 13:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 13:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 8; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G3] > C2 lleva 0 h, le sirven [G1,G3]
pone G1 a C1
pone G3 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso 18 h, acumulado 0,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a C2, G2 de C2 a C1
rechaza G1 de C2 a C1, G2 de C1 a C2   (x3)
rechaza G3 de C2 a C1, G4 de C1 a C2   (x4)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 8
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 0 h | 0 h | 0 | 19 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,12 ms, vehículos 0,58 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c06"></a>

### E1-C06. Giras del mismo día que no se cruzan

**Qué se comprueba:** Una persona podría hacer las dos giras del día; ver si lo evita.

**Qué pasó:** Hay 16 formas de cubrir las 4 giras. Elige una en la que nadie hace las dos giras del mismo día.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 10:00 | 2 | 3 |  |
| 2 | lun 4 13:00 | 16:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 10:00 | 2 | 3 |  |
| 4 | mar 5 13:00 | 16:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 23; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 16; ramas descartadas porque dejarían giras sin atender: 15 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G3] > C2 lleva 0 h, le sirven [G1,G3]
pone G1 a C1
pone G3 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso 15 h, acumulado 0,5 h) > C1 (ya trabaja ese día, extras 0 h, descanso 3 h, acumulado 0,5 h)] -> elige C2
pone G2 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 27 h, acumulado 0,5 h) > C2 (ya trabaja ese día, extras 0 h, descanso 3 h, acumulado 0,5 h)] -> elige C1
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2
ACEPTA G1 de C1 a C2, G2 de C2 a C1
rechaza G2 de C1 a C2   (x2)
rechaza G1 de C2 a C1, G2 de C1 a C2   (x3)
rechaza G2 de C1 a C2, G3 de C2 a C1   (x4)
rechaza G3 de C2 a C1   (x2)
rechaza G3 de C2 a C1, G4 de C1 a C2   (x4)
rechaza G4 de C1 a C2   (x2)
rechaza G1 de C2 a C1, G4 de C1 a C2   (x3)
rechaza G1 de C2 a C1
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 30, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no mejora   (x2)
prueba G1=C2 G2=C2 G3=C2 G4=C2 -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no mejora   (x2)
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no mejora   (x2)
prueba G1=C1 G2=C1 G3=C1 G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no mejora   (x2)
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C2 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C2 G3=C2 G4=C2 -> no mejora
combinación G1=C2 G2=C2 G3=C1 G4=C1 -> no mejora
combinación G1=C2 G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 23
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 16
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 0 h | 0 h | 0 | 21 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 21 h |

**Comprobaciones independientes**

- Tiempo: choferes 5,09 ms, vehículos 0,41 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 16 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c07"></a>

### E1-C07. Nadie puede manejar la gira 4

**Qué se comprueba:** Restricción imposible de cumplir.

**Qué pasó:** La gira 4 queda sin chofer, con el motivo escrito. Las otras tres se reparten con normalidad.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | no maneja microbús |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: BUS-1 (microbús, 15), CAR-1 (sedán, 4), CAR-2 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 | ya trae BUS-1 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 3 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 10 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque dejarían giras sin atender: 15; ramas descartadas porque rompen una regla: 2 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=- |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=- |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=- |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=- |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3] > C2 lleva 0 h, le sirven [G1,G2,G3]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3] > C2 lleva 0,5 h, le sirven [G3]
pone G3 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [] | descartados [C1: no puede manejar ese vehículo; C2: no puede manejar ese vehículo] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G3 de C1 a C2
G4: en orden de preferencia [] | descartados [C1: no puede manejar ese vehículo; C2: no puede manejar ese vehículo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 14, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C1 G4=- -> no mejora
prueba G1=- G2=C2 G3=C2 G4=- -> no mejora
prueba G1=C1 G2=C2 G3=C2 G4=- -> no mejora   (x2)
prueba G1=C1 G2=- G3=C1 G4=- -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=- -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=- -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=- -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=- -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=- -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=- -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=- -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=- -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe CAR-1 (intentos: 1)
   G2: recibe CAR-2 (intentos: 1)
   G3: recibe CAR-1 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 3
- Repartos probados moviendo giras en la búsqueda: 10
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 3 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | CAR-1 |  |
| 2 | C2 | CAR-2 |  |
| 3 | C1 | CAR-1 |  |
| 4 | - | BUS-1 | El chofer C1 no está habilitado para el tipo de vehículo cargado en la gira. El chofer C2 no está habilitado para el tipo de vehículo cargado en la gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 2 | 0 | 0,5 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 1,43 ms, vehículos 0,4 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c08"></a>

### E1-C08. Faltan choferes: decide la prioridad

**Qué se comprueba:** Tres giras a la misma hora y solo dos choferes.

**Qué pasó:** Queda fuera la gira 1, que es la de menor prioridad (4).

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 5 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 12; combinaciones completas puntuadas: 4; ramas descartadas porque dejarían giras sin atender: 7 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=-  G2=C1  G3=C2  G4=C2 |
| 6. Después de reacomodar | G1=-  G2=C1  G3=C2  G4=C2 |
| 7. Después de la búsqueda | G1=-  G2=C1  G3=C2  G4=C2 |
| 8. Resultado | G1=-  G2=C1  G3=C2  G4=C2 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G4 a C2
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de nadie a C2, G3 de C2 a nadie
rechaza G2 de C1 a C2, G3 de C2 a C1   (x2)
rechaza G1 de nadie a C1, G2 de C1 a nadie
rechaza G4 de C2 a C1
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=- G3=C2 G4=C2 -> no mejora   (x2)
prueba G1=C2 G2=C1 G3=- G4=C2 -> no mejora   (x2)
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora   (x2)
prueba G1=- G2=C2 G3=C2 G4=C2 -> no válido
prueba G1=- G2=C1 G3=C1 G4=C2 -> no válido
prueba G1=- G2=C2 G3=C1 G4=C2 -> no mejora
prueba G1=- G2=C2 G3=C2 G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=- G2=C1 G3=C2 G4=C2 -> no mejora
combinación G1=- G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 5
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 3 de 4. Con vehículo: 3 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-02 |  |
| 4 | C2 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2 | 0 | 0 h | 0 h | 0 | - |
| C2 | 3, 4 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,65 ms, vehículos 0,46 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c09"></a>

### E1-C09. Orden especial de prioridades

**Qué se comprueba:** Cuatro giras a la misma hora: ver qué gana entre prioridad 1 chica, Servicios Generales, prioridad 1 grande y prioridad 2.

**Qué pasó:** Atiende primero la prioridad 1 de menos de 5 pasajeros (gira 4) y luego la de Servicios Generales prioridad 6 (gira 3). Quedan fuera la prioridad 1 de grupo grande y la prioridad 2.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 1 | 8 |  |
| 3 | lun 4 08:00 | 12:00 | 6 | 3 | Servicios Generales |
| 4 | lun 4 08:00 | 12:00 | 1 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 15 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 10; combinaciones completas puntuadas: 2; ramas descartadas porque dejarían giras sin atender: 3 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=-  G2=-  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=-  G2=-  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=-  G2=-  G3=C2  G4=C1 |
| 8. Resultado | G1=-  G2=-  G3=C2  G4=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G4 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de nadie a C2, G3 de C2 a nadie
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
rechaza G2 de nadie a C1, G4 de C1 a nadie
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 17, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C1 G3=C2 G4=C1 -> no válido
prueba G1=- G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=- G2=C1 G3=C2 G4=- -> no mejora   (x2)
prueba G1=- G2=C2 G3=- G4=C1 -> no mejora   (x2)
prueba G1=C1 G2=- G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=- G3=C2 G4=C1 -> no válido
prueba G1=C1 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=- G3=- G4=C1 -> no mejora
prueba G1=- G2=- G3=C2 G4=C2 -> no válido
prueba G1=- G2=- G3=C1 G4=C1 -> no válido
prueba G1=- G2=- G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=- G2=- G3=C2 G4=C1 -> no mejora
combinación G1=- G2=- G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G4: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 4
- Repartos probados moviendo giras en la búsqueda: 15
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 2 de 4. Con vehículo: 2 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 4 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 2 | - | - | El chofer C1 ya está asignado a la gira 4 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 3 | C2 | MIC-02 |  |
| 4 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 4 | 0 | 0 h | 0 h | 0 | - |
| C2 | 3 | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 2,06 ms, vehículos 0,38 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c10"></a>

### E1-C10. Chofer puesto a mano

**Qué se comprueba:** La gira 1 ya trae a C2; ver que lo respete y reparta el resto.

**Qué pasó:** Respeta a C2 en la gira 1 y reparte el resto alrededor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 | ya trae a C2 |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 3 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 9 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 2; ramas descartadas porque rompen una regla: 3; ramas descartadas porque dejarían giras sin atender: 4 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=C2  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G2,G3,G4] > C2 lleva 0,5 h, le sirven [G3,G4]
pone G2 a C1
pone G3 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4]
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 11, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 3 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 2
- Repartos probados moviendo giras en la búsqueda: 9
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,25 ms, vehículos 0,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 3; fijas por regla: 1.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c11"></a>

### E1-C11. El responsable de la gira es chofer

**Qué se comprueba:** El responsable de la gira 1 es el Chofer 2.

**Qué pasó:** La gira 1 queda fija con C2 por ser su responsable y el resto se acomoda alrededor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 | responsable: Chofer 2 |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | asignaciones hechas: 1 |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 3 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 9 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 2; ramas descartadas porque rompen una regla: 3; ramas descartadas porque dejarían giras sin atender: 4 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>1. El responsable maneja su gira: detalle</summary>

```text
pone G1 a C2
```

</details>

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G2,G3,G4] > C2 lleva 0,5 h, le sirven [G3,G4]
pone G2 a C1
pone G3 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4]
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 11, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 3 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 2
- Repartos probados moviendo giras en la búsqueda: 9
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,16 ms, vehículos 0,34 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 3; fijas por regla: 1.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c12"></a>

### E1-C12. Descanso contra sobresueldo parejo

**Qué se comprueba:** Una gira temprana da sobresueldo y otra no; ver qué pesa más.

**Qué pasó:** Entre repartir el sobresueldo 2,5 y 2,5 horas o dar mejor descanso, gana el descanso: C2 queda con 5 horas y C1 con 0.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:30 | 16:30 | 2 | 3 |  |
| 3 | mar 5 05:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:30 | 16:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 8; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G3] > C2 lleva 0 h, le sirven [G1,G3]
pone G1 a C1
pone G3 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso 12,5 h, acumulado 2,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 19,5 h, acumulado 2,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a C2, G2 de C2 a C1
rechaza G1 de C2 a C1, G2 de C1 a C2   (x3)
rechaza G3 de C2 a C1, G4 de C1 a C2   (x4)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 8
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 0 h | 0 h | 0 | 15 h |
| C2 | 1, 3 | 0 | 5 h | 0 h | 0 | 17 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,2 ms, vehículos 0,36 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c13"></a>

### E1-C13. Un chofer con horario de tarde

**Qué se comprueba:** C2 trabaja de 12:00 a 20:00.

**Qué pasó:** Le da las giras de la mañana al chofer de tarde: así sus horas cuentan como sobresueldo (15 horas entre ambos en vez de 3). Lo primero que premia es acercar a todos al 95 %.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 12:00 - 20:00 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 14:00 | 2 | 3 |  |
| 2 | lun 4 11:00 | 19:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 14:00 | 2 | 3 |  |
| 4 | mar 5 11:00 | 19:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 8; cambios aceptados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4] > C2 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4] > C2 lleva 1 h, le sirven [G3,G4]
pone G3 a C1
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a C2, G2 de C2 a C1
rechaza G1 de C2 a C1, G2 de C1 a C2   (x3)
ACEPTA G3 de C1 a C2, G4 de C2 a C1
rechaza G3 de C2 a C1, G4 de C1 a C2   (x3)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 8
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 5 h | 0 h | 0 | 16 h |
| C2 | 1, 3 | 0 | 10 h | 0 h | 0 | 17 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,37 ms, vehículos 0,5 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c14"></a>

### E1-C14. Tope de 12 horas en un día

**Qué se comprueba:** Cuatro giras el mismo día; juntar dos pasa de 12 horas.

**Qué pasó:** Solo atiende 2 de 4: una persona no puede juntar mañana y tarde (14 horas). Entre las posibles se queda con las dos de la tarde, porque suman más sobresueldo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 05:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 13:00 | 20:00 | 2 | 3 |  |
| 4 | lun 4 13:00 | 20:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 7; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 46; mejoras aplicadas: 1 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 56; combinaciones completas puntuadas: 24; ramas descartadas porque dejarían giras sin atender: 14 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=-  G4=- |
| 6. Después de reacomodar | G1=-  G2=C2  G3=C1  G4=- |
| 7. Después de la búsqueda | G1=-  G2=-  G3=C1  G4=C2 |
| 8. Resultado | G1=-  G2=-  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4] > C2 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C1
pone G2 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [] | descartados [C1: pasaría de 12 h ese día; C2: pasaría de 12 h ese día] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: pasaría de 12 h ese día; C2: pasaría de 12 h ese día] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a nadie, G3 de nadie a C1
rechaza G1 de nadie a C2, G2 de C2 a nadie   (x2)
rechaza G2 de C2 a C1, G3 de C1 a C2   (x3)
G1: en orden de preferencia [] | descartados [C1: pasaría de 12 h ese día; C2: se le cruza con otra gira] -> queda sin chofer   (x3)
G4: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: pasaría de 12 h ese día] -> queda sin chofer   (x3)
rechaza G1 de nadie a C1, G3 de C1 a nadie
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 43, mejoras 1, revisó todo: sí, llegó al tope: no
quita G2 a C2
pone G4 a C2
G1: en orden de preferencia [] | descartados [C1: pasaría de 12 h ese día; C2: pasaría de 12 h ese día] -> queda sin chofer
G2: en orden de preferencia [] | descartados [C1: pasaría de 12 h ese día; C2: pasaría de 12 h ese día] -> queda sin chofer
fin de la vuelta: repartos puntuados 27, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C2 G3=C1 G4=- -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=- -> no válido
prueba G1=C1 G2=C2 G3=- G4=- -> no mejora
prueba G1=C2 G2=- G3=C1 G4=- -> no mejora   (x6)
prueba G1=- G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=- G2=C2 G3=C1 G4=C2 -> no válido   (x3)
prueba G1=- G2=C2 G3=- G4=C1 -> no mejora
prueba G1=- G2=- G3=C1 G4=C2 -> mejora
APLICA G1=- G2=- G3=C1 G4=C2
prueba G1=C1 G2=- G3=- G4=C2 -> no mejora   (x5)
prueba G1=- G2=- G3=C2 G4=C2 -> no válido   (x3)
prueba G1=- G2=- G3=C1 G4=C1 -> no válido   (x3)
prueba G1=- G2=- G3=C2 G4=C1 -> no mejora   (x3)
prueba G1=C1 G2=- G3=C1 G4=C2 -> no válido   (x2)
prueba G1=C2 G2=- G3=C1 G4=C2 -> no válido   (x2)
prueba G1=- G2=C1 G3=C1 G4=C2 -> no válido   (x2)
prueba G1=- G2=C1 G3=- G4=C2 -> no mejora   (x2)
prueba G1=- G2=C2 G3=C1 G4=- -> no mejora   (x2)
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=- G4=- -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- -> no mejora
combinación G1=C1 G2=- G3=- G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=- G4=- -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- -> no mejora
combinación G1=C2 G2=- G3=- G4=C1 -> no mejora
combinación G1=- G2=C1 G3=C2 G4=- -> no mejora
combinación G1=- G2=C1 G3=- G4=C2 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=- -> no mejora
combinación G1=- G2=C2 G3=- G4=C1 -> no mejora
combinación G1=- G2=- G3=C1 G4=C2 -> no mejora
combinación G1=- G2=- G3=C2 G4=C1 -> no mejora
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=- G4=- -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- -> no mejora
combinación G1=C1 G2=- G3=- G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=- G4=- -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- -> no mejora
combinación G1=C2 G2=- G3=- G4=C1 -> no mejora
combinación G1=- G2=C1 G3=C2 G4=- -> no mejora
combinación G1=- G2=C1 G3=- G4=C2 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=- -> no mejora
combinación G1=- G2=C2 G3=- G4=C1 -> no mejora
combinación G1=- G2=- G3=C1 G4=C2 -> no mejora
combinación G1=- G2=- G3=C2 G4=C1 -> no mejora
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 7
- Repartos probados moviendo giras en la búsqueda: 46
- Repartos completos puntuados en la revisión de combinaciones: 24
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 2 de 4. Con vehículo: 2 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya trabaja 7 horas el 04/05/2026 y esta gira le suma 7, lo que supera el máximo de 12 horas por día. El chofer C2 ya trabaja 7 horas el 04/05/2026 y esta gira le suma 7, lo que supera el máximo de 12 horas por día. |
| 2 | - | - | El chofer C1 ya trabaja 7 horas el 04/05/2026 y esta gira le suma 7, lo que supera el máximo de 12 horas por día. El chofer C2 ya trabaja 7 horas el 04/05/2026 y esta gira le suma 7, lo que supera el máximo de 12 horas por día. |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3 | 0 | 3,5 h | 0 h | 0 | - |
| C2 | 4 | 0 | 3,5 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 2,98 ms, vehículos 0,39 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 12 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c15"></a>

### E1-C15. Fin de semana sin sobresueldo acumulado

**Qué se comprueba:** Cuatro giras de fin de semana de prioridad 2 y nadie con 95 %.

**Qué pasó:** No asigna ninguna: todas generan horas extra y nadie tiene el 95 % de sobresueldo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 9 07:00 | 12:00 | 2 | 3 |  |
| 2 | sáb 9 07:00 | 12:00 | 2 | 3 |  |
| 3 | dom 10 07:00 | 12:00 | 2 | 3 |  |
| 4 | dom 10 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 12 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 16; combinaciones completas puntuadas: 49 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=-  G2=-  G3=-  G4=- |
| 6. Después de reacomodar | G1=-  G2=-  G3=-  G4=- |
| 7. Después de la búsqueda | G1=-  G2=-  G3=-  G4=- |
| 8. Resultado | G1=-  G2=-  G3=-  G4=- |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G2: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G2: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 61, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=- G3=- G4=- -> no válido
prueba G1=C2 G2=- G3=- G4=- -> no válido
prueba G1=- G2=C1 G3=- G4=- -> no válido
prueba G1=- G2=C2 G3=- G4=- -> no válido
prueba G1=- G2=- G3=C1 G4=- -> no válido
prueba G1=- G2=- G3=C2 G4=- -> no válido
prueba G1=- G2=- G3=- G4=C1 -> no válido
prueba G1=- G2=- G3=- G4=C2 -> no válido
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no válida
combinación G1=C1 G2=C2 G3=C1 G4=- -> no válida
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no válida
combinación G1=C1 G2=C2 G3=C2 G4=- -> no válida
combinación G1=C1 G2=C2 G3=- G4=C1 -> no válida
combinación G1=C1 G2=C2 G3=- G4=C2 -> no válida
combinación G1=C1 G2=C2 G3=- G4=- -> no válida
combinación G1=C1 G2=- G3=C1 G4=C2 -> no válida
combinación G1=C1 G2=- G3=C1 G4=- -> no válida
combinación G1=C1 G2=- G3=C2 G4=C1 -> no válida
combinación G1=C1 G2=- G3=C2 G4=- -> no válida
combinación G1=C1 G2=- G3=- G4=C1 -> no válida
combinación G1=C1 G2=- G3=- G4=C2 -> no válida
combinación G1=C1 G2=- G3=- G4=- -> no válida
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no válida
combinación G1=C2 G2=C1 G3=C1 G4=- -> no válida
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no válida
combinación G1=C2 G2=C1 G3=C2 G4=- -> no válida
combinación G1=C2 G2=C1 G3=- G4=C1 -> no válida
combinación G1=C2 G2=C1 G3=- G4=C2 -> no válida
combinación G1=C2 G2=C1 G3=- G4=- -> no válida
combinación G1=C2 G2=- G3=C1 G4=C2 -> no válida
combinación G1=C2 G2=- G3=C1 G4=- -> no válida
combinación G1=C2 G2=- G3=C2 G4=C1 -> no válida
combinación G1=C2 G2=- G3=C2 G4=- -> no válida
combinación G1=C2 G2=- G3=- G4=C1 -> no válida
combinación G1=C2 G2=- G3=- G4=C2 -> no válida
combinación G1=C2 G2=- G3=- G4=- -> no válida
combinación G1=- G2=C1 G3=C1 G4=C2 -> no válida
combinación G1=- G2=C1 G3=C1 G4=- -> no válida
combinación G1=- G2=C1 G3=C2 G4=C1 -> no válida
combinación G1=- G2=C1 G3=C2 G4=- -> no válida
combinación G1=- G2=C1 G3=- G4=C1 -> no válida
combinación G1=- G2=C1 G3=- G4=C2 -> no válida
combinación G1=- G2=C1 G3=- G4=- -> no válida
combinación G1=- G2=C2 G3=C1 G4=C2 -> no válida
combinación G1=- G2=C2 G3=C1 G4=- -> no válida
combinación G1=- G2=C2 G3=C2 G4=C1 -> no válida
combinación G1=- G2=C2 G3=C2 G4=- -> no válida
combinación G1=- G2=C2 G3=- G4=C1 -> no válida
combinación G1=- G2=C2 G3=- G4=C2 -> no válida
combinación G1=- G2=C2 G3=- G4=- -> no válida
combinación G1=- G2=- G3=C1 G4=C2 -> no válida
combinación G1=- G2=- G3=C1 G4=- -> no válida
combinación G1=- G2=- G3=C2 G4=C1 -> no válida
combinación G1=- G2=- G3=C2 G4=- -> no válida
combinación G1=- G2=- G3=- G4=C1 -> no válida
combinación G1=- G2=- G3=- G4=C2 -> no válida
combinación G1=- G2=- G3=- G4=- -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 12
- Repartos completos puntuados en la revisión de combinaciones: 49
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 0 de 4. Con vehículo: 0 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 2 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 3 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 4 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | ninguna | 0 | 0 h | 0 h | 0 | - |
| C2 | ninguna | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 1,47 ms, vehículos 0,23 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 1 reparto que podía igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c16"></a>

### E1-C16. Obligatorias de fin de semana

**Qué se comprueba:** Las mismas giras con prioridad 1 y menos de 5 pasajeros.

**Qué pasó:** Las asigna todas por ser obligatorias y deja una advertencia en cada una.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 9 07:00 | 12:00 | 1 | 3 |  |
| 2 | sáb 9 07:00 | 12:00 | 1 | 3 |  |
| 3 | dom 10 07:00 | 12:00 | 1 | 3 |  |
| 4 | dom 10 07:00 | 12:00 | 1 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 4 |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | nada que hacer |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2 |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G1: pueden [C1,C2] -> cubre C1
pone G1 a C1
obligatoria G2: pueden [C2] -> cubre C2
pone G2 a C2
obligatoria G3: pueden [C1,C2] -> cubre C1
pone G3 a C1
obligatoria G4: pueden [C2] -> cubre C2
pone G4 a C2
quita G1 a C1
quita G3 a C1
intento de pasar las obligatorias de C1 a otro chofer: se deshace
quita G2 a C2
quita G4 a C2
intento de pasar las obligatorias de C2 a otro chofer: se deshace
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 0
- Repartos completos puntuados en la revisión de combinaciones: 1
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 0 h | 10 h | 1 | 19 h |
| C2 | 2, 4 | 0 | 0 h | 10 h | 1 | 19 h |

Avisos del programa:

- Gira 1: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 2: Asignada a C2 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 3: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 4: Asignada a C2 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 2 ms, vehículos 0,36 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana); C2 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Mejor reparto: no hay giras que el programa pueda mover (todas quedan fijas por regla), así que no hay combinaciones que comparar.

<a id="e1-c17"></a>

### E1-C17. Tope de fines de semana

**Qué se comprueba:** Solo C1 puede manejar y hay obligatorias en 4 sábados de un mes con 5 fines de semana.

**Qué pasó:** C1 toma 3 sábados. El cuarto queda libre por el tope de 3 fines de semana.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 1 vehículo.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja sedán |

Vehículos: CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 2 08:00 | 12:00 | 1 | 3 | ya trae CAR-1 |
| 2 | sáb 9 08:00 | 12:00 | 1 | 3 | ya trae CAR-1 |
| 3 | sáb 16 08:00 | 12:00 | 1 | 3 | ya trae CAR-1 |
| 4 | sáb 23 08:00 | 12:00 | 1 | 3 | ya trae CAR-1 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 3 |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 2 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 1; combinaciones completas puntuadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C1  G3=C1  G4=- |
| 6. Después de reacomodar | G1=C1  G2=C1  G3=C1  G4=- |
| 7. Después de la búsqueda | G1=C1  G2=C1  G3=C1  G4=- |
| 8. Resultado | G1=C1  G2=C1  G3=C1  G4=- |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G1: pueden [C1] -> cubre C1
pone G1 a C1
obligatoria G2: pueden [C1] -> cubre C1
pone G2 a C1
obligatoria G3: pueden [C1] -> cubre C1
pone G3 a C1
quita G1 a C1
quita G2 a C1
quita G3 a C1
intento de pasar las obligatorias de C1 a otro chofer: se deshace
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [] | descartados [C1: pasaría del tope de fines de semana; C2: no puede manejar ese vehículo] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
G4: en orden de preferencia [] | descartados [C1: pasaría del tope de fines de semana; C2: no puede manejar ese vehículo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 3, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C1 G3=C1 G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 1 (límite para revisar todo: 16)
combinación G1=C1 G2=C1 G3=C1 G4=- -> no mejora
```

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 2
- Repartos completos puntuados en la revisión de combinaciones: 1
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 3 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | CAR-1 |  |
| 2 | C1 | CAR-1 |  |
| 3 | C1 | CAR-1 |  |
| 4 | - | CAR-1 | Con esta gira el chofer C1 trabajaría 4 fines de semana del mes, por encima del máximo de 3 por chofer. El chofer C2 no está habilitado para el tipo de vehículo cargado en la gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 2, 3 | 0 | 0 h | 12 h | 3 | 164 h |
| C2 | ninguna | 0 | 0 h | 0 h | 0 | - |

Avisos del programa:

- Gira 1: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 2: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 3: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 1,38 ms, vehículos 0,22 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Giras que se pueden mover: 1; fijas por regla: 3.
- Fuerza bruta independiente (terminó; revisó 1 reparto que podía igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c18"></a>

### E1-C18. Tope de 60 horas extra

**Qué se comprueba:** Igual que el anterior pero con sábados de 23,5 horas.

**Qué pasó:** C1 toma 2 sábados (47 horas extra). El tercero pasaría de 60, así que queda libre. Ojo: el motivo que muestra el programa habla del 95 % de sobresueldo, cuando lo que de verdad lo bloquea es el tope de 60 horas.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 1 vehículo.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja sedán |

Vehículos: CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 2 00:00 | 23:30 | 1 | 3 | ya trae CAR-1 |
| 2 | sáb 9 00:00 | 23:30 | 1 | 3 | ya trae CAR-1 |
| 3 | sáb 16 00:00 | 23:30 | 1 | 3 | ya trae CAR-1 |
| 4 | sáb 23 00:00 | 23:30 | 1 | 3 | ya trae CAR-1 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 2 |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 4 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 2; combinaciones completas puntuadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C1  G3=-  G4=- |
| 6. Después de reacomodar | G1=C1  G2=C1  G3=-  G4=- |
| 7. Después de la búsqueda | G1=C1  G2=C1  G3=-  G4=- |
| 8. Resultado | G1=C1  G2=C1  G3=-  G4=- |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G1: pueden [C1] -> cubre C1
pone G1 a C1
obligatoria G2: pueden [C1] -> cubre C1
pone G2 a C1
quita G1 a C1
quita G2 a C1
intento de pasar las obligatorias de C1 a otro chofer: se deshace
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: no puede manejar ese vehículo] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: no puede manejar ese vehículo] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: no puede manejar ese vehículo] -> queda sin chofer   (x2)
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: no puede manejar ese vehículo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 5, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C1 G3=C1 G4=- -> no válido
prueba G1=C1 G2=C1 G3=- G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 2 (límite para revisar todo: 16)
combinación G1=C1 G2=C1 G3=- G4=- -> no mejora
```

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 4
- Repartos completos puntuados en la revisión de combinaciones: 1
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 2 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | CAR-1 |  |
| 2 | C1 | CAR-1 |  |
| 3 | - | CAR-1 | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). El chofer C2 no está habilitado para el tipo de vehículo cargado en la gira. |
| 4 | - | CAR-1 | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). El chofer C2 no está habilitado para el tipo de vehículo cargado en la gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 2 | 0 | 0 h | 47 h | 2 | 144,5 h |
| C2 | ninguna | 0 | 0 h | 0 h | 0 | - |

Avisos del programa:

- Gira 1: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 2: Asignada a C1 con sobresueldo al 0% (0 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 1,46 ms, vehículos 0,21 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Giras que se pueden mover: 2; fijas por regla: 2.
- Fuerza bruta independiente (terminó; revisó 1 reparto que podía igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c19"></a>

### E1-C19. Periféricas

**Qué se comprueba:** Giras a Ulloa en turnos fijos; C1 cubre mañanas y C2 la tarde.

**Qué pasó:** Cada turno va al chofer de Periféricas con el horario que corresponde. Quedan fijas, así que no hay combinaciones que comparar.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | cubre Periféricas |
| C2 | 12:00 - 20:00 | cubre Periféricas |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 06:30 | 12:00 | 6 | 12 | a Ulloa, Servicios Generales |
| 2 | lun 4 12:00 | 22:00 | 6 | 12 | a Ulloa, Servicios Generales |
| 3 | mar 5 06:30 | 17:30 | 6 | 12 | a Ulloa, Servicios Generales |
| 4 | mar 5 12:00 | 22:00 | 6 | 12 | a Ulloa, Servicios Generales |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | asignaciones hechas: 4 |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | nada que hacer |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2 |

<details><summary>2. Periféricas: detalle</summary>

```text
pone G1 a C1
pone G2 a C2
pone G3 a C1
pone G4 a C2
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 0
- Repartos completos puntuados en la revisión de combinaciones: 1
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 3 h | 0 h | 0 | 18,5 h |
| C2 | 2, 4 | 0 | 4 h | 0 h | 0 | 14 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,58 ms, vehículos 0,48 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Mejor reparto: no hay giras que el programa pueda mover (todas quedan fijas por regla), así que no hay combinaciones que comparar.

<a id="e1-c20"></a>

### E1-C20. Gira de varios días

**Qué se comprueba:** La gira 1 dura de lunes a miércoles.

**Qué pasó:** Quien toma la gira de tres días no puede hacer nada más en esos días; el otro chofer hace las tres restantes.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | mié 6 17:00 | 2 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 4 | mié 6 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 1 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | nada que hacer |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 2; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 7 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C2  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C2  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C2  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C2  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1] > C2 lleva 0 h, le sirven [G1]
pone G1 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G4 a C2
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 16, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C2 G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C2 G4=C2 -> no mejora
prueba G1=C1 G2=- G3=- G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C2 G4=- -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=- -> no mejora
prueba G1=C1 G2=C2 G3=C2 G4=- -> no mejora
prueba G1=C2 G2=C2 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no válido
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C2 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 0
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C2 | MIC-02 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1 | 0 | 8,5 h | 0 h | 0 | - |
| C2 | 2, 3, 4 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,36 ms, vehículos 0,34 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c21"></a>

### E1-C21. Giras que no participan

**Qué se comprueba:** Una no aprobada, una repetida y una con el regreso antes de la salida.

**Qué pasó:** Solo participan la gira 1 y la gira 4. La 4 queda sin chofer por sus datos. A la fila repetida se le copia el mismo chofer y vehículo aunque no cuente para las horas.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 | NO APROBADA |
| 1 | lun 4 08:00 | 12:00 | 2 | 3 | REPETIDA |
| 4 | mar 5 12:00 | 08:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 1 |
| 6. Reacomodar | cambios probados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 2 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 2; ramas descartadas porque dejarían giras sin atender: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G4=- |
| 5. Primer reparto | G1=C1  G4=- |
| 6. Después de reacomodar | G1=C1  G4=- |
| 7. Después de la búsqueda | G1=C1  G4=- |
| 8. Resultado | G1=C1  G4=- |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G1 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 4, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 -> no mejora   (x2)
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 1 (límite para revisar todo: 16)
combinación G1=C1 -> no mejora
combinación G1=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 9
- Cambios probados al reacomodar: 1
- Repartos probados moviendo giras en la búsqueda: 2
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 1 de 2. Con vehículo: 1 de 2.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | - | - | No participa |
| 1 | C1 | MIC-01 | No participa |
| 4 | - | - | La gira tiene datos incompletos o su regreso no es posterior a la salida. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1 | 0 | 0 h | 0 h | 0 | - |
| C2 | ninguna | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 0,76 ms, vehículos 0,24 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 1; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c22"></a>

### E1-C22. Choferes que no participan

**Qué se comprueba:** C2 pertenece a otra unidad.

**Qué pasó:** Solo trabaja C1; quedan dos giras sin chofer.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | de otra unidad |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 11 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 4; combinaciones completas puntuadas: 4; ramas descartadas porque dejarían giras sin atender: 4 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=-  G3=C1  G4=- |
| 6. Después de reacomodar | G1=C1  G2=-  G3=C1  G4=- |
| 7. Después de la búsqueda | G1=C1  G2=-  G3=C1  G4=- |
| 8. Resultado | G1=C1  G2=-  G3=C1  G4=- |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C1
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4]
pone G3 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: se le cruza con otra gira] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a nadie, G2 de nadie a C1
rechaza G3 de C1 a nadie, G4 de nadie a C1
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira] -> queda sin chofer   (x2)
G4: en orden de preferencia [] | descartados [C1: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 15, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C1 G3=C1 G4=- -> no válido
prueba G1=- G2=C1 G3=C1 G4=- -> no mejora   (x2)
prueba G1=- G2=C1 G3=- G4=- -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C1 -> no válido
prueba G1=C1 G2=- G3=- G4=C1 -> no mejora   (x2)
prueba G1=- G2=- G3=- G4=C1 -> no mejora
prueba G1=- G2=C1 G3=- G4=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=- G3=C1 G4=- -> no mejora
combinación G1=C1 G2=- G3=- G4=C1 -> no mejora
combinación G1=- G2=C1 G3=C1 G4=- -> no mejora
combinación G1=- G2=C1 G3=- G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16
- Cambios probados al reacomodar: 2
- Repartos probados moviendo giras en la búsqueda: 11
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 2 de 4. Con vehículo: 2 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | - | - | El chofer C1 ya está asignado a la gira 1 (del 04/05/2026 07:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 3 | C1 | MIC-01 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 3 (del 05/05/2026 07:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | ninguna | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 0,96 ms, vehículos 0,24 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c23"></a>

### E1-C23. Gira que necesita dos choferes a la vez

**Qué se comprueba:** La gira 1 (20 pasajeros, dos vehículos) compite con la gira 2, de grupo pequeño y misma prioridad.

**Qué pasó:** La gira de dos vehículos queda fuera completa: los grupos pequeños van antes y, al ocupar a un chofer, ya no alcanza para los dos viajes. No deja la gira a medias.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 2 | 20 | varios vehículos 10+10 |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 9 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 4; ramas descartadas porque dejarían giras sin atender: 7 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1.1=-  G1.2=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1.1=-  G1.2=-  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1.1=-  G1.2=-  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1.1=-  G1.2=-  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1.1=-  G1.2=-  G2=C1  G3=C2  G4=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
gira 1 con varios viajes: no se logra completar (intentos: 1)
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G3 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
gira 1 con varios viajes: no se logra completar (intentos: 1)
gira 1 con varios viajes: no se logra completar (intentos: 1)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de C1 a C2
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
gira 1 con varios viajes: no se logra completar (intentos: 1)
gira 1 con varios viajes: no se logra completar (intentos: 1)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 13, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=C2 G3=C2 G4=C1 -> no mejora   (x2)
prueba G2=C2 G3=C2 G4=- -> no mejora
prueba G2=C1 G3=C2 G4=- -> no mejora
prueba G2=C1 G3=- G4=C1 -> no mejora
prueba G2=C1 G3=C1 G4=C1 -> no válido
prueba G2=C1 G3=C2 G4=C2 -> no válido
prueba G2=C2 G3=C1 G4=C1 -> no válido
prueba G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 3 (límite para revisar todo: 16)
combinación G2=C1 G3=C2 G4=C1 -> no mejora
combinación G2=C1 G3=C1 G4=C2 -> no mejora
combinación G2=C2 G3=C2 G4=C1 -> no mejora
combinación G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (2 pasadas)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
-- pasada de choferes
   [4. Llenar el sobresueldo]
   gira 1 con varios viajes: no se logra completar (intentos: 1)
   [5. Repartir lo que queda]
   gira 1 con varios viajes: no se logra completar (intentos: 1)
   [6. Reacomodar]
   gira 1 con varios viajes: no se logra completar (intentos: 1)
   gira 1 con varios viajes: no se logra completar (intentos: 1)
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G2=C1 G3=C2 G4=C1 -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 243
- Cambios probados al reacomodar: 3
- Repartos probados moviendo giras en la búsqueda: 9
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 3 de 5. Con vehículo: 3 de 5.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 viaje 1 | - | - | No se encontró una combinación completa de choferes y vehículos para todos los viajes de esta gira, respetando capacidad, horarios y horas. Se conservaron las asignaciones existentes. |
| 1 viaje 2 | - | - | No se encontró una combinación completa de choferes y vehículos para todos los viajes de esta gira, respetando capacidad, horarios y horas. Se conservaron las asignaciones existentes. |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 3 | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 2,51 ms, vehículos 1,75 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 3; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c24"></a>

### E1-C24. Gira con dos vehículos y más prioridad

**Qué se comprueba:** Igual, pero la gira de dos vehículos es prioridad 1.

**Qué pasó:** Con prioridad 1, la gira de dos vehículos toma a los dos choferes y la gira 2 queda fuera.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 1 | 20 | varios vehículos 10+10 |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 8 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 4; combinaciones completas puntuadas: 2; ramas descartadas porque dejarían giras sin atender: 3 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1.1=-  G1.2=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1.1=C1  G1.2=C2  G2=-  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1.1=C1  G1.2=C2  G2=-  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1.1=C1  G1.2=C2  G2=-  G3=C1  G4=C2 |
| 8. Resultado | G1.1=C1  G1.2=C2  G2=-  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
gira 1 con varios viajes: no se logra completar (intentos: 1)
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
gira con varios viajes completa: G1.1=C1 con MIC-01, G1.2=C2 con MIC-02 (intentos: 2)
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G3: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G3 a C1
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 10, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1.1=C1 G1.2=C2 G2=C1 G3=C1 G4=C2 -> no válido
prueba G1.1=C1 G1.2=C2 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1.1=C1 G1.2=C2 G2=- G3=- G4=C2 -> no mejora
prueba G1.1=C1 G1.2=C2 G2=- G3=C1 G4=- -> no mejora
prueba G1.1=C1 G1.2=C2 G2=- G3=C2 G4=C2 -> no válido
prueba G1.1=C1 G1.2=C2 G2=- G3=C1 G4=C1 -> no válido
prueba G1.1=C1 G1.2=C2 G2=- G3=C2 G4=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 3 (límite para revisar todo: 16)
combinación G1.1=C1 G1.2=C2 G2=- G3=C1 G4=C2 -> no mejora
combinación G1.1=C1 G1.2=C2 G2=- G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (3 pasadas)</summary>

```text
-- pasada de choferes
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G1.1=C1 G1.2=C2 G3=C1 G4=C2 -> no mejora
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
-- pasada de choferes
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G1.1=C1 G1.2=C2 G3=C1 G4=C2 -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 243
- Cambios probados al reacomodar: 2
- Repartos probados moviendo giras en la búsqueda: 8
- Repartos completos puntuados en la revisión de combinaciones: 2
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 5. Con vehículo: 4 de 5.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 viaje 1 | C1 | MIC-01 |  |
| 1 viaje 2 | C2 | MIC-02 |  |
| 2 | - | - | El chofer C1 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 1, 4 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,45 ms, vehículos 2,38 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 3; fijas por regla: 2.
- Fuerza bruta independiente (terminó; revisó 2 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c25"></a>

### E1-C25. Viajes repetidos

**Qué se comprueba:** La gira 1 la hace una sola persona con el mismo vehículo en dos viajes.

**Qué pasó:** Los dos viajes quedan con la misma persona y el mismo vehículo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 2 | 30 | viajes repetidos 15+15 |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 8; ramas descartadas porque dejarían giras sin atender: 11 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1.1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1.1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1.1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1.1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1.1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G3 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
G1.1: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G1.1 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1.1 de C2 a C1, G2 de C1 a C2   (x2)
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1.1=C2 G2=- G3=C2 G4=C1 -> no mejora
prueba G1.1=C2 G2=- G3=C2 G4=- -> no mejora
prueba G1.1=C2 G2=C1 G3=C2 G4=- -> no mejora
prueba G1.1=- G2=C1 G3=C2 G4=C1 -> no mejora
prueba G1.1=- G2=C1 G3=- G4=C1 -> no mejora
prueba G1.1=C2 G2=C1 G3=- G4=C1 -> no mejora
prueba G1.1=C2 G2=C2 G3=C2 G4=C1 -> no válido
prueba G1.1=C2 G2=C1 G3=C1 G4=C1 -> no válido
prueba G1.1=C2 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1.1=C1 G2=C1 G3=C2 G4=C1 -> no válido
prueba G1.1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1.1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1.1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1.1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1.1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1.1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1.1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1.1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G1.1: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 4
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 5 de 5. Con vehículo: 5 de 5.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 viaje 1 | C2 | MIC-02 |  |
| 1 viaje 2 | C2 | MIC-02 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 1, 3 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,95 ms, vehículos 0,36 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c26"></a>

### E1-C26. Menos vehículos que giras a la vez

**Qué se comprueba:** Solo existe un vehículo para dos giras simultáneas.

**Qué pasó:** Todas reciben chofer, pero solo la mitad vehículo. No inventa ni pide vehículos prestados.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 1 vehículo.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: CAR-1 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 6; ramas descartadas porque dejarían giras sin atender: 9 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4] > C2 lleva 0 h, le sirven [G1,G2,G3,G4]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4] > C2 lleva 0,5 h, le sirven [G3,G4]
pone G3 a C1
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C1 G4=C2 -> no mejora
prueba G1=- G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=- -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=- -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no válido
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (3 pasadas)</summary>

```text
-- pasada de vehículos
   G1: recibe CAR-1 (intentos: 1)
   G2: sin vehículo (intentos: 2)
   G3: recibe CAR-1 (intentos: 1)
   G4: sin vehículo (intentos: 2)
-- pasada de vehículos
   G2: sin vehículo (intentos: 1)
   G4: sin vehículo (intentos: 1)
-- pasada de choferes
   [4. Llenar el sobresueldo]
   gira 2 con varios viajes: no se logra completar (intentos: 1)
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [5. Repartir lo que queda]
   gira 2 con varios viajes: no se logra completar (intentos: 1)
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [6. Reacomodar]
   gira 2 con varios viajes: no se logra completar (intentos: 1)
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   gira 2 con varios viajes: no se logra completar (intentos: 1)
   gira 4 con varios viajes: no se logra completar (intentos: 1)
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G1=C1 G2.1=C2 G3=C1 G4.1=C2 -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 4
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 2 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | CAR-1 |  |
| 2 | C2 | - | Los vehículos con capacidad suficiente están ocupados durante el horario de esta gira. |
| 3 | C1 | CAR-1 |  |
| 4 | C2 | - | Los vehículos con capacidad suficiente están ocupados durante el horario de esta gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3 | 0 | 1 h | 0 h | 0 | 19 h |
| C2 | 2, 4 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,62 ms, vehículos 1,71 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c27"></a>

### E1-C27. Grupo que no cabe en un vehículo

**Qué se comprueba:** Una sola gira de 28 pasajeros y vehículos de 15.

**Qué pasó:** Primero le pone chofer como una sola gira. Como ningún vehículo alcanza, la parte en dos viajes y busca un segundo chofer y dos vehículos.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 2 | 28 |  |
| 2 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 3 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 4 | jue 7 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 12 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 14 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 16; ramas descartadas porque dejarían giras sin atender: 15 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G3 a C2
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G4 a C1
G1: en orden de preferencia [C2 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G1 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C2 a C1
rechaza G1 de C2 a C1, G2 de C1 a C2   (x2)
rechaza G1 de C2 a C1, G4 de C1 a C2   (x2)
rechaza G2 de C1 a C2
rechaza G2 de C1 a C2, G3 de C2 a C1   (x2)
rechaza G3 de C2 a C1
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
rechaza G4 de C1 a C2
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 30, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G2=C2 G3=C2 G4=C1 -> no mejora   (x2)
prueba G1=C2 G2=C2 G3=C2 G4=C2 -> no mejora
prueba G1=C2 G2=C1 G3=C2 G4=C2 -> no mejora   (x2)
prueba G1=C1 G2=C1 G3=C2 G4=C1 -> no mejora   (x2)
prueba G1=C1 G2=C1 G3=C1 G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=C1 G4=C1 -> no mejora   (x2)
prueba G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
prueba G1=C1 G2=C1 G3=C2 G4=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 -> no mejora
prueba G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 -> no mejora
combinación G1=C2 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 -> no mejora
combinación G1=C2 G2=C2 G3=C2 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C2 -> no mejora
combinación G1=C2 G2=C2 G3=C1 G4=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C1 -> no mejora
combinación G1=C2 G2=C2 G3=C1 G4=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (3 pasadas)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G1: sin vehículo (intentos: 1)
-- pasada de vehículos
   G1: sin vehículo (intentos: 1)
-- pasada de choferes
   [4. Llenar el sobresueldo]
   gira 1 con varios viajes: no se logra completar (intentos: 1)
   [5. Repartir lo que queda]
   gira con varios viajes completa: G1.1=C2 con MIC-01, G1.2=C1 con MIC-02 (intentos: 2)
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G1.2=C1 G1.1=C2 G2=C1 G3=C2 G4=C1 -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 243
- Cambios probados al reacomodar: 12
- Repartos probados moviendo giras en la búsqueda: 14
- Repartos completos puntuados en la revisión de combinaciones: 16
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 5 de 5. Con vehículo: 5 de 5.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 viaje 1 | C2 | MIC-01 |  |
| 1 viaje 2 | C1 | MIC-02 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 2, 4 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 1, 3 | 0 | 0 h | 0 h | 0 | 44 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,09 ms, vehículos 1,36 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 16 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e1-c28"></a>

### E1-C28. Prioridad 1 grande en sábado

**Qué se comprueba:** Mes de 3 días hábiles (tope de 4 h de sobresueldo): la gira 3 exige que alguien llegue al 95 %.

**Qué pasó:** El primer reparto deja fuera la gira 3. La búsqueda del mejor reparto junta las giras 1 y 2 en C1 (llega al 95 %) y así C1 puede tomar el sábado: gana una gira atendida.

**Datos** - mayo 2026, 3 días hábiles (tope de sobresueldo 4 h; 95 % = 3,8 h). 2 choferes, 4 giras, 2 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:00 | 12:00 | 2 | 3 |  |
| 2 | mar 5 05:00 | 12:00 | 2 | 3 |  |
| 3 | sáb 9 08:00 | 12:00 | 1 | 8 |  |
| 4 | mié 6 08:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 1 |
| 6. Reacomodar | cambios probados: 7 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 3 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 30 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 33; ramas descartadas porque dejarían giras sin atender: 29; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=-  G4=C1 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=-  G4=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C1  G3=C1  G4=C2 |
| 8. Resultado | G1=C1  G2=C1  G3=C1  G4=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2] > C2 lleva 0 h, le sirven [G1,G2]
pone G1 a C1
pone G2 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 44 h, acumulado 2,5 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 2,5 h)] -> elige C1
pone G4 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G2 de C2 a C1
rechaza G2 de C2 a C1, G4 de C1 a C2   (x2)
rechaza G4 de C1 a C2
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 34, mejoras 1, revisó todo: sí, llegó al tope: no
quita G4 a C1
quita G2 a C2
pone G4 a C2
pone G2 a C1
pone G3 a C1
fin de la vuelta: repartos puntuados 30, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C2 G4=C1 G3=C1 -> no válido   (x2)
prueba G1=C1 G2=C2 G4=C1 G3=C2 -> no válido
prueba G1=C2 G2=C2 G4=C1 G3=C1 -> no válido
prueba G1=C2 G2=C2 G4=C2 G3=C1 -> no válido   (x2)
prueba G1=C1 G2=C2 G4=C2 G3=C1 -> no válido   (x3)
prueba G1=C1 G2=C1 G4=C1 G3=C2 -> no válido   (x2)
prueba G1=C2 G2=C2 G4=C1 G3=- -> no mejora   (x2)
prueba G1=C2 G2=C2 G4=C2 G3=- -> no mejora
prueba G1=C1 G2=C2 G4=C2 G3=- -> no mejora   (x3)
prueba G1=C1 G2=C1 G4=C1 G3=- -> no mejora   (x2)
prueba G1=C2 G2=C1 G4=C1 G3=- -> no mejora
prueba G1=C1 G2=C1 G4=C2 G3=- -> no mejora   (x2)
prueba G1=C2 G2=C1 G4=C2 G3=- -> no mejora
prueba G1=C2 G2=C1 G4=C2 G3=C1 -> no válido   (x2)
prueba G1=C1 G2=C1 G4=C1 G3=C1 -> no mejora   (x2)
prueba G1=C1 G2=C1 G4=C2 G3=C2 -> no válido
prueba G1=C2 G2=C1 G4=C1 G3=C1 -> no válido
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G4=C1 G3=C1 -> no válida
combinación G1=C1 G2=C2 G4=C2 G3=C1 -> no válida
combinación G1=C1 G2=C2 G4=- G3=C1 -> no válida
combinación G1=C1 G2=C1 G4=C1 G3=C1 -> MEJOR que la actual: se guarda
combinación G1=C1 G2=C1 G4=C2 G3=C1 -> MEJOR que la actual: se guarda
combinación G1=C2 G2=C2 G4=C1 G3=C1 -> no válida
combinación G1=C2 G2=C2 G4=C2 G3=C1 -> no válida
combinación G1=C2 G2=C1 G4=C1 G3=C1 -> no válida
combinación G1=C2 G2=C1 G4=C2 G3=C1 -> no válida
combinación G1=C1 G2=C2 G4=C1 G3=C2 -> no válida
combinación G1=C1 G2=C2 G4=C2 G3=C2 -> no válida
combinación G1=C1 G2=C1 G4=C1 G3=C2 -> no válida
combinación G1=C1 G2=C1 G4=C2 G3=C2 -> no válida
combinación G1=C2 G2=C2 G4=C1 G3=C2 -> mejora la actual pero no supera la guardada
combinación G1=C2 G2=C2 G4=C2 G3=C2 -> mejora la actual pero no supera la guardada
combinación G1=C2 G2=C1 G4=C1 G3=C2 -> no válida
combinación G1=C2 G2=C1 G4=C2 G3=C2 -> no válida
APLICA G1=C1 G2=C1 G4=C2 G3=C1
giras que se pueden mover en este momento: 4 (límite para revisar todo: 16)
combinación G1=C1 G2=C1 G4=C2 G3=C1 -> no mejora
combinación G1=C1 G2=C1 G4=C1 G3=C1 -> no mejora
combinación G1=C1 G2=C2 G4=C2 G3=C1 -> no válida
combinación G1=C1 G2=C2 G4=C1 G3=C1 -> no válida
combinación G1=C2 G2=C1 G4=C2 G3=C1 -> no válida
combinación G1=C2 G2=C1 G4=C1 G3=C1 -> no válida
combinación G1=C2 G2=C2 G4=C2 G3=C1 -> no válida
combinación G1=C2 G2=C2 G4=C1 G3=C1 -> no válida
combinación G1=C1 G2=C1 G4=C2 G3=C2 -> no válida
combinación G1=C1 G2=C1 G4=C1 G3=C2 -> no válida
combinación G1=C1 G2=C2 G4=C2 G3=C2 -> no válida
combinación G1=C1 G2=C2 G4=C1 G3=C2 -> no válida
combinación G1=C2 G2=C1 G4=C2 G3=C2 -> no válida
combinación G1=C2 G2=C1 G4=C1 G3=C2 -> no válida
combinación G1=C2 G2=C2 G4=C2 G3=C2 -> no mejora
combinación G1=C2 G2=C2 G4=C1 G3=C2 -> no mejora
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 81
- Cambios probados al reacomodar: 7
- Repartos probados moviendo giras en la búsqueda: 31
- Repartos completos puntuados en la revisión de combinaciones: 33
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 4. Con vehículo: 4 de 4.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 2, 3 | 0 | 4 h | 5 h | 1 | 17 h |
| C2 | 4 | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 2,26 ms, vehículos 0,32 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 4; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 2: 6 giras y 2 choferes

Primer salto: 6 giras. En los cinco casos revisa todo y la comprobación confirma el mejor reparto. En el mes mezclado quedan libres 3 giras de fin de semana: en tan pocos días nadie junta el 95 % de sobresueldo, así que en los meses chicos de prueba esas giras casi siempre quedan libres. Los casos de cada escenario son: A horarios iguales, B horarios y prioridades variados, C restricciones de vehículo, D faltan choferes y E mes mezclado.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E2-A](#e2-a) | Horarios iguales | 2 | 6 | 6 / 6 de 6 | Sí | 8 | 27 | 2,1 ms | Óptimo comprobado |
| [E2-B](#e2-b) | Horarios y prioridades variados | 2 | 6 | 6 / 6 de 6 | Sí | 16 | 27 | 4,3 ms | Óptimo comprobado |
| [E2-C](#e2-c) | Restricciones de vehículo | 2 | 6 | 6 / 6 de 6 | Sí | 4 | 23 | 4,3 ms | Óptimo comprobado |
| [E2-D](#e2-d) | Faltan choferes | 2 | 6 | 4 / 4 de 6 | Sí | 8 | 26 | 1,6 ms | Óptimo comprobado |
| [E2-E](#e2-e) | Mes mezclado | 2 | 6 | 3 / 3 de 6 | Sí | 196 | 23 | 2,1 ms | Óptimo comprobado |

<a id="e2-a"></a>

### E2-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 6 y vehículo a 6 de 6 filas. Revisó todo (8 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 6 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 6 | mié 6 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 6 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 6 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 27 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 8; ramas descartadas porque rompen una regla: 14; ramas descartadas porque dejarían giras sin atender: 21 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4,G5,G6] > C2 lleva 0,5 h, le sirven [G3,G4,G5,G6]
pone G3 a C1
pone G4 a C2
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G5,G6] > C2 lleva 1 h, le sirven [G5,G6]
pone G5 a C1
pone G6 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
rechaza G5 de C1 a C2, G6 de C2 a C1   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 35, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
prueba G1=- G2=C2 G3=- G4=C2 G5=C1 G6=C2 -> no mejora
prueba G1=- G2=C2 G3=C1 G4=C2 G5=- G6=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 G5=C1 G6=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C2 G5=- G6=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=C2 G5=- G6=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=- G5=C1 G6=C2 -> no mejora
prueba G1=C1 G2=- G3=C1 G4=C2 G5=C1 G6=- -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=- G5=C1 G6=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=- G5=C1 G6=- -> no mejora
prueba G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=- -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=C2 G5=C1 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C2 G5=C1 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C1 G5=C1 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C2 G5=C2 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C1 -> no válido
prueba G1=C2 G2=C1 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C1 G4=C1 G5=C1 G6=C2 -> no válido
prueba G1=C2 G2=C2 G3=C1 G4=C2 G5=C1 G6=C1 -> no válido
prueba G1=C1 G2=C1 G3=C2 G4=C2 G5=C1 G6=C2 -> no válido
prueba G1=C1 G2=C1 G3=C1 G4=C2 G5=C2 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C2 G4=C2 G5=C1 G6=C1 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C1 G5=C2 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 6 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 729
- Cambios probados al reacomodar: 6
- Repartos probados moviendo giras en la búsqueda: 27
- Repartos completos puntuados en la revisión de combinaciones: 8
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 6 de 6. Con vehículo: 6 de 6.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |
| 5 | C1 | MIC-01 |  |
| 6 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3, 5 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C2 | 2, 4, 6 | 0 | 1,5 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,09 ms, vehículos 0,37 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 6; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 8 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e2-b"></a>

### E2-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 6 y vehículo a 6 de 6 filas. Revisó todo (16 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 6 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 12:30 | 20:00 | 3 | 3 |  |
| 2 | lun 4 08:00 | 12:30 | 2 | 3 |  |
| 3 | mar 5 07:30 | 13:30 | 2 | 3 |  |
| 4 | mar 5 12:00 | 18:30 | 3 | 3 |  |
| 5 | mié 6 07:00 | 14:30 | 4 | 3 |  |
| 6 | mié 6 13:00 | 17:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 16; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 27 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 16; ramas descartadas porque rompen una regla: 32; ramas descartadas porque dejarían giras sin atender: 47 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C2  G4=C1  G5=C2  G6=C1 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C2  G4=C1  G5=C2  G6=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C2  G4=C1  G5=C2  G6=C1 |
| 8. Resultado | G1=C1  G2=C2  G3=C2  G4=C1  G5=C2  G6=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G6] > C2 lleva 0 h, le sirven [G6]
pone G6 a C1
turnos (prioridad interna 5): C2 lleva 0 h, le sirven [G1,G4] > C1 lleva 1 h, le sirven [G1,G4]
pone G1 a C2
pone G4 a C1
turnos (prioridad interna 7): C2 lleva 3,5 h, le sirven [G5]
pone G5 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso 23,5 h, acumulado 3 h) > C2 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 4 h)] -> elige C1
pone G2 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 11,5 h, acumulado 4 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G5 de C2 a C1, G6 de C1 a C2   (x4)
rechaza G1 de C2 a C1
ACEPTA G1 de C2 a C1, G2 de C1 a C2
rechaza G3 de C2 a C1, G4 de C1 a C2   (x4)
rechaza G2 de C2 a C1   (x2)
rechaza G1 de C1 a C2, G2 de C2 a C1   (x3)
rechaza G1 de C1 a C2
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 43, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=C2 G1=C2 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora   (x2)
prueba G2=C2 G1=C2 G3=C2 G4=- G5=C2 G6=C1 -> no mejora
prueba G2=C2 G1=C2 G3=C2 G4=C1 G5=C2 G6=- -> no mejora
prueba G2=C2 G1=C1 G3=C2 G4=- G5=C2 G6=C1 -> no mejora
prueba G2=C2 G1=C1 G3=C2 G4=- G5=C2 G6=- -> no mejora
prueba G2=C2 G1=C1 G3=C2 G4=C1 G5=C2 G6=- -> no mejora
prueba G2=C2 G1=C1 G3=C2 G4=C1 G5=- G6=C1 -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C1 G5=- G6=C1 -> no mejora
prueba G2=C2 G1=C1 G3=- G4=C1 G5=- G6=C1 -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora   (x2)
prueba G2=C1 G1=C1 G3=- G4=C1 G5=C2 G6=C1 -> no mejora
prueba G2=C2 G1=C1 G3=- G4=C1 G5=C2 G6=C1 -> no mejora
prueba G2=C2 G1=C1 G3=C1 G4=C1 G5=C2 G6=C1 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C1 G5=C2 G6=C2 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C2 G5=C2 G6=C1 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C1 G5=C1 G6=C1 -> no válido
prueba G2=C1 G1=C2 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C2 G5=C2 G6=C1 -> no válido
prueba G2=C1 G1=C1 G3=C2 G4=C1 G5=C2 G6=C2 -> no válido
prueba G2=C2 G1=C2 G3=C1 G4=C1 G5=C2 G6=C1 -> no válido
prueba G2=C2 G1=C2 G3=C2 G4=C1 G5=C1 G6=C1 -> no válido
prueba G2=C2 G1=C1 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
prueba G2=C2 G1=C1 G3=C1 G4=C1 G5=C2 G6=C2 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C2 G5=C1 G6=C1 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 6 (límite para revisar todo: 16)
combinación G2=C2 G1=C1 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
combinación G2=C2 G1=C2 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
combinación G2=C2 G1=C1 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G2=C2 G1=C2 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G2=C2 G1=C1 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G2=C2 G1=C2 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G2=C2 G1=C1 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
combinación G2=C2 G1=C2 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
combinación G2=C1 G1=C2 G3=C2 G4=C1 G5=C2 G6=C1 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G2=C1 G1=C2 G3=C2 G4=C1 G5=C1 G6=C2 -> no mejora
combinación G2=C1 G1=C1 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G2=C1 G1=C2 G3=C1 G4=C2 G5=C2 G6=C1 -> no mejora
combinación G2=C1 G1=C1 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
combinación G2=C1 G1=C2 G3=C1 G4=C2 G5=C1 G6=C2 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 729
- Cambios probados al reacomodar: 16
- Repartos probados moviendo giras en la búsqueda: 27
- Repartos completos puntuados en la revisión de combinaciones: 16
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 6 de 6. Con vehículo: 6 de 6.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4, 6 | 0 | 6,5 h | 0 h | 0 | 16 h |
| C2 | 2, 3, 5 | 0 | 0,5 h | 0 h | 0 | 17,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,28 ms, vehículos 0,48 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 6; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 16 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e2-c"></a>

### E2-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 6 y vehículo a 6 de 6 filas. Revisó todo (4 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 6 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 11:30 | 2 | 3 |  |
| 2 | lun 4 06:30 | 13:00 | 4 | 3 |  |
| 3 | mar 5 10:00 | 16:30 | 2 | 3 |  |
| 4 | mar 5 11:00 | 14:00 | 2 | 3 | ya trae MIC-01 |
| 5 | mié 6 08:30 | 16:30 | 4 | 3 |  |
| 6 | mié 6 06:30 | 13:00 | 4 | 3 | ya trae SED-02 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 13; cambios aceptados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 23 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4; ramas descartadas porque rompen una regla: 8; ramas descartadas porque dejarían giras sin atender: 15 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C1  G4=-  G5=C1  G6=C2 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1  G5=C2  G6=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1  G5=C2  G6=C1 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1  G5=C2  G6=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 7): C1 lleva 0 h, le sirven [G2,G6] > C2 lleva 0 h, le sirven [G2,G6]
pone G2 a C1
pone G6 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [C2 (día libre, extras 0 h, descanso 43 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G1 a C2
G3: en orden de preferencia [C1 (día libre, extras 0 h, descanso 21 h, acumulado 1 h) > C2 (día libre, extras 0 h, descanso 14 h, acumulado 1 h)] -> elige C1
pone G3 a C1
G4: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: no puede manejar ese vehículo] -> queda sin chofer   (x2)
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso 16 h, acumulado 1 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G5 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C2 a C1, G2 de C1 a C2
rechaza G5 de C1 a C2, G6 de C2 a C1   (x2)
rechaza G1 de C1 a C2, G2 de C2 a C1
ACEPTA G3 de C1 a C2, G4 de nadie a C1
ACEPTA G1 de C1 a C2, G2 de C2 a C1
ACEPTA G5 de C1 a C2, G6 de C2 a C1
rechaza G5 de C2 a C1, G6 de C1 a C2   (x3)
rechaza G1 de C2 a C1, G2 de C1 a C2   (x3)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 27, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=- G1=C2 G3=C2 G4=C1 G6=C1 G5=C2 -> no mejora
prueba G2=- G1=C2 G3=C2 G4=C1 G6=- G5=C2 -> no mejora
prueba G2=- G1=C2 G3=C2 G4=- G6=C1 G5=C2 -> no mejora
prueba G2=C1 G1=C2 G3=C2 G4=C1 G6=- G5=C2 -> no mejora
prueba G2=C1 G1=C2 G3=C2 G4=- G6=- G5=C2 -> no mejora
prueba G2=C1 G1=C2 G3=C2 G4=- G6=C1 G5=C2 -> no mejora
prueba G2=C1 G1=- G3=C2 G4=C1 G6=C1 G5=C2 -> no mejora
prueba G2=C1 G1=- G3=- G4=C1 G6=C1 G5=C2 -> no mejora
prueba G2=C1 G1=- G3=C2 G4=C1 G6=C1 G5=- -> no mejora
prueba G2=C1 G1=C2 G3=- G4=C1 G6=C1 G5=C2 -> no mejora
prueba G2=C1 G1=C2 G3=- G4=C1 G6=C1 G5=- -> no mejora
prueba G2=C1 G1=C2 G3=C2 G4=C1 G6=C1 G5=- -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C1 G6=C1 G5=C2 -> no válido
prueba G2=C1 G1=C2 G3=C1 G4=C1 G6=C1 G5=C2 -> no válido
prueba G2=C2 G1=C2 G3=C2 G4=C1 G6=C1 G5=C2 -> no válido
prueba G2=C1 G1=C2 G3=C2 G4=C1 G6=C2 G5=C2 -> no válido
prueba G2=C1 G1=C2 G3=C2 G4=C1 G6=C1 G5=C1 -> no válido
prueba G2=C2 G1=C1 G3=C2 G4=C1 G6=C1 G5=C2 -> no mejora
prueba G2=C2 G1=C2 G3=C1 G4=C1 G6=C1 G5=C2 -> no válido
prueba G2=C2 G1=C2 G3=C2 G4=C1 G6=C1 G5=C1 -> no válido
prueba G2=C1 G1=C1 G3=C2 G4=C1 G6=C2 G5=C2 -> no válido
prueba G2=C1 G1=C2 G3=C1 G4=C1 G6=C2 G5=C2 -> no válido
prueba G2=C1 G1=C2 G3=C2 G4=C1 G6=C2 G5=C1 -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 6 (límite para revisar todo: 16)
combinación G2=C1 G1=C2 G3=C2 G4=C1 G6=C1 G5=C2 -> no mejora
combinación G2=C1 G1=C2 G3=C2 G4=C1 G6=C2 G5=C1 -> no mejora
combinación G2=C2 G1=C1 G3=C2 G4=C1 G6=C1 G5=C2 -> no mejora
combinación G2=C2 G1=C1 G3=C2 G4=C1 G6=C2 G5=C1 -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe SED-02 (intentos: 1)
   G3: recibe SED-02 (intentos: 1)
   G2: recibe SED-03 (intentos: 1)
   G5: recibe SED-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 729
- Cambios probados al reacomodar: 13
- Repartos probados moviendo giras en la búsqueda: 23
- Repartos completos puntuados en la revisión de combinaciones: 4
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 6 de 6. Con vehículo: 6 de 6.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | SED-02 |  |
| 2 | C1 | SED-03 |  |
| 3 | C2 | SED-02 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | SED-03 |  |
| 6 | C1 | SED-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4, 6 | 0 | 2 h | 0 h | 0 | 16,5 h |
| C2 | 1, 3, 5 | 0 | 0 h | 0 h | 0 | 16 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,32 ms, vehículos 0,37 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 6; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e2-d"></a>

### E2-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 4 y vehículo a 4 de 6 filas. Revisó todo (8 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 6 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 6 | mar 5 08:00 | 12:00 | 4 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 0 | 0 |
| 2. Prioridad 1 con 5 o más | 1 | 1 |
| 3. Prioridad 2 | 3 | 2 |
| 4. Prioridad 3 | 1 | 1 |
| 5. Prioridad 4 | 1 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 8 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 26 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 32; combinaciones completas puntuadas: 8; ramas descartadas porque dejarían giras sin atender: 15 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=-  G4=C1  G5=C2  G6=- |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=-  G4=C1  G5=C2  G6=- |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=-  G4=C1  G5=C2  G6=- |
| 8. Resultado | G1=C1  G2=C2  G3=-  G4=C1  G5=C2  G6=- |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G1 a C1
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G3: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G4 a C1
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G5 a C2
G6: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G5 de C2 a nadie, G6 de nadie a C2
rechaza G4 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G2 de C2 a nadie, G3 de nadie a C2
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G4 de C1 a nadie, G6 de nadie a C1
rechaza G1 de C1 a nadie, G3 de nadie a C1
G3: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G6: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 34, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C2 G3=C1 G4=C1 G5=C2 G6=- -> no válido
prueba G1=C1 G2=C2 G3=C2 G4=C1 G5=C2 G6=- -> no válido
prueba G1=- G2=C2 G3=C1 G4=C1 G5=C2 G6=- -> no mejora   (x2)
prueba G1=- G2=C2 G3=C1 G4=- G5=C2 G6=- -> no mejora
prueba G1=C1 G2=- G3=C2 G4=C1 G5=C2 G6=- -> no mejora   (x2)
prueba G1=C1 G2=- G3=C2 G4=C1 G5=- G6=- -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C1 G5=C2 G6=C1 -> no válido
prueba G1=C1 G2=C2 G3=- G4=C1 G5=C2 G6=C2 -> no válido
prueba G1=C1 G2=C2 G3=- G4=- G5=C2 G6=C1 -> no mejora   (x2)
prueba G1=C1 G2=C2 G3=- G4=C1 G5=- G6=C2 -> no mejora   (x2)
prueba G1=- G2=C2 G3=C1 G4=- G5=C2 G6=C1 -> no mejora
prueba G1=C1 G2=- G3=C2 G4=C1 G5=- G6=C2 -> no mejora
prueba G1=C2 G2=C2 G3=- G4=C1 G5=C2 G6=- -> no válido
prueba G1=C1 G2=C1 G3=- G4=C1 G5=C2 G6=- -> no válido
prueba G1=C1 G2=C2 G3=- G4=C2 G5=C2 G6=- -> no válido
prueba G1=C1 G2=C2 G3=- G4=C1 G5=C1 G6=- -> no válido
prueba G1=C2 G2=C1 G3=- G4=C1 G5=C2 G6=- -> no mejora
prueba G1=C2 G2=C2 G3=- G4=C1 G5=C1 G6=- -> no válido
prueba G1=C1 G2=C1 G3=- G4=C2 G5=C2 G6=- -> no válido
prueba G1=C1 G2=C2 G3=- G4=C2 G5=C1 G6=- -> no mejora
```

</details>

**7b. Búsqueda: revisión de TODAS las combinaciones**

```text
giras que se pueden mover en este momento: 6 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=- G4=C1 G5=C2 G6=- -> no mejora
combinación G1=C1 G2=C2 G3=- G4=C2 G5=C1 G6=- -> no mejora
combinación G1=C1 G2=- G3=C2 G4=C1 G5=C2 G6=- -> no mejora
combinación G1=C1 G2=- G3=C2 G4=C2 G5=C1 G6=- -> no mejora
combinación G1=C2 G2=C1 G3=- G4=C1 G5=C2 G6=- -> no mejora
combinación G1=C2 G2=C1 G3=- G4=C2 G5=C1 G6=- -> no mejora
combinación G1=C2 G2=- G3=C1 G4=C1 G5=C2 G6=- -> no mejora
combinación G1=C2 G2=- G3=C1 G4=C2 G5=C1 G6=- -> no mejora
```

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 729
- Cambios probados al reacomodar: 8
- Repartos probados moviendo giras en la búsqueda: 26
- Repartos completos puntuados en la revisión de combinaciones: 8
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 4 de 6. Con vehículo: 4 de 6.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | - | - | El chofer C1 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | MIC-02 |  |
| 6 | - | - | El chofer C1 ya está asignado a la gira 4 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 2, 5 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 1,65 ms, vehículos 0,3 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 6; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 8 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e2-e"></a>

### E2-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 3 y vehículo a 3 de 6 filas. Revisó todo (196 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 6 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | dom 10 05:30 | 14:00 | 3 | 5 |  |
| 2 | sáb 9 10:30 | 13:30 | 2 | 12 |  |
| 3 | jue 7 09:30 | 13:30 | 3 | 2 |  |
| 4 | vie 8 12:00 | 15:00 | 4 | 10 |  |
| 5 | sáb 9 08:00 | 16:00 | 3 | 11 |  |
| 6 | jue 7 12:30 | 19:30 | 2 | 4 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 1 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 23 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 14; combinaciones completas puntuadas: 196; ramas descartadas porque dejarían giras sin atender: 5 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=- |
| 5. Primer reparto | G1=-  G2=-  G3=C2  G4=C2  G5=-  G6=C1 |
| 6. Después de reacomodar | G1=-  G2=-  G3=C2  G4=C2  G5=-  G6=C1 |
| 7. Después de la búsqueda | G1=-  G2=-  G3=C2  G4=C2  G5=-  G6=C1 |
| 8. Resultado | G1=-  G2=-  G3=C2  G4=C2  G5=-  G6=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G6] > C2 lleva 0 h, le sirven [G6]
pone G6 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G5: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 22,5 h, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 16,5 h, acumulado 3 h)] -> elige C2
pone G4 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G4 de C2 a C1
rechaza G3 de C2 a C1, G6 de C1 a C2   (x2)
G2: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G5: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 219, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G3=C2 G6=C1 G4=C2 G5=- G2=C1 G1=- -> no válido
prueba G3=C2 G6=C1 G4=C2 G5=- G2=C2 G1=- -> no válido
prueba G3=- G6=C1 G4=C2 G5=- G2=C2 G1=- -> no válido
prueba G3=- G6=C1 G4=C1 G5=- G2=C2 G1=- -> no válido
prueba G3=C2 G6=C1 G4=C1 G5=- G2=C2 G1=- -> no válido
prueba G3=C2 G6=C1 G4=C2 G5=C1 G2=- G1=- -> no válido
prueba G3=C2 G6=C1 G4=C2 G5=C2 G2=- G1=- -> no válido
prueba G3=C2 G6=C1 G4=C1 G5=C2 G2=- G1=- -> no válido
prueba G3=C2 G6=C1 G4=C2 G5=- G2=- G1=C1 -> no válido
prueba G3=C2 G6=C1 G4=C2 G5=- G2=- G1=C2 -> no válido
prueba G3=C2 G6=C1 G4=C1 G5=- G2=- G1=C2 -> no válido
prueba G3=C2 G6=- G4=C2 G5=- G2=- G1=- -> no mejora
prueba G3=- G6=C1 G4=C2 G5=- G2=- G1=- -> no mejora
prueba G3=- G6=C1 G4=C1 G5=- G2=- G1=- -> no mejora
prueba G3=C2 G6=C1 G4=C1 G5=- G2=- G1=- -> no mejora   (x2)
prueba G3=C2 G6=C2 G4=C2 G5=- G2=- G1=- -> no válido
prueba G3=C1 G6=C1 G4=C2 G5=- G2=- G1=- -> no válido
prueba G3=C1 G6=C2 G4=C2 G5=- G2=- G1=- -> no mejora
prueba G3=C2 G6=C2 G4=C1 G5=- G2=- G1=- -> no válido
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 6 (límite para revisar todo: 16)
combinación G3=C2 G6=C1 G4=C2 G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=- G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=- G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=C2 G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C2 G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=- G5=C2 G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C1 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C1 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=C2 G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C1 G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=- G5=C2 G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C2 G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=C1 G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=- G5=C2 G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=C2 G5=C2 G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=C1 G5=C2 G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=- G5=C2 G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=C2 G5=- G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C1 G5=- G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=- G5=- G2=C1 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C2 G5=- G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=C1 G5=- G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=- G5=- G2=C1 G1=C2 -> no válida
combinación G3=- G6=C1 G4=C2 G5=- G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=C1 G5=- G2=C1 G1=- -> no válida
combinación G3=- G6=C1 G4=- G5=- G2=C1 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=- G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=C1 G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C1 G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=- G5=C1 G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=C1 G2=C2 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=C1 G2=C2 G1=- -> no válida
combinación G3=C2 G6=C1 G4=- G5=C1 G2=C2 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C2 G1=C1 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C2 G1=C2 -> no válida
combinación G3=C2 G6=C1 G4=C2 G5=- G2=C2 G1=- -> no válida
combinación G3=C2 G6=C1 G4=C1 G5=- G2=C2 G1=- -> no válida
combinación G3=C2 G6=C1 G4=- G5=- G2=C2 G1=- -> no válida
combinación G3=- G6=C1 G4=C2 G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C1 G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=- G6=C1 G4=- G5=C1 G2=C2 G1=C1 -> no válida
combinación G3=- G6=C1 G4=C2 G5=C1 G2=C2 G1=C2 -> no válida
combinación G3=- G6=C1 G4=C1 G5=C1 G2=C2 G1=C2 -> no válida
... y 137 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G6: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 729
- Cambios probados al reacomodar: 3
- Repartos probados moviendo giras en la búsqueda: 23
- Repartos completos puntuados en la revisión de combinaciones: 196
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 3 de 6. Con vehículo: 3 de 6.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 3 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 2 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 3 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 3 | C2 | MIC-02 |  |
| 4 | C2 | MIC-01 |  |
| 5 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 3 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). |
| 6 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 6 | 0 | 3 h | 0 h | 0 | - |
| C2 | 3, 4 | 0 | 0 h | 0 h | 0 | 22,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,14 ms, vehículos 0,34 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 6; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 4 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 3: 8 giras y 3 choferes

8 giras y 3 choferes. Sigue revisando todo. El mes mezclado ya muestra el efecto de las giras que nadie puede tomar: puntúa 18 171 repartos completos, contra 64 a 648 de los demás casos.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E3-A](#e3-a) | Horarios iguales | 3 | 8 | 8 / 8 de 8 | Sí | 216 | 52 | 3,4 ms | Óptimo comprobado |
| [E3-B](#e3-b) | Horarios y prioridades variados | 3 | 8 | 8 / 8 de 8 | Sí | 648 | 52 | 10,0 ms | Óptimo comprobado |
| [E3-C](#e3-c) | Restricciones de vehículo | 3 | 8 | 8 / 8 de 8 | Sí | 64 | 39 | 4,1 ms | Óptimo comprobado |
| [E3-D](#e3-d) | Faltan choferes | 3 | 8 | 6 / 6 de 8 | Sí | 108 | 49 | 4,0 ms | Óptimo comprobado |
| [E3-E](#e3-e) | Mes mezclado | 3 | 8 | 5 / 5 de 8 | Sí | 18 171 | 54 | 10 ms | Óptimo comprobado |

<a id="e3-a"></a>

### E3-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 8 y vehículo a 8 de 8 filas. Revisó todo (216 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 8 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 7 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 8 | mié 6 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 8 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 16 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 52 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 216; ramas descartadas porque rompen una regla: 213; ramas descartadas porque dejarían giras sin atender: 214 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8]
pone G1 a C1
pone G2 a C2
pone G3 a C3
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8] > C2 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8] > C3 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8]
pone G4 a C1
pone G5 a C2
pone G6 a C3
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G7,G8] > C2 lleva 1 h, le sirven [G7,G8] > C3 lleva 1 h, le sirven [G7,G8]
pone G7 a C1
pone G8 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G4 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G4 de C1 a C3, G6 de C3 a C1   (x2)
rechaza G5 de C2 a C3, G6 de C3 a C2   (x2)
rechaza G7 de C1 a C3
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G8 de C2 a C3
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 268, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C3 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=- G4=C1 G5=C2 G6=- G7=C1 G8=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=- G7=C1 G8=C2 -> no mejora
prueba G1=C2 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 -> no válido
... y 36 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 8 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C1 G8=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C1 G8=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C2 G8=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C2 G8=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C3 G8=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C3 G6=C2 G7=C3 G8=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C2 G5=C1 G6=C3 G7=C1 G8=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C2 G5=C1 G6=C3 G7=C1 G8=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C2 G5=C1 G6=C3 G7=C2 G8=C1 -> no mejora
... y 201 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 65 536
- Cambios probados al reacomodar: 16
- Repartos probados moviendo giras en la búsqueda: 52
- Repartos completos puntuados en la revisión de combinaciones: 216
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 8 de 8. Con vehículo: 8 de 8.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C3 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4, 7 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C2 | 2, 5, 8 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C3 | 3, 6 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,36 ms, vehículos 0,44 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 8; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 216 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e3-b"></a>

### E3-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 8 y vehículo a 8 de 8 filas. Revisó todo (648 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 8 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 11:30 | 15:30 | 4 | 3 |  |
| 2 | lun 4 06:30 | 11:00 | 4 | 3 |  |
| 3 | lun 4 11:30 | 15:30 | 2 | 3 |  |
| 4 | mar 5 10:00 | 16:00 | 4 | 3 |  |
| 5 | mar 5 11:30 | 19:30 | 2 | 3 |  |
| 6 | mar 5 12:00 | 17:00 | 2 | 3 |  |
| 7 | mié 6 07:00 | 15:30 | 4 | 3 |  |
| 8 | mié 6 05:30 | 09:30 | 4 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 5 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 66; cambios aceptados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 52 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 648; ramas descartadas porque rompen una regla: 603; ramas descartadas porque dejarían giras sin atender: 625 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=- |
| 5. Primer reparto | G1=C1  G2=C3  G3=C2  G4=C3  G5=C1  G6=C2  G7=C2  G8=C1 |
| 6. Después de reacomodar | G1=C3  G2=C1  G3=C2  G4=C1  G5=C3  G6=C2  G7=C2  G8=C1 |
| 7. Después de la búsqueda | G1=C3  G2=C1  G3=C2  G4=C1  G5=C3  G6=C2  G7=C2  G8=C1 |
| 8. Resultado | G1=C3  G2=C1  G3=C2  G4=C1  G5=C3  G6=C2  G7=C2  G8=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G5,G6] > C2 lleva 0 h, le sirven [G5,G6] > C3 lleva 0 h, le sirven [G5,G6]
pone G5 a C1
pone G6 a C2
turnos (prioridad interna 7): C3 lleva 0 h, le sirven [G2,G7,G8] > C2 lleva 0,5 h, le sirven [G2,G7,G8] > C1 lleva 3 h, le sirven [G2,G7,G8]
pone G2 a C3
pone G7 a C2
pone G8 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20,5 h, acumulado 1 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 5 h) > C3 (ya trabaja ese día, extras 0 h, descanso 0,5 h, acumulado 1 h)] -> elige C2
pone G3 a C2
G1: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 5 h) > C3 (ya trabaja ese día, extras 0 h, descanso 0,5 h, acumulado 1 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G1 a C1
G4: en orden de preferencia [C3 (día libre, extras 0 h, descanso 23 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G4 a C3
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C3
rechaza G1 de C1 a C2, G3 de C2 a C1
rechaza G1 de C1 a C3, G2 de C3 a C1   (x2)
rechaza G2 de C3 a C2
rechaza G2 de C3 a C1
rechaza G2 de C3 a C1, G8 de C1 a C3   (x2)
rechaza G2 de C3 a C2, G3 de C2 a C3
rechaza G2 de C3 a C2, G7 de C2 a C3   (x2)
ACEPTA G4 de C3 a C1, G5 de C1 a C3
rechaza G7 de C2 a C3
rechaza G7 de C2 a C1, G8 de C1 a C2   (x2)
rechaza G8 de C1 a C3
... y 50 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 700, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C2 -> no mejora
prueba G2=C2 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C2 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G4=- G5=C3 G6=C2 G8=C3 G7=C2 -> no mejora
prueba G2=C2 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
prueba G2=C2 G1=C3 G3=C2 G4=- G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G4=- G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=- G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=- G8=C1 G7=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C1 G4=C1 G5=C3 G6=- G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G8=C1 G7=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora   (x2)
prueba G2=C1 G1=C3 G3=C2 G4=C1 G5=- G6=C2 G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C1 G5=- G6=C2 G8=C1 G7=C2 -> no mejora
prueba G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
... y 36 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 8 (límite para revisar todo: 16)
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C2 G7=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C2 G7=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C2 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C1 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C3 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C2 G7=C1 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C2 G7=C3 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C2 -> no mejora
combinación G2=C1 G1=C1 G3=C2 G4=C1 G5=C3 G6=C2 G8=C3 G7=C1 -> no mejora
combinación G2=C2 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C2 -> no mejora
combinación G2=C2 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C1 G7=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C2 G4=C1 G5=C3 G6=C2 G8=C2 G7=C1 -> no mejora
... y 633 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G1: recibe MIC-02 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 65 536
- Cambios probados al reacomodar: 66
- Repartos probados moviendo giras en la búsqueda: 52
- Repartos completos puntuados en la revisión de combinaciones: 648
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 8 de 8. Con vehículo: 8 de 8.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-02 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-01 |  |
| 4 | C1 | MIC-03 |  |
| 5 | C3 | MIC-01 |  |
| 6 | C2 | MIC-02 |  |
| 7 | C2 | MIC-01 |  |
| 8 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4, 8 | 0 | 3 h | 0 h | 0 | 13,5 h |
| C2 | 3, 6, 7 | 0 | 1 h | 0 h | 0 | 14 h |
| C3 | 1, 5 | 0 | 3 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 9,99 ms, vehículos 0,46 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 8; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 648 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e3-c"></a>

### E3-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 8 y vehículo a 8 de 8 filas. Revisó todo (64 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 8 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 13:30 | 2 | 3 | ya trae SED-02 |
| 2 | lun 4 08:00 | 16:00 | 4 | 3 |  |
| 3 | lun 4 05:00 | 11:00 | 4 | 3 |  |
| 4 | mar 5 10:30 | 14:30 | 2 | 3 |  |
| 5 | mar 5 06:00 | 12:00 | 2 | 3 | ya trae MIC-04 |
| 6 | mar 5 12:00 | 17:30 | 2 | 3 |  |
| 7 | mié 6 12:30 | 21:30 | 4 | 3 | ya trae SED-02 |
| 8 | mié 6 10:00 | 16:00 | 2 | 3 | ya trae SED-03 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 5 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 34; cambios aceptados: 7 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 39 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 64; ramas descartadas porque rompen una regla: 236; ramas descartadas porque dejarían giras sin atender: 191 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=- |
| 5. Primer reparto | G1=C2  G2=C3  G3=C1  G4=C2  G5=C3  G6=C1  G7=C2  G8=C1 |
| 6. Después de reacomodar | G1=C2  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=C2  G8=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=C2  G8=C1 |
| 8. Resultado | G1=C2  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=C2  G8=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G1,G6] > C3 lleva 0 h, le sirven [G5,G6] > C1 lleva 0 h, le sirven [G1,G5,G6]
pone G1 a C2
pone G5 a C3
pone G6 a C1
turnos (prioridad interna 7): C2 lleva 0,5 h, le sirven [G7] > C1 lleva 1 h, le sirven [G3,G7] > C3 lleva 1,5 h, le sirven [G3]
pone G7 a C2
pone G3 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 21 h, acumulado 5,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G4 a C2
G8: en orden de preferencia [C1 (día libre, extras 0 h, descanso 16,5 h, acumulado 3,5 h)] | descartados [C2: se le cruza con otra gira; C3: no puede manejar ese vehículo] -> elige C1
pone G8 a C1
G2: en orden de preferencia [C3 (día libre, extras 0 h, descanso 14 h, acumulado 1,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G2 a C3
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G2 de C3 a C1, G3 de C1 a C3
rechaza G2 de C1 a C3, G3 de C3 a C1
ACEPTA G7 de C2 a C1, G8 de C1 a C2
rechaza G1 de C2 a C1, G2 de C1 a C2
rechaza G4 de C2 a C1, G6 de C1 a C2
rechaza G5 de C3 a C1
ACEPTA G5 de C3 a C1, G6 de C1 a C3
rechaza G6 de C3 a C1
rechaza G5 de C1 a C3, G6 de C3 a C1
rechaza G4 de C2 a C3, G6 de C3 a C2   (x2)
ACEPTA G7 de C1 a C2, G8 de C2 a C1
ACEPTA G1 de C2 a C1, G2 de C1 a C2
ACEPTA G2 de C2 a C3, G3 de C3 a C2
rechaza G7 de C2 a C1, G8 de C1 a C2
ACEPTA G1 de C1 a C2, G3 de C2 a C1
... y 18 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 103, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G3=- G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=- G1=C2 G2=C3 G5=C3 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=- G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=- G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C3 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C3 G4=C2 G6=C3 G8=- G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=- G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=- -> no mejora
prueba G3=C1 G1=- G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=- -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C1 G4=- G6=C3 G8=C1 G7=- -> no mejora
prueba G3=C1 G1=- G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=- G2=C3 G5=C1 G4=- G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C1 G4=- G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C1 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=- G5=C1 G4=C2 G6=C1 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C2 G2=- G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
prueba G3=C1 G1=C1 G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no válido
... y 23 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 8 (límite para revisar todo: 16)
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C2 G6=C3 G8=C1 G7=C2 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C3 G8=C2 G7=C1 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C2 G6=C3 G8=C2 G7=C1 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C1 G8=C1 G7=C2 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C2 G6=C1 G8=C1 G7=C2 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C2 G6=C1 G8=C2 G7=C1 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C2 G6=C1 G8=C2 G7=C1 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C3 G6=C1 G8=C1 G7=C2 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C3 G6=C1 G8=C1 G7=C2 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C3 G6=C1 G8=C2 G7=C1 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C3 G6=C1 G8=C2 G7=C1 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C3 G6=C2 G8=C1 G7=C2 -> no mejora
combinación G3=C3 G1=C2 G2=C1 G5=C1 G4=C3 G6=C2 G8=C1 G7=C2 -> no mejora
combinación G3=C1 G1=C2 G2=C3 G5=C1 G4=C3 G6=C2 G8=C2 G7=C1 -> no mejora
... y 49 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G4: recibe SED-02 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe SED-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 65 536
- Cambios probados al reacomodar: 34
- Repartos probados moviendo giras en la búsqueda: 39
- Repartos completos puntuados en la revisión de combinaciones: 64
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 8 de 8. Con vehículo: 8 de 8.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | SED-02 |  |
| 2 | C3 | MIC-01 |  |
| 3 | C1 | SED-03 |  |
| 4 | C2 | SED-02 |  |
| 5 | C1 | MIC-04 |  |
| 6 | C3 | MIC-01 |  |
| 7 | C2 | SED-02 |  |
| 8 | C1 | SED-03 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 5, 8 | 0 | 4 h | 0 h | 0 | 19 h |
| C2 | 1, 4, 7 | 0 | 5,5 h | 0 h | 0 | 21 h |
| C3 | 2, 6 | 0 | 1 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,13 ms, vehículos 0,3 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 8; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 64 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e3-d"></a>

### E3-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 6 y vehículo a 6 de 8 filas. Revisó todo (108 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 8 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 2 | lun 4 08:00 | 12:00 | 1 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 4 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 5 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 6 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 7 | mar 5 08:00 | 12:00 | 1 | 3 |  |
| 8 | mar 5 08:00 | 12:00 | 1 | 10 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 2 | 2 |
| 2. Prioridad 1 con 5 o más | 5 | 4 |
| 3. Prioridad 2 | 0 | 0 |
| 4. Prioridad 3 | 0 | 0 |
| 5. Prioridad 4 | 1 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 6 |
| 6. Reacomodar | cambios probados: 18 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 49 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 774; combinaciones completas puntuadas: 108; ramas descartadas porque dejarían giras sin atender: 211 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3 |
| 6. Después de reacomodar | G1=C3  G2=C1  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3 |
| 7. Después de la búsqueda | G1=C3  G2=C1  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3 |
| 8. Resultado | G1=C3  G2=C1  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G7: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G7 a C2
G1: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C3
pone G1 a C3
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G3 a C2
G4: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer   (x2)
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G5 a C1
G8: en orden de preferencia [C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G8 a C3
G6: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C3 a nadie, G4 de nadie a C3
rechaza G1 de C3 a C1, G2 de C1 a C3   (x2)
rechaza G1 de C3 a C2, G3 de C2 a C3   (x2)
rechaza G3 de C2 a nadie, G4 de nadie a C2
rechaza G2 de C1 a C2, G3 de C2 a C1   (x2)
rechaza G5 de C1 a nadie, G6 de nadie a C1
rechaza G5 de C1 a C2, G7 de C2 a C1
rechaza G5 de C1 a C3, G8 de C3 a C1   (x2)
rechaza G6 de nadie a C3, G8 de C3 a nadie
rechaza G7 de C2 a C3, G8 de C3 a C2
rechaza G2 de C1 a nadie, G4 de nadie a C1
rechaza G6 de nadie a C2, G7 de C2 a nadie
... y 6 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 157, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C3 G2=C1 G3=C2 G4=C1 G5=C1 G6=- G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=C1 G3=C2 G4=C2 G5=C1 G6=- G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=C1 G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=- G3=C2 G4=C1 G5=C1 G6=- G7=C2 G8=C3 -> no mejora   (x2)
prueba G1=C3 G2=- G3=C2 G4=C1 G5=- G6=- G7=C2 G8=C3 -> no mejora
prueba G1=C3 G2=C1 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
prueba G1=- G2=C1 G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=- -> no mejora
prueba G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=C1 G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=C3 G7=C2 G8=C3 -> no válido
prueba G1=C3 G2=C1 G3=C2 G4=- G5=- G6=C1 G7=C2 G8=C3 -> no mejora
prueba G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=C2 G7=- G8=C3 -> no mejora
prueba G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=C3 G7=C2 G8=- -> no mejora
prueba G1=C3 G2=- G3=C2 G4=C1 G5=- G6=C1 G7=C2 G8=C3 -> no mejora
... y 31 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 8 (límite para revisar todo: 16)
combinación G1=C3 G2=C1 G3=C2 G4=- G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=C3 G2=C1 G3=C2 G4=- G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C2 G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=- G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=- G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=C2 G2=C1 G3=- G4=C3 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=C2 G2=C1 G3=- G4=C3 G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=- G2=C1 G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=- G2=C1 G3=C2 G4=C3 G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=C1 G6=- G7=C2 G8=C3 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=C3 G6=- G7=C2 G8=C1 -> no mejora
combinación G1=C3 G2=C1 G3=C2 G4=- G5=C2 G6=- G7=C1 G8=C3 -> no mejora
combinación G1=C3 G2=C1 G3=C2 G4=- G5=C3 G6=- G7=C1 G8=C2 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C2 G5=C2 G6=- G7=C1 G8=C3 -> no mejora
... y 93 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G8: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 65 536
- Cambios probados al reacomodar: 18
- Repartos probados moviendo giras en la búsqueda: 49
- Repartos completos puntuados en la revisión de combinaciones: 108
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 6 de 8. Con vehículo: 6 de 8.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-02 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C2 | MIC-03 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 5 | C1 | MIC-02 |  |
| 6 | - | - | El chofer C1 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 7 | C2 | MIC-01 |  |
| 8 | C3 | MIC-03 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 5 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 3, 7 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 1, 8 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 4 ms, vehículos 0,55 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 8; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 108 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e3-e"></a>

### E3-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 5 y vehículo a 5 de 8 filas. Revisó todo (18 171 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 8 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 11 09:00 | 17:30 | 4 | 4 |  |
| 2 | lun 11 08:00 | 11:00 | 6 | 10 | Servicios Generales |
| 3 | jue 7 11:30 | 15:00 | 1 | 5 |  |
| 4 | lun 11 10:30 | 18:00 | 2 | 1 |  |
| 5 | dom 10 10:30 | 16:30 | 7 | 3 | Servicios Generales |
| 6 | jue 7 12:30 | 17:00 | 2 | 1 |  |
| 7 | sáb 9 10:30 | 17:30 | 2 | 3 |  |
| 8 | sáb 9 05:30 | 14:00 | 1 | 12 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 3 |
| 5. Repartir lo que queda | asignaciones hechas: 2 |
| 6. Reacomodar | cambios probados: 19; cambios aceptados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 54 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 13 770; combinaciones completas puntuadas: 18 171; ramas descartadas porque dejarían giras sin atender: 889 |
| 8. Último rescate de prioridad 1 | rescates probados: 3; asignaciones hechas: 3 |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C2  G4=C2  G5=-  G6=C1  G7=-  G8=- |
| 6. Después de reacomodar | G1=C1  G2=C3  G3=C1  G4=C2  G5=-  G6=C2  G7=-  G8=- |
| 7. Después de la búsqueda | G1=C1  G2=C3  G3=C1  G4=C2  G5=-  G6=C2  G7=-  G8=- |
| 8. Resultado | G1=C1  G2=C3  G3=C1  G4=C2  G5=-  G6=C2  G7=-  G8=- |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G6,G4] > C2 lleva 0 h, le sirven [G6,G4] > C3 lleva 0 h, le sirven [G6,G4]
pone G6 a C1
pone G4 a C2
turnos (prioridad interna 7): C3 lleva 0 h, le sirven [G1] > C1 lleva 0,5 h, le sirven [G1]
pone G1 a C3
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G5: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso 87 h, acumulado 0,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G2 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 91,5 h, acumulado 1,5 h) > C3 (día libre, extras 0 h, descanso 90 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G8: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G7: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C3 a C1, G2 de C1 a C3
rechaza G6 de C1 a C3
ACEPTA G3 de C2 a C1, G6 de C1 a C2
rechaza G1 de C1 a C2, G4 de C2 a C1   (x2)
rechaza G2 de C3 a C2, G4 de C2 a C3   (x2)
rechaza G3 de C1 a C3
rechaza G3 de C1 a C2, G6 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G2 de C3 a C1   (x2)
G5: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G8: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G7: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
rechaza G6 de C2 a C3
... y 12 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 18225, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G3=C1 G6=C2 G8=- G7=- G5=C1 G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=- G7=- G5=C2 G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=- G7=- G5=C3 G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=- G7=- G5=C1 G2=C3 G1=- G4=C2 -> no válido
prueba G3=C3 G6=C2 G8=- G7=- G5=C1 G2=C3 G1=- G4=C2 -> no válido
prueba G3=C3 G6=C2 G8=- G7=- G5=C1 G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=- G7=- G5=C2 G2=C3 G1=C1 G4=- -> no válido
prueba G3=C1 G6=C3 G8=- G7=- G5=C2 G2=C3 G1=C1 G4=- -> no válido
prueba G3=C1 G6=C3 G8=- G7=- G5=C2 G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=- G7=- G5=C3 G2=- G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=C1 G7=- G5=- G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=C2 G7=- G5=- G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=C3 G7=- G5=- G2=C3 G1=C1 G4=C2 -> no válido
prueba G3=C1 G6=C2 G8=C1 G7=- G5=- G2=C3 G1=- G4=C2 -> no válido
prueba G3=C3 G6=C2 G8=C1 G7=- G5=- G2=C3 G1=- G4=C2 -> no válido
prueba G3=C3 G6=C2 G8=C1 G7=- G5=- G2=C3 G1=C1 G4=C2 -> no válido
... y 35 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 8 (límite para revisar todo: 16)
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=C1 G4=C2 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=- G4=C2 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=C2 G4=C1 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=- G4=C1 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=C1 G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=C2 G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C2 G5=C1 G2=C3 G1=- G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=C1 G4=C2 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=- G4=C2 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=C2 G4=C1 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=- G4=C1 -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=C1 G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=C2 G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=C3 G5=C1 G2=C3 G1=- G4=- -> no válida
combinación G3=C1 G6=C2 G8=C1 G7=- G5=C1 G2=C3 G1=C1 G4=C2 -> no válida
... y 18 156 líneas más del mismo tipo
```

</details>

<details><summary>8. Último rescate de prioridad 1: detalle</summary>

```text
prueba rescatar G8 con C2
pone G8 a C2
quita G8 a C2
prueba rescatar G8 con C1
pone G8 a C1
quita G8 a C1
prueba rescatar G8 con C3
pone G8 a C3
quita G8 a C3
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G1: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 65 536
- Cambios probados al reacomodar: 19
- Repartos probados moviendo giras en la búsqueda: 54
- Repartos completos puntuados en la revisión de combinaciones: 18 171
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 5 de 8. Con vehículo: 5 de 8.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-03 |  |
| 2 | C3 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |
| 5 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 1 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 2 de 28 horas). (+1 motivos) |
| 6 | C2 | MIC-02 |  |
| 7 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 1 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 2 de 28 horas). (+1 motivos) |
| 8 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 1 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 2 de 28 horas). (+1 motivos) |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 1 | 0 | 1 h | 0 h | 0 | 90 h |
| C2 | 6, 4 | 0 | 2 h | 0 h | 0 | 89,5 h |
| C3 | 2 | 0 | 0 h | 0 h | 0 | - |

**Comprobaciones independientes**

- Tiempo: choferes 10,37 ms, vehículos 0,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 8; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 36 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 4: 10 giras y 3 choferes

10 giras. Revisa todo. El mes mezclado sube a 71 316 repartos completos.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E4-A](#e4-a) | Horarios iguales | 3 | 10 | 10 / 10 de 10 | Sí | 648 | 75 | 3,2 ms | Óptimo comprobado |
| [E4-B](#e4-b) | Horarios y prioridades variados | 3 | 10 | 10 / 10 de 10 | Sí | 1 296 | 151 | 5,7 ms | Óptimo comprobado |
| [E4-C](#e4-c) | Restricciones de vehículo | 3 | 10 | 10 / 10 de 10 | Sí | 288 | 66 | 3,6 ms | Óptimo comprobado |
| [E4-D](#e4-d) | Faltan choferes | 3 | 10 | 8 / 8 de 10 | Sí | 216 | 70 | 2,8 ms | Óptimo comprobado |
| [E4-E](#e4-e) | Mes mezclado | 3 | 10 | 7 / 7 de 10 | Sí | 71 316 | 103 | 31 ms | Óptimo comprobado |

<a id="e4-a"></a>

### E4-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 10 y vehículo a 10 de 10 filas. Revisó todo (648 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 10 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 7 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 8 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 9 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 10 | jue 7 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 10 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 20 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 75 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 648; ramas descartadas porque dejarían giras sin atender: 646; ramas descartadas porque rompen una regla: 645 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10] > C2 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10] > C3 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10]
pone G4 a C1
pone G5 a C2
pone G6 a C3
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G7,G8,G9,G10] > C2 lleva 1 h, le sirven [G7,G8,G9,G10] > C3 lleva 1 h, le sirven [G7,G8,G9,G10]
pone G7 a C1
pone G8 a C2
pone G9 a C3
turnos (prioridad interna 3): C1 lleva 1,5 h, le sirven [G10] > C2 lleva 1,5 h, le sirven [G10] > C3 lleva 1,5 h, le sirven [G10]
pone G10 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G4 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G4 de C1 a C3, G6 de C3 a C1   (x2)
rechaza G5 de C2 a C3, G6 de C3 a C2   (x2)
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G7 de C1 a C3, G9 de C3 a C1
rechaza G8 de C2 a C3, G9 de C3 a C2
... y 4 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 723, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C2 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=- G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=- G9=C3 G10=C1 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=- G9=C3 G10=C1 -> no mejora
... y 59 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 10 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C3 G9=C1 G10=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C3 G9=C1 G10=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C3 G9=C1 G10=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 G9=C1 G10=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 G9=C1 G10=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C3 G8=C2 G9=C1 G10=C3 -> no mejora
... y 633 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 1 048 576
- Cambios probados al reacomodar: 20
- Repartos probados moviendo giras en la búsqueda: 75
- Repartos completos puntuados en la revisión de combinaciones: 648
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 10 de 10. Con vehículo: 10 de 10.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C3 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C3 | MIC-03 |  |
| 10 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4, 7, 10 | 0 | 2 h | 0 h | 0 | 19 h |
| C2 | 2, 5, 8 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C3 | 3, 6, 9 | 0 | 1,5 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,23 ms, vehículos 0,45 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 10; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 648 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e4-b"></a>

### E4-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 10 y vehículo a 10 de 10 filas. Revisó todo (1 296 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 10 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:00 | 13:00 | 2 | 3 |  |
| 2 | lun 4 11:30 | 18:00 | 4 | 3 |  |
| 3 | lun 4 10:00 | 14:30 | 3 | 3 |  |
| 4 | mar 5 06:30 | 13:00 | 2 | 3 |  |
| 5 | mar 5 12:30 | 17:30 | 2 | 3 |  |
| 6 | mar 5 10:30 | 19:00 | 3 | 3 |  |
| 7 | mié 6 12:30 | 16:00 | 4 | 3 |  |
| 8 | mié 6 10:00 | 13:00 | 4 | 3 |  |
| 9 | mié 6 08:00 | 16:30 | 4 | 3 |  |
| 10 | jue 7 08:30 | 14:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 5 |
| 5. Repartir lo que queda | asignaciones hechas: 5 |
| 6. Reacomodar | cambios probados: 37; cambios aceptados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 3 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 150 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 296; ramas descartadas porque rompen una regla: 4 230; ramas descartadas porque dejarían giras sin atender: 2 762; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C2  G5=C3  G6=C1  G7=C3  G8=C2  G9=C1  G10=C2 |
| 6. Después de reacomodar | G1=C2  G2=C3  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C2  G9=C3  G10=C2 |
| 7. Después de la búsqueda | G1=C2  G2=C3  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C3 |
| 8. Resultado | G1=C2  G2=C3  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C3 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G4,G5] > C2 lleva 0 h, le sirven [G1,G4,G5] > C3 lleva 0 h, le sirven [G1,G4,G5]
pone G1 a C1
pone G4 a C2
pone G5 a C3
turnos (prioridad interna 5): C1 lleva 2,5 h, le sirven [G6]
pone G6 a C1
turnos (prioridad interna 7): C2 lleva 1 h, le sirven [G2] > C3 lleva 1 h, le sirven [G2]
pone G2 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G10: en orden de preferencia [C2 (día libre, extras 0 h, descanso 43,5 h, acumulado 2,5 h) > C3 (día libre, extras 0 h, descanso 39 h, acumulado 1 h) > C1 (día libre, extras 0 h, descanso 37,5 h, acumulado 5 h)] -> elige C2
pone G10 a C2
G3: en orden de preferencia [C3 (día libre, extras 0 h, descanso 22 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G3 a C3
G7: en orden de preferencia [C3 (día libre, extras 0 h, descanso 19 h, acumulado 1 h) > C1 (día libre, extras 0 h, descanso 17,5 h, acumulado 5 h) > C2 (día libre, extras 0 h, descanso 16,5 h, acumulado 2,5 h)] -> elige C3
pone G7 a C3
G8: en orden de preferencia [C2 (día libre, extras 0 h, descanso 19,5 h, acumulado 2,5 h) > C1 (día libre, extras 0 h, descanso 15 h, acumulado 5 h)] | descartados [C3: se le cruza con otra gira] -> elige C2
pone G8 a C2
G9: en orden de preferencia [C1 (día libre, extras 0 h, descanso 13 h, acumulado 5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G9 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a C2, G2 de C2 a C1
ACEPTA G7 de C3 a C1, G9 de C1 a C3
rechaza G7 de C1 a C2, G8 de C2 a C1
rechaza G8 de C2 a C3, G9 de C3 a C2   (x2)
rechaza G7 de C1 a C3, G9 de C3 a C1
ACEPTA G2 de C1 a C3, G3 de C3 a C1
rechaza G4 de C2 a C1, G6 de C1 a C2   (x2)
rechaza G5 de C3 a C1, G6 de C1 a C3   (x2)
rechaza G1 de C2 a C1, G3 de C1 a C2
rechaza G1 de C2 a C3, G2 de C3 a C2
rechaza G4 de C2 a C3, G5 de C3 a C2   (x2)
rechaza G10 de C2 a C1
... y 21 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 724, mejoras 1, revisó todo: sí, llegó al tope: no
quita G10 a C2
quita G8 a C2
quita G9 a C3
pone G10 a C3
pone G8 a C3
pone G9 a C2
fin de la vuelta: repartos puntuados 723, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=- G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=- G2=C3 G4=C2 G6=- G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=- G5=C3 G9=C3 G8=C2 G7=- G10=C2 -> no mejora
prueba G1=C2 G3=- G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=- G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=- G10=C2 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=- G10=C2 -> no mejora
prueba G1=- G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=- G3=C1 G2=C3 G4=- G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=- G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=- G7=C1 G10=C2 -> no mejora
prueba G1=- G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C1 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=- G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=- G6=C1 G5=C3 G9=C3 G8=- G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=- G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C1 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=- G7=C1 G10=C2 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=- G7=C1 G10=C1 -> no mejora
prueba G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C1 -> no mejora
... y 134 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 10 (límite para revisar todo: 16)
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C1 G7=C2 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C1 G8=C2 G7=C3 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C1 G8=C3 G7=C2 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C2 G8=C1 G7=C3 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C2 G8=C3 G7=C1 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C3 G8=C1 G7=C2 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C1 G8=C2 G7=C3 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C1 G8=C3 G7=C2 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C2 G8=C1 G7=C3 G10=C2 -> no mejora
combinación G1=C2 G3=C3 G2=C1 G4=C2 G6=C1 G5=C3 G9=C2 G8=C3 G7=C1 G10=C2 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C2 G7=C1 G10=C1 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C3 G8=C1 G7=C2 G10=C1 -> no mejora
combinación G1=C2 G3=C1 G2=C3 G4=C2 G6=C1 G5=C3 G9=C1 G8=C2 G7=C3 G10=C1 -> no mejora
... y 1 283 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G2: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 1 048 576
- Cambios probados al reacomodar: 37
- Repartos probados moviendo giras en la búsqueda: 151
- Repartos completos puntuados en la revisión de combinaciones: 1 296
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 10 de 10. Con vehículo: 10 de 10.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C3 | MIC-03 |  |
| 3 | C1 | MIC-02 |  |
| 4 | C2 | MIC-01 |  |
| 5 | C3 | MIC-02 |  |
| 6 | C1 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C3 | MIC-02 |  |
| 9 | C2 | MIC-03 |  |
| 10 | C3 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 6, 7 | 0 | 2,5 h | 0 h | 0 | 17,5 h |
| C2 | 1, 4, 9 | 0 | 3,5 h | 0 h | 0 | 17,5 h |
| C3 | 2, 5, 8, 10 | 0 | 2,5 h | 0 h | 0 | 16,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 5,73 ms, vehículos 0,53 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 10; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 648 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e4-c"></a>

### E4-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 10 y vehículo a 10 de 10 filas. Revisó todo (288 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 10 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 09:30 | 12:30 | 3 | 3 |  |
| 2 | lun 4 07:30 | 12:00 | 3 | 3 | ya trae SED-02 |
| 3 | lun 4 10:00 | 15:30 | 2 | 3 |  |
| 4 | mar 5 13:00 | 22:00 | 4 | 3 |  |
| 5 | mar 5 11:00 | 14:30 | 2 | 3 |  |
| 6 | mar 5 06:00 | 14:00 | 4 | 3 | ya trae MIC-04 |
| 7 | mié 6 05:00 | 13:00 | 4 | 3 |  |
| 8 | mié 6 06:30 | 13:00 | 3 | 3 |  |
| 9 | mié 6 12:00 | 19:30 | 3 | 3 |  |
| 10 | jue 7 12:30 | 21:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 6 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 29; cambios aceptados: 5 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 66 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 288; ramas descartadas porque rompen una regla: 1 494; ramas descartadas porque dejarían giras sin atender: 1 012 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=- |
| 5. Primer reparto | G1=C2  G2=-  G3=C1  G4=C2  G5=C1  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1 |
| 6. Después de reacomodar | G1=C3  G2=C1  G3=C2  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C3 |
| 7. Después de la búsqueda | G1=C3  G2=C1  G3=C2  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C3 |
| 8. Resultado | G1=C3  G2=C1  G3=C2  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C3 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G10] > C2 lleva 0 h, le sirven [G10] > C3 lleva 0 h, le sirven [G10]
pone G10 a C1
turnos (prioridad interna 5): C2 lleva 0 h, le sirven [G8,G9] > C3 lleva 0 h, le sirven [G8,G9] > C1 lleva 5 h, le sirven [G8,G9]
pone G8 a C2
pone G9 a C3
turnos (prioridad interna 7): C2 lleva 1 h, le sirven [G4] > C3 lleva 3 h, le sirven [G4,G6] > C1 lleva 5 h, le sirven [G4,G6,G7]
pone G4 a C2
pone G6 a C3
pone G7 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [C1 (día libre, extras 0 h, descanso 37,5 h, acumulado 7,5 h) > C2 (día libre, extras 0 h, descanso 21,5 h, acumulado 6,5 h) > C3 (día libre, extras 0 h, descanso 14,5 h, acumulado 4,5 h)] -> elige C1
pone G3 a C1
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso 14,5 h, acumulado 7,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G5 a C1
G1: en orden de preferencia [C2 (día libre, extras 0 h, descanso 24,5 h, acumulado 6,5 h) > C3 (día libre, extras 0 h, descanso 17,5 h, acumulado 4,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G1 a C2
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: no puede manejar ese vehículo] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G4 de C2 a C1, G5 de C1 a C2   (x2)
rechaza G5 de C1 a C3, G6 de C3 a C1
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G7 de C1 a C3, G9 de C3 a C1
ACEPTA G1 de C2 a C3, G2 de nadie a C2
ACEPTA G8 de C2 a C3, G9 de C3 a C2
rechaza G7 de C1 a C2, G9 de C2 a C1   (x2)
rechaza G8 de C3 a C2, G9 de C2 a C3
ACEPTA G2 de C2 a C1, G3 de C1 a C2
ACEPTA G5 de C1 a C3, G6 de C3 a C1
ACEPTA G10 de C1 a C3
rechaza G4 de C2 a C3, G5 de C3 a C2
rechaza G5 de C3 a C1, G6 de C1 a C3
... y 13 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 354, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=- G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=- G5=C3 G4=C2 G7=- G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=- G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=- G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=- G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=- G1=C3 G3=C2 G6=- G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=- G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=- G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=- G7=C1 G8=C3 G9=- G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=- G6=C1 G5=C3 G4=- G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=- G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=- G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=- G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=- G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C1 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=- G9=C2 G10=C1 -> no mejora
prueba G2=C1 G1=- G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C1 -> no mejora
prueba G2=C1 G1=C3 G3=C2 G6=C1 G5=- G4=C2 G7=C1 G8=C3 G9=C2 G10=C1 -> no mejora
... y 50 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 10 (límite para revisar todo: 16)
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C2 G8=C3 G9=C1 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C3 G8=C1 G9=C2 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C2 G8=C1 G9=C3 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C3 G8=C2 G9=C1 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C2 G9=C3 G10=C3 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C2 G8=C3 G9=C1 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C3 G8=C1 G9=C2 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C2 G8=C1 G9=C3 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C3 G8=C2 G9=C1 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C2 G9=C3 G10=C1 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C1 G8=C3 G9=C2 G10=C2 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C2 G8=C3 G9=C1 G10=C2 -> no mejora
combinación G2=C1 G1=C3 G3=C2 G6=C1 G5=C3 G4=C2 G7=C3 G8=C1 G9=C2 G10=C2 -> no mejora
... y 273 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe SED-03 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G9: recibe SED-02 (intentos: 1)
   G4: recibe SED-02 (intentos: 1)
   G7: recibe SED-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 1 048 576
- Cambios probados al reacomodar: 29
- Repartos probados moviendo giras en la búsqueda: 66
- Repartos completos puntuados en la revisión de combinaciones: 288
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 10 de 10. Con vehículo: 10 de 10.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-01 |  |
| 2 | C1 | SED-02 |  |
| 3 | C2 | SED-03 |  |
| 4 | C2 | SED-02 |  |
| 5 | C3 | MIC-01 |  |
| 6 | C1 | MIC-04 |  |
| 7 | C1 | SED-03 |  |
| 8 | C3 | MIC-01 |  |
| 9 | C2 | SED-02 |  |
| 10 | C3 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 6, 7 | 0 | 4 h | 0 h | 0 | 15 h |
| C2 | 3, 4, 9 | 0 | 8,5 h | 0 h | 0 | 14 h |
| C3 | 1, 5, 8, 10 | 0 | 6 h | 0 h | 0 | 16 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,64 ms, vehículos 0,34 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 10; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 288 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e4-d"></a>

### E4-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 8 y vehículo a 8 de 10 filas. Revisó todo (216 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 10 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 4 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 7 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 8 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 9 | mié 6 08:00 | 12:00 | 4 | 3 |  |
| 10 | mié 6 08:00 | 12:00 | 2 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 0 | 0 |
| 2. Prioridad 1 con 5 o más | 2 | 2 |
| 3. Prioridad 2 | 4 | 4 |
| 4. Prioridad 3 | 2 | 1 |
| 5. Prioridad 4 | 2 | 1 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 8 |
| 6. Reacomodar | cambios probados: 22 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 70 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 1 395; combinaciones completas puntuadas: 216; ramas descartadas porque dejarían giras sin atender: 319 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=- |
| 5. Primer reparto | G1=-  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=-  G8=C2  G9=C2  G10=C1 |
| 6. Después de reacomodar | G1=-  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=-  G8=C2  G9=C2  G10=C1 |
| 7. Después de la búsqueda | G1=-  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=-  G8=C2  G9=C2  G10=C1 |
| 8. Resultado | G1=-  G2=C3  G3=C1  G4=C2  G5=C1  G6=C3  G7=-  G8=C2  G9=C2  G10=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G3 a C1
G8: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G8 a C2
G2: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C3
pone G2 a C3
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G5 a C1
G6: en orden de preferencia [C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G6 a C3
G10: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G10 a C1
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G4 a C2
G7: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer
... y 4 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G9 de C2 a C3
rechaza G10 de C1 a C2, G9 de C2 a C1   (x2)
rechaza G1 de nadie a C2, G4 de C2 a nadie
rechaza G3 de C1 a C2, G4 de C2 a C1
rechaza G2 de C3 a C2, G4 de C2 a C3   (x2)
rechaza G1 de nadie a C3, G2 de C3 a nadie
rechaza G2 de C3 a C1, G3 de C1 a C3
rechaza G5 de C1 a nadie, G7 de nadie a C1
rechaza G5 de C1 a C2, G8 de C2 a C1
rechaza G5 de C1 a C3, G6 de C3 a C1   (x2)
rechaza G6 de C3 a nadie, G7 de nadie a C3
rechaza G6 de C3 a C2, G8 de C2 a C3
rechaza G10 de C1 a C3
... y 10 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 286, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=C1 G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=C2 G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=C3 G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=- G2=C3 G3=C1 G4=C2 G5=- G6=C3 G7=C1 G8=C2 G10=C1 G9=C2 -> no mejora
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=C2 G8=- G10=C1 G9=C2 -> no mejora
prueba G1=- G2=C3 G3=C1 G4=- G5=C1 G6=C3 G7=C2 G8=- G10=C1 G9=C2 -> no mejora
prueba G1=- G2=C3 G3=C1 G4=- G5=C1 G6=C3 G7=C2 G8=- G10=C1 G9=C3 -> no mejora
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=C2 G8=- G10=C1 G9=C3 -> no mejora
prueba G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=- G7=C3 G8=C2 G10=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=C2 G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=C3 G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
prueba G1=C2 G2=C3 G3=C1 G4=- G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
prueba G1=C2 G2=C3 G3=C1 G4=- G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C3 -> no mejora
prueba G1=C3 G2=- G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
... y 52 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 10 (límite para revisar todo: 16)
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C3 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C2 G9=C1 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C2 G9=C3 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C3 G9=C2 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C1 G6=C3 G7=- G8=C2 G10=C3 G9=C1 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C1 G9=C3 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C2 G9=C1 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C2 G9=C3 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C3 G9=C2 -> no mejora
combinación G1=- G2=C3 G3=C1 G4=C2 G5=C3 G6=C1 G7=- G8=C2 G10=C3 G9=C1 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=C3 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C2 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=C3 G5=C1 G6=C3 G7=- G8=C2 G10=C1 G9=C3 -> no mejora
combinación G1=- G2=C2 G3=C1 G4=C3 G5=C1 G6=C3 G7=- G8=C2 G10=C2 G9=C1 -> no mejora
... y 201 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-03 (intentos: 1)
   G9: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 1 048 576
- Cambios probados al reacomodar: 22
- Repartos probados moviendo giras en la búsqueda: 70
- Repartos completos puntuados en la revisión de combinaciones: 216
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 8 de 10. Con vehículo: 8 de 10.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 4 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 2 | C3 | MIC-02 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-03 |  |
| 5 | C1 | MIC-02 |  |
| 6 | C3 | MIC-03 |  |
| 7 | - | - | El chofer C1 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 8 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 8 | C2 | MIC-01 |  |
| 9 | C2 | MIC-02 |  |
| 10 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 5, 10 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 4, 8, 9 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 2, 6 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 2,78 ms, vehículos 0,42 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 10; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 216 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e4-e"></a>

### E4-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 7 y vehículo a 7 de 10 filas. Revisó todo (71 316 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 10 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 9 06:30 | 09:30 | 3 | 4 |  |
| 2 | vie 8 09:00 | 18:00 | 1 | 3 |  |
| 3 | jue 7 13:00 | 20:30 | 2 | 5 |  |
| 4 | lun 11 05:30 | 11:30 | 3 | 8 |  |
| 5 | vie 8 08:00 | 17:00 | 2 | 2 |  |
| 6 | lun 11 09:30 | 14:00 | 4 | 10 |  |
| 7 | lun 11 08:30 | 17:00 | 2 | 4 |  |
| 8 | dom 10 06:00 | 14:00 | 1 | 3 |  |
| 9 | dom 10 05:30 | 11:30 | 6 | 10 | Servicios Generales |
| 10 | sáb 9 06:30 | 10:00 | 6 | 1 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 12 |
| 4. Llenar el sobresueldo | asignaciones hechas: 2 |
| 5. Repartir lo que queda | asignaciones hechas: 1 |
| 6. Reacomodar | cambios probados: 12 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 4 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 102 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 31 560; combinaciones completas puntuadas: 71 316; ramas descartadas porque dejarían giras sin atender: 380; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=- |
| 5. Primer reparto | G1=-  G2=C1  G3=C1  G4=C3  G5=C2  G6=C2  G7=C1  G8=C1  G9=-  G10=- |
| 6. Después de reacomodar | G1=-  G2=C1  G3=C1  G4=C3  G5=C2  G6=C2  G7=C1  G8=C1  G9=-  G10=- |
| 7. Después de la búsqueda | G1=-  G2=C2  G3=C1  G4=C1  G5=C3  G6=C2  G7=C3  G8=C1  G9=-  G10=- |
| 8. Resultado | G1=-  G2=C2  G3=C1  G4=C1  G5=C3  G6=C2  G7=C3  G8=C1  G9=-  G10=- |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G8: pueden [C1,C2,C3] -> cubre C1
pone G8 a C1
pone G2 a C1
pone G7 a C1
pone G3 a C1
quita G8 a C1
quita G2 a C1
quita G7 a C1
quita G3 a C1
obligatoria G8: pueden [C2,C3] -> cubre C2
pone G8 a C2
pone G2 a C2
pone G7 a C2
pone G3 a C2
intento de pasar las obligatorias de C1 a otro chofer: se deshace
quita G8 a C1
... y 14 líneas más del mismo tipo
```

</details>

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G5] > C3 lleva 0 h, le sirven [G5]
pone G5 a C2
turnos (prioridad interna 6): C3 lleva 0 h, le sirven [G4] > C2 lleva 0,5 h, le sirven [G4]
pone G4 a C3
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G9: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G6: en orden de preferencia [C2 (día libre, extras 0 h, descanso 64,5 h, acumulado 0,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G6 a C2
G10: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G6 de C2 a C1, G7 de C1 a C2   (x2)
rechaza G4 de C3 a C2, G6 de C2 a C3   (x2)
rechaza G4 de C3 a C1, G7 de C1 a C3   (x2)
rechaza G3 de C1 a C3
rechaza G3 de C1 a C2
rechaza G5 de C2 a C3
rechaza G2 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G2 de C1 a C3
G9: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G10: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 35710, mejoras 1, revisó todo: sí, llegó al tope: no
quita G2 a C1
quita G7 a C1
quita G5 a C2
quita G4 a C3
pone G2 a C2
pone G7 a C3
pone G5 a C3
pone G4 a C1
G9: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G10: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
fin de la vuelta: repartos puntuados 35709, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G3=C1 G5=C2 G2=C1 G1=- G10=- G9=C1 G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=- G9=C3 G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C3 G2=C1 G1=- G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C3 G2=C1 G1=- G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=- -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=- -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=- G9=C3 G8=C1 G4=- G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=C2 G10=- G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=C3 G10=- G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=C2 G10=- G9=- G8=C1 G4=C3 G7=C1 G6=- -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=C3 G10=- G9=- G8=C1 G4=- G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=C1 G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=C2 G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C1 G5=C2 G2=C1 G1=- G10=C3 G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
prueba G3=C2 G5=C2 G2=C1 G1=- G10=- G9=- G8=C1 G4=C3 G7=C1 G6=C2 -> no válido
... y 80 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 9 (límite para revisar todo: 16)
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C2 G9=C2 G8=C1 G4=C3 G7=C1 G6=C2 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C3 G9=C2 G8=C1 G4=C3 G7=C1 G6=C2 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=C2 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C2 G9=C2 G8=C1 G4=C3 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C3 G9=C2 G8=C1 G4=C3 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=C2 G8=C1 G4=C3 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C2 G9=C2 G8=C1 G4=C2 G7=C1 G6=C3 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C3 G9=C2 G8=C1 G4=C2 G7=C1 G6=C3 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=C2 G8=C1 G4=C2 G7=C1 G6=C3 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C2 G9=C2 G8=C1 G4=C2 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C3 G9=C2 G8=C1 G4=C2 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=C2 G8=C1 G4=C2 G7=C1 G6=- -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C2 G9=C2 G8=C1 G4=- G7=C1 G6=C2 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=C3 G9=C2 G8=C1 G4=- G7=C1 G6=C2 -> no válida
combinación G3=C1 G5=C2 G2=C1 G1=C1 G10=- G9=C2 G8=C1 G4=- G7=C1 G6=C2 -> no válida
... y 71 303 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 1 048 576
- Cambios probados al reacomodar: 12
- Repartos probados moviendo giras en la búsqueda: 103
- Repartos completos puntuados en la revisión de combinaciones: 71 316
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 7 de 10. Con vehículo: 7 de 10.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 6 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 1.5 de 28 horas). (+1 motivos) |
| 2 | C2 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |
| 5 | C3 | MIC-02 |  |
| 6 | C2 | MIC-03 |  |
| 7 | C3 | MIC-01 |  |
| 8 | C1 | MIC-01 |  |
| 9 | - | - | El chofer C1 ya está asignado a la gira 8 (del 10/05/2026 06:00 al 10/05/2026 14:00), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 1.5 de 28 horas). (+1 motivos) |
| 10 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 6 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 1.5 de 28 horas). (+1 motivos) |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 8, 4 | 0 | 6 h | 8 h | 1 | 15,5 h |
| C2 | 2, 6 | 0 | 1,5 h | 0 h | 0 | 63,5 h |
| C3 | 5, 7 | 0 | 1 h | 0 h | 0 | 63,5 h |

Avisos del programa:

- Gira 8: Asignada a C1 con sobresueldo al 21.4% (6 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 30,6 ms, vehículos 0,5 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Giras que se pueden mover: 9; fijas por regla: 1.
- Fuerza bruta independiente (terminó; revisó 16 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 5: 12 giras y 3 choferes

12 giras. Revisa todo, pero el mes mezclado ya llega a 284 373, más de la mitad del tope.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E5-A](#e5-a) | Horarios iguales | 3 | 12 | 12 / 12 de 12 | Sí | 1 296 | 102 | 4,4 ms | Óptimo comprobado |
| [E5-B](#e5-b) | Horarios y prioridades variados | 3 | 12 | 12 / 12 de 12 | Sí | 1 296 | 102 | 6,5 ms | Óptimo comprobado |
| [E5-C](#e5-c) | Restricciones de vehículo | 3 | 12 | 12 / 12 de 12 | Sí | 576 | 159 | 5,5 ms | Óptimo comprobado |
| [E5-D](#e5-d) | Faltan choferes | 3 | 12 | 9 / 9 de 12 | Sí | 864 | 89 | 4,3 ms | Óptimo comprobado |
| [E5-E](#e5-e) | Mes mezclado | 3 | 12 | 6 / 6 de 12 | Sí | 284 373 | 82 | 125 ms | Óptimo comprobado |

<a id="e5-a"></a>

### E5-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 12 filas. Revisó todo (1 296 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 12 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 7 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 8 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 9 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 10 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 11 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 12 | jue 7 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 12 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 24 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 102 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 296; ramas descartadas porque rompen una regla: 3 885; ramas descartadas porque dejarían giras sin atender: 2 590 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...] > C2 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...] > C3 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...]
pone G4 a C1
pone G5 a C2
pone G6 a C3
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12] > C2 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12] > C3 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12]
pone G7 a C1
pone G8 a C2
pone G9 a C3
turnos (prioridad interna 3): C1 lleva 1,5 h, le sirven [G10,G11,G12] > C2 lleva 1,5 h, le sirven [G10,G11,G12] > C3 lleva 1,5 h, le sirven [G10,G11,G12]
pone G10 a C1
pone G11 a C2
pone G12 a C3
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G4 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G4 de C1 a C3, G6 de C3 a C1   (x2)
rechaza G5 de C2 a C3, G6 de C3 a C2   (x2)
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G7 de C1 a C3, G9 de C3 a C1
rechaza G8 de C2 a C3, G9 de C3 a C2
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1398, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=- G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=- G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=- G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=- G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=- G8=C2 G9=C3 G10=- G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=- G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=- G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=- G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=- G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
prueba G1=C1 G2=C2 G3=C3 G4=C1 G5=- G6=C3 G7=C1 G8=- G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
... y 86 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 12 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C3 G12=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C1 G12=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C3 G12=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C3 G11=C2 G12=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C3 G11=C1 G12=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C1 G11=C2 G12=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C1 G11=C3 G12=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C2 G11=C1 G12=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C2 G11=C3 G12=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C3 G11=C2 G12=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C3 G9=C2 G10=C3 G11=C1 G12=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C2 G12=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C3 G12=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C2 G11=C1 G12=C3 -> no mejora
... y 1 281 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16 777 216
- Cambios probados al reacomodar: 24
- Repartos probados moviendo giras en la búsqueda: 102
- Repartos completos puntuados en la revisión de combinaciones: 1 296
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 12 de 12. Con vehículo: 12 de 12.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C3 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C3 | MIC-03 |  |
| 10 | C1 | MIC-01 |  |
| 11 | C2 | MIC-02 |  |
| 12 | C3 | MIC-03 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4, 7, 10 | 0 | 2 h | 0 h | 0 | 19 h |
| C2 | 2, 5, 8, 11 | 0 | 2 h | 0 h | 0 | 19 h |
| C3 | 3, 6, 9, 12 | 0 | 2 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,4 ms, vehículos 0,34 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 12; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 1 296 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e5-b"></a>

### E5-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 12 filas. Revisó todo (1 296 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 12 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 12:30 | 17:00 | 3 | 3 |  |
| 2 | lun 4 10:00 | 15:00 | 3 | 3 |  |
| 3 | lun 4 10:00 | 19:00 | 3 | 3 |  |
| 4 | mar 5 12:30 | 18:00 | 4 | 3 |  |
| 5 | mar 5 08:30 | 15:00 | 3 | 3 |  |
| 6 | mar 5 05:00 | 14:00 | 3 | 3 |  |
| 7 | mié 6 05:30 | 10:30 | 4 | 3 |  |
| 8 | mié 6 05:00 | 10:00 | 3 | 3 |  |
| 9 | mié 6 07:30 | 12:30 | 4 | 3 |  |
| 10 | jue 7 12:00 | 19:00 | 2 | 3 |  |
| 11 | jue 7 05:30 | 13:00 | 2 | 3 |  |
| 12 | jue 7 07:30 | 13:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 8 |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 45; cambios aceptados: 4 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 102 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 296; ramas descartadas porque rompen una regla: 4 749; ramas descartadas porque dejarían giras sin atender: 3 022 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C2  G4=C3  G5=C2  G6=C1  G7=C2  G8=C3  G9=C1  G10=C1  G11=C2  G12=C3 |
| 6. Después de reacomodar | G1=C2  G2=C3  G3=C1  G4=C1  G5=C2  G6=C3  G7=C2  G8=C3  G9=C1  G10=C1  G11=C3  G12=C2 |
| 7. Después de la búsqueda | G1=C2  G2=C3  G3=C1  G4=C1  G5=C2  G6=C3  G7=C2  G8=C3  G9=C1  G10=C1  G11=C3  G12=C2 |
| 8. Resultado | G1=C2  G2=C3  G3=C1  G4=C1  G5=C2  G6=C3  G7=C2  G8=C3  G9=C1  G10=C1  G11=C3  G12=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G10,G11] > C2 lleva 0 h, le sirven [G10,G11] > C3 lleva 0 h, le sirven [G10,G11]
pone G10 a C1
pone G11 a C2
turnos (prioridad interna 5): C3 lleva 0 h, le sirven [G1,G3,G6,G8] > C2 lleva 2 h, le sirven [G1,G3,G6,G8] > C1 lleva 2,5 h, le sirven [G1,G3,G6,G8]
pone G1 a C3
pone G3 a C2
pone G6 a C1
turnos (prioridad interna 5): C3 lleva 0,5 h, le sirven [G8] > C2 lleva 4,5 h, le sirven [G8] > C1 lleva 5 h, le sirven [G8]
pone G8 a C3
turnos (prioridad interna 7): C3 lleva 3 h, le sirven [G4] > C2 lleva 4,5 h, le sirven [G4,G7] > C1 lleva 5 h, le sirven [G7]
pone G4 a C3
pone G7 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G12: en orden de preferencia [C3 (día libre, extras 0 h, descanso 21,5 h, acumulado 4,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G12 a C3
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso 14 h, acumulado 5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G2 a C1
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 13,5 h, acumulado 6,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G5 a C2
G9: en orden de preferencia [C1 (día libre, extras 0 h, descanso 17,5 h, acumulado 5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G9 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G4 de C3 a C1, G6 de C1 a C3
rechaza G7 de C2 a C1, G9 de C1 a C2   (x2)
rechaza G7 de C2 a C3, G8 de C3 a C2   (x2)
rechaza G8 de C3 a C1, G9 de C1 a C3   (x2)
ACEPTA G1 de C3 a C1, G2 de C1 a C3
rechaza G1 de C1 a C3, G2 de C3 a C1
rechaza G2 de C3 a C2, G3 de C2 a C3
ACEPTA G1 de C1 a C2, G3 de C2 a C1
rechaza G4 de C1 a C2, G5 de C2 a C1
rechaza G5 de C2 a C3, G6 de C3 a C2   (x2)
rechaza G4 de C1 a C3, G6 de C3 a C1
rechaza G10 de C1 a C2, G11 de C2 a C1
... y 29 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1398, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G2=C3 G3=- G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=- G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=- -> no mejora
prueba G2=C3 G3=- G1=C2 G6=C3 G5=C2 G4=- G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=- G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=- G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=- -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=- G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=- -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=- G11=C3 G12=C2 G10=- -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=- G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=- G8=C3 G7=C2 G9=- G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=- G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=- G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=- G6=C3 G5=C2 G4=C1 G8=C3 G7=- G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=- G4=C1 G8=C3 G7=- G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=- G9=C1 G11=C3 G12=- G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=- G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
prueba G2=C3 G3=C1 G1=- G6=C3 G5=- G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
... y 86 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 12 (límite para revisar todo: 16)
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C3 G7=C1 G9=C2 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C1 G7=C2 G9=C3 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C1 G7=C3 G9=C2 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C2 G7=C1 G9=C3 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C2 G4=C1 G8=C2 G7=C3 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C3 G7=C1 G9=C2 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C1 G7=C2 G9=C3 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C1 G7=C3 G9=C2 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C2 G7=C1 G9=C3 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C3 G5=C1 G4=C2 G8=C2 G7=C3 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C1 G5=C2 G4=C3 G8=C3 G7=C2 G9=C1 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C1 G5=C2 G4=C3 G8=C3 G7=C1 G9=C2 G11=C3 G12=C2 G10=C1 -> no mejora
combinación G2=C3 G3=C1 G1=C2 G6=C1 G5=C2 G4=C3 G8=C1 G7=C2 G9=C3 G11=C3 G12=C2 G10=C1 -> no mejora
... y 1 281 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16 777 216
- Cambios probados al reacomodar: 45
- Repartos probados moviendo giras en la búsqueda: 102
- Repartos completos puntuados en la revisión de combinaciones: 1 296
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 12 de 12. Con vehículo: 12 de 12.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-01 |  |
| 2 | C3 | MIC-02 |  |
| 3 | C1 | MIC-03 |  |
| 4 | C1 | MIC-03 |  |
| 5 | C2 | MIC-01 |  |
| 6 | C3 | MIC-02 |  |
| 7 | C2 | MIC-02 |  |
| 8 | C3 | MIC-01 |  |
| 9 | C1 | MIC-03 |  |
| 10 | C1 | MIC-01 |  |
| 11 | C3 | MIC-02 |  |
| 12 | C2 | MIC-03 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 4, 9, 10 | 0 | 6,5 h | 0 h | 0 | 13,5 h |
| C2 | 1, 5, 7, 12 | 0 | 2,5 h | 0 h | 0 | 14,5 h |
| C3 | 2, 6, 8, 11 | 0 | 7 h | 0 h | 0 | 14 h |

**Comprobaciones independientes**

- Tiempo: choferes 6,52 ms, vehículos 0,36 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 12; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 1 296 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e5-c"></a>

### E5-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 12 filas. Revisó todo (576 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 12 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 15:00 | 4 | 3 | ya trae MIC-04 |
| 2 | lun 4 10:00 | 17:00 | 3 | 3 |  |
| 3 | lun 4 08:00 | 13:30 | 3 | 3 |  |
| 4 | mar 5 11:30 | 17:30 | 3 | 3 |  |
| 5 | mar 5 05:00 | 13:00 | 3 | 3 | ya trae SED-03 |
| 6 | mar 5 06:30 | 12:00 | 2 | 3 |  |
| 7 | mié 6 13:00 | 18:00 | 4 | 3 |  |
| 8 | mié 6 08:30 | 17:00 | 2 | 3 |  |
| 9 | mié 6 05:00 | 13:30 | 3 | 3 |  |
| 10 | jue 7 07:30 | 14:30 | 4 | 3 | ya trae SED-03 |
| 11 | jue 7 13:00 | 17:00 | 3 | 3 | ya trae MIC-04 |
| 12 | jue 7 07:00 | 12:00 | 2 | 3 | ya trae SED-02 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 9 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 33; cambios aceptados: 5 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 8 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 158 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 576; ramas descartadas porque rompen una regla: 5 148; ramas descartadas porque dejarían giras sin atender: 4 226; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C2  G4=C2  G5=C1  G6=C3  G7=C2  G8=C1  G9=C3  G10=C1  G11=C3  G12=C2 |
| 6. Después de reacomodar | G1=C3  G2=C2  G3=C1  G4=C2  G5=C1  G6=C3  G7=C2  G8=C3  G9=C1  G10=C2  G11=C3  G12=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C3  G3=C2  G4=C3  G5=C2  G6=C1  G7=C3  G8=C2  G9=C1  G10=C2  G11=C3  G12=C1 |
| 8. Resultado | G1=C1  G2=C3  G3=C2  G4=C3  G5=C2  G6=C1  G7=C3  G8=C2  G9=C1  G10=C2  G11=C3  G12=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C3 lleva 0 h, le sirven [G6,G8] > C1 lleva 0 h, le sirven [G6,G8,G12] > C2 lleva 0 h, le sirven [G6,G8,G12]
pone G6 a C3
pone G8 a C1
pone G12 a C2
turnos (prioridad interna 5): C1 lleva 0,5 h, le sirven [G2,G4,G5,G11] > C2 lleva 0,5 h, le sirven [G2,G4,G5,G9] > C3 lleva 1 h, le sirven [G2,G9,G11]
pone G2 a C1
pone G4 a C2
pone G9 a C3
turnos (prioridad interna 5): C1 lleva 1 h, le sirven [G5,G11] > C3 lleva 3,5 h, le sirven [G11]
pone G5 a C1
pone G11 a C3
turnos (prioridad interna 7): C2 lleva 1,5 h, le sirven [G7]
pone G7 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 22 h, acumulado 3 h) > C3 (día libre, extras 0 h, descanso 17 h, acumulado 4 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G3 a C2
G1: en orden de preferencia [C3 (día libre, extras 0 h, descanso 15,5 h, acumulado 4 h)] | descartados [C1: se le cruza con otra gira; C2: no puede manejar ese vehículo] -> elige C3
pone G1 a C3
G10: en orden de preferencia [C1 (día libre, extras 0 h, descanso 14,5 h, acumulado 3,5 h)] | descartados [C2: se le cruza con otra gira; C3: no puede manejar ese vehículo] -> elige C1
pone G10 a C1
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C3 a C1, G2 de C1 a C3
rechaza G7 de C2 a C1, G8 de C1 a C2
rechaza G7 de C2 a C3, G9 de C3 a C2
ACEPTA G10 de C1 a C2, G12 de C2 a C1
rechaza G1 de C1 a C3, G2 de C3 a C1
ACEPTA G2 de C3 a C2, G3 de C2 a C3
ACEPTA G1 de C1 a C3, G3 de C3 a C1
rechaza G4 de C2 a C1, G5 de C1 a C2   (x2)
rechaza G4 de C2 a C3, G6 de C3 a C2   (x2)
ACEPTA G8 de C1 a C3, G9 de C3 a C1
rechaza G11 de C3 a C1
rechaza G8 de C3 a C1, G9 de C1 a C3
rechaza G7 de C2 a C3, G8 de C3 a C2
rechaza G10 de C2 a C1, G12 de C1 a C2
... y 17 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 368, mejoras 1, revisó todo: sí, llegó al tope: no
quita G5 a C1
quita G3 a C1
quita G4 a C2
quita G7 a C2
quita G2 a C2
quita G6 a C3
quita G1 a C3
quita G8 a C3
pone G5 a C2
pone G3 a C2
pone G4 a C3
pone G7 a C3
pone G2 a C3
pone G6 a C1
pone G1 a C1
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C3 G3=C1 G2=C2 G5=- G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=- G6=C3 G4=C2 G9=- G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=- G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=- G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=- G2=C2 G5=- G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=- G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=- G8=C3 G7=C2 G12=- G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=- G2=C2 G5=C1 G6=C3 G4=C2 G9=- G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=- G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=- G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=- G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=- G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=- G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=- G9=C1 G8=C3 G7=- G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=- G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=- G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=- G12=C1 G10=- G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=- G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
prueba G1=C3 G3=C1 G2=- G5=C1 G6=C3 G4=- G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
... y 142 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 12 (límite para revisar todo: 16)
combinación G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C1 G6=C3 G4=C2 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C2 G6=C3 G4=C1 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C2 G6=C3 G4=C1 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C2 G6=C3 G4=C1 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C1 G2=C2 G5=C2 G6=C3 G4=C1 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C1 G6=C3 G4=C2 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C1 G6=C3 G4=C2 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C1 G6=C3 G4=C2 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C2 G6=C3 G4=C1 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C3 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C2 G6=C3 G4=C1 G9=C1 G8=C3 G7=C2 G12=C1 G10=C2 G11=C1 -> no mejora
combinación G1=C3 G3=C2 G2=C1 G5=C2 G6=C3 G4=C1 G9=C2 G8=C3 G7=C1 G12=C1 G10=C2 G11=C3 -> no mejora
... y 563 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G6: recibe SED-02 (intentos: 1)
   G8: recibe SED-02 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G3: recibe SED-02 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G9: recibe SED-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16 777 216
- Cambios probados al reacomodar: 33
- Repartos probados moviendo giras en la búsqueda: 159
- Repartos completos puntuados en la revisión de combinaciones: 576
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 12 de 12. Con vehículo: 12 de 12.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-04 |  |
| 2 | C3 | MIC-01 |  |
| 3 | C2 | SED-02 |  |
| 4 | C3 | MIC-01 |  |
| 5 | C2 | SED-03 |  |
| 6 | C1 | SED-02 |  |
| 7 | C3 | MIC-01 |  |
| 8 | C2 | SED-02 |  |
| 9 | C1 | SED-03 |  |
| 10 | C2 | SED-03 |  |
| 11 | C3 | MIC-04 |  |
| 12 | C1 | SED-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 6, 9, 12 | 0 | 4 h | 0 h | 0 | 15,5 h |
| C2 | 3, 5, 8, 10 | 0 | 3 h | 0 h | 0 | 14,5 h |
| C3 | 2, 4, 7, 11 | 0 | 3,5 h | 0 h | 0 | 18,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 5,53 ms, vehículos 0,26 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 12; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 288 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e5-d"></a>

### E5-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 9 y vehículo a 9 de 12 filas. Revisó todo (864 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 12 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 1 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 4 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 6 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 7 | mar 5 08:00 | 12:00 | 1 | 3 |  |
| 8 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 9 | mié 6 08:00 | 12:00 | 4 | 3 |  |
| 10 | mié 6 08:00 | 12:00 | 1 | 3 |  |
| 11 | mié 6 08:00 | 12:00 | 4 | 3 |  |
| 12 | mié 6 08:00 | 12:00 | 3 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 3 | 3 |
| 2. Prioridad 1 con 5 o más | 1 | 1 |
| 3. Prioridad 2 | 1 | 1 |
| 4. Prioridad 3 | 2 | 2 |
| 5. Prioridad 4 | 5 | 2 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 9 |
| 6. Reacomodar | cambios probados: 27 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 89 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 7 965; combinaciones completas puntuadas: 864; ramas descartadas porque dejarían giras sin atender: 1 174 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=- |
| 5. Primer reparto | G1=C1  G2=C3  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3  G9=C2  G10=C3  G11=-  G12=C1 |
| 6. Después de reacomodar | G1=C1  G2=C3  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3  G9=C2  G10=C3  G11=-  G12=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C3  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3  G9=C2  G10=C3  G11=-  G12=C1 |
| 8. Resultado | G1=C1  G2=C3  G3=C2  G4=-  G5=C1  G6=-  G7=C2  G8=C3  G9=C2  G10=C3  G11=-  G12=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G1 a C1
G7: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G7 a C2
G10: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C3
pone G10 a C3
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G5 a C1
G2: en orden de preferencia [C3 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C3
pone G2 a C3
G8: en orden de preferencia [C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G8 a C3
G12: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C3: se le cruza con otra gira] -> elige C1
pone G12 a C1
G3: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G3 a C2
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C2 a nadie, G4 de nadie a C2
rechaza G1 de C1 a C2, G3 de C2 a C1
rechaza G2 de C3 a C2, G3 de C2 a C3   (x2)
rechaza G11 de nadie a C2, G9 de C2 a nadie
rechaza G12 de C1 a C2, G9 de C2 a C1   (x2)
rechaza G10 de C3 a C2, G9 de C2 a C3
rechaza G6 de nadie a C3, G8 de C3 a nadie
rechaza G5 de C1 a C3, G8 de C3 a C1
rechaza G7 de C2 a C3, G8 de C3 a C2
rechaza G11 de nadie a C1, G12 de C1 a nadie
rechaza G10 de C3 a C1, G12 de C1 a C3
rechaza G2 de C3 a nadie, G4 de nadie a C3
rechaza G1 de C1 a C3, G2 de C3 a C1
rechaza G5 de C1 a nadie, G6 de nadie a C1
... y 17 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 953, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1=C1 G2=C3 G3=C2 G4=C1 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=C2 G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=- G2=C3 G3=C2 G4=C1 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=- -> no mejora
prueba G1=C1 G2=- G3=C2 G4=C3 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C1 G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C3 G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no válido
prueba G1=C1 G2=C3 G3=C2 G4=- G5=- G6=C1 G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C2 G7=- G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=- G4=- G5=C1 G6=C2 G7=- G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
prueba G1=C1 G2=C3 G3=- G4=- G5=C1 G6=C2 G7=- G8=C3 G10=C3 G11=- G12=C1 G9=- -> no mejora
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C2 G7=- G8=C3 G10=C3 G11=- G12=C1 G9=- -> no mejora
prueba G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=C3 G7=C2 G8=- G10=C3 G11=- G12=C1 G9=C2 -> no mejora
... y 70 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 12 (límite para revisar todo: 16)
combinación G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C2 G12=C1 G9=- -> no mejora
combinación G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
combinación G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C2 G12=C1 G9=- -> no mejora
combinación G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
combinación G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C1 G12=C2 G9=- -> no mejora
combinación G1=C1 G2=C3 G3=C2 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C2 G9=C1 -> no mejora
combinación G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C1 G12=C2 G9=- -> no mejora
combinación G1=C1 G2=C3 G3=- G4=C2 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C2 G9=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C2 G12=C1 G9=- -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
combinación G1=C1 G2=C2 G3=- G4=C3 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C2 G12=C1 G9=- -> no mejora
combinación G1=C1 G2=C2 G3=- G4=C3 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C1 G9=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C1 G12=C2 G9=- -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=- G12=C2 G9=C1 -> no mejora
combinación G1=C1 G2=C2 G3=- G4=C3 G5=C1 G6=- G7=C2 G8=C3 G10=C3 G11=C1 G12=C2 G9=- -> no mejora
... y 849 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G8: recibe MIC-03 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16 777 216
- Cambios probados al reacomodar: 27
- Repartos probados moviendo giras en la búsqueda: 89
- Repartos completos puntuados en la revisión de combinaciones: 864
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 9 de 12. Con vehículo: 9 de 12.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C3 | MIC-02 |  |
| 3 | C2 | MIC-03 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 5 | C1 | MIC-02 |  |
| 6 | - | - | El chofer C1 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 7 | C2 | MIC-01 |  |
| 8 | C3 | MIC-03 |  |
| 9 | C2 | MIC-03 |  |
| 10 | C3 | MIC-01 |  |
| 11 | - | - | El chofer C1 ya está asignado a la gira 12 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 12 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 5, 12 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 3, 7, 9 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 2, 8, 10 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,32 ms, vehículos 0,37 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 12; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 864 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e5-e"></a>

### E5-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 6 y vehículo a 6 de 12 filas. Revisó todo (284 373 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 12 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 9 10:30 | 14:00 | 2 | 15 |  |
| 2 | sáb 9 13:00 | lun 11 22:00 | 1 | 5 |  |
| 3 | vie 8 10:30 | 16:00 | 7 | 7 |  |
| 4 | vie 8 10:30 | 16:00 | 3 | 11 |  |
| 5 | lun 11 09:00 | 12:30 | 4 | 11 |  |
| 6 | dom 10 06:00 | 11:30 | 4 | 1 |  |
| 7 | dom 10 10:00 | 13:00 | 1 | 7 |  |
| 8 | jue 7 08:00 | vie 8 11:00 | 7 | 2 | Servicios Generales |
| 9 | dom 10 11:30 | 16:30 | 3 | 14 |  |
| 10 | lun 11 06:00 | 13:00 | 4 | 1 |  |
| 11 | sáb 9 08:30 | 14:00 | 6 | 14 |  |
| 12 | lun 11 06:30 | mar 12 12:30 | 1 | 1 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 3 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 24; cambios aceptados: 1 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 82 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 294 498; combinaciones completas puntuadas: 284 373; ramas descartadas porque dejarían giras sin atender: 643 |
| 8. Último rescate de prioridad 1 | rescates probados: 3; asignaciones hechas: 3 |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=- |
| 5. Primer reparto | G1=-  G2=-  G3=C3  G4=C1  G5=C2  G6=-  G7=-  G8=C2  G9=-  G10=C3  G11=-  G12=C1 |
| 6. Después de reacomodar | G1=-  G2=-  G3=C2  G4=C1  G5=C2  G6=-  G7=-  G8=C3  G9=-  G10=C3  G11=-  G12=C1 |
| 7. Después de la búsqueda | G1=-  G2=-  G3=C2  G4=C1  G5=C2  G6=-  G7=-  G8=C3  G9=-  G10=C3  G11=-  G12=C1 |
| 8. Resultado | G1=-  G2=-  G3=C2  G4=C1  G5=C2  G6=-  G7=-  G8=C3  G9=-  G10=C3  G11=-  G12=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 0): C1 lleva 0 h, le sirven [G12] > C2 lleva 0 h, le sirven [G12] > C3 lleva 0 h, le sirven [G12]
pone G12 a C1
turnos (prioridad interna 1): C2 lleva 0 h, le sirven [G8] > C3 lleva 0 h, le sirven [G8] > C1 lleva 4 h, le sirven [G8]
pone G8 a C2
turnos (prioridad interna 7): C3 lleva 0 h, le sirven [G10] > C2 lleva 4 h, le sirven [G10]
pone G10 a C3
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: se le cruza con otra gira] -> queda sin chofer
G7: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 62,5 h, acumulado 4 h) > C3 (día libre, extras 0 h, descanso 62 h, acumulado 1,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
G9: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G6: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 70 h, acumulado 4 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G5 a C2
G11: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G3: en orden de preferencia [C3 (día libre, extras 0 h, descanso 62 h, acumulado 1,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G3 a C3
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C3 a C1, G4 de C1 a C3
ACEPTA G3 de C3 a C2, G8 de C2 a C3
rechaza G12 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G10 de C3 a C2, G5 de C2 a C3   (x2)
rechaza G10 de C3 a C1, G12 de C1 a C3   (x2)
rechaza G3 de C2 a C1, G4 de C1 a C2
rechaza G4 de C1 a C3, G8 de C3 a C1   (x2)
rechaza G3 de C2 a C3, G8 de C3 a C2
G2: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer
G7: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G1: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G9: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
... y 26 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 284455, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C1 G6=- G7=- G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C2 G6=- G7=- G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C3 G6=- G7=- G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C1 G6=- G7=- G9=- G10=C3 G12=- G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=- G11=- G1=- G2=C1 G6=- G7=- G9=- G10=C3 G12=- G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C2 G6=- G7=- G9=- G10=C3 G12=C1 G5=- -> no válido
prueba G8=C3 G3=- G4=C1 G11=- G1=- G2=C2 G6=- G7=- G9=- G10=C3 G12=C1 G5=- -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=C3 G6=- G7=- G9=- G10=- G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=- G6=- G7=C1 G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=- G6=- G7=C2 G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=- G6=- G7=C3 G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=C2 G4=- G11=- G1=- G2=- G6=- G7=C1 G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=- G4=C1 G11=- G1=- G2=- G6=- G7=C2 G9=- G10=C3 G12=C1 G5=C2 -> no válido
prueba G8=C3 G3=- G4=C1 G11=- G1=- G2=- G6=- G7=C2 G9=- G10=C3 G12=C1 G5=- -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=- G6=- G7=C2 G9=- G10=C3 G12=C1 G5=- -> no válido
prueba G8=C3 G3=C2 G4=C1 G11=- G1=- G2=- G6=- G7=C3 G9=- G10=- G12=C1 G5=C2 -> no válido
... y 60 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 12 (límite para revisar todo: 16)
combinación G8=C3 G3=C2 G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=- G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=- G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=C3 -> no válida
combinación G8=C3 G3=- G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=C3 -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=C3 -> no válida
combinación G8=C3 G3=- G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=C3 -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=- -> no válida
combinación G8=C3 G3=- G4=C1 G11=C3 G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=- -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=- -> no válida
combinación G8=C3 G3=- G4=C1 G11=- G1=C1 G2=C2 G6=C3 G7=C1 G9=C3 G10=- G12=C1 G5=- -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=C3 G1=C1 G2=C2 G6=- G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=- G4=C1 G11=C3 G1=C1 G2=C2 G6=- G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
combinación G8=C3 G3=C2 G4=C1 G11=- G1=C1 G2=C2 G6=- G7=C1 G9=C3 G10=C3 G12=C1 G5=- -> no válida
... y 284 358 líneas más del mismo tipo
```

</details>

<details><summary>8. Último rescate de prioridad 1: detalle</summary>

```text
prueba rescatar G7 con C3
pone G7 a C3
quita G7 a C3
prueba rescatar G7 con C1
pone G7 a C1
quita G7 a C1
prueba rescatar G7 con C2
pone G7 a C2
quita G7 a C2
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G12: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 16 777 216
- Cambios probados al reacomodar: 24
- Repartos probados moviendo giras en la búsqueda: 82
- Repartos completos puntuados en la revisión de combinaciones: 284 373
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 6 de 12. Con vehículo: 6 de 12.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+1 motivos) |
| 2 | - | - | El chofer C1 ya está asignado a la gira 12 (del 11/05/2026 06:30 al 12/05/2026 12:30), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 5 (del 11/05/2026 09:00 al 11/05/2026 12:30), que se cruza con las fechas de esta gira. (+1 motivos) |
| 3 | C2 | MIC-03 |  |
| 4 | C1 | MIC-02 |  |
| 5 | C2 | MIC-03 |  |
| 6 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+1 motivos) |
| 7 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+1 motivos) |
| 8 | C3 | MIC-01 |  |
| 9 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+1 motivos) |
| 10 | C3 | MIC-02 |  |
| 11 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+1 motivos) |
| 12 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 4, 12 | 0 | 4 h | 0 h | 0 | 62,5 h |
| C2 | 3, 5 | 0 | 0 h | 0 h | 0 | 65 h |
| C3 | 8, 10 | 0 | 5,5 h | 0 h | 0 | 67 h |

**Comprobaciones independientes**

- Tiempo: choferes 124,69 ms, vehículos 0,42 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 12; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 36 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 6: 14 giras y 4 choferes

14 giras y 4 choferes. Aparece el primer corte: los casos A a D se completan (hasta 414 720 repartos), pero el mes mezclado gasta los 500 000 y deja de garantizarlo.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E6-A](#e6-a) | Horarios iguales | 4 | 14 | 14 / 14 de 14 | Sí | 165 888 | 147 | 151 ms | Óptimo comprobado |
| [E6-B](#e6-b) | Horarios y prioridades variados | 4 | 14 | 14 / 14 de 14 | Sí | 331 776 | 295 | 413 ms | Óptimo comprobado |
| [E6-C](#e6-c) | Restricciones de vehículo | 4 | 14 | 14 / 14 de 14 | Sí | 414 720 | 243 | 640 ms | Óptimo comprobado |
| [E6-D](#e6-d) | Faltan choferes | 4 | 14 | 12 / 12 de 14 | Sí | 13 824 | 132 | 35 ms | Óptimo comprobado |
| [E6-E](#e6-e) | Mes mezclado | 4 | 14 | 8 / 8 de 14 | No (tope de esfuerzo) | 499 905 | 96 | 279 ms | No se halló mejor |

<a id="e6-a"></a>

### E6-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 14 y vehículo a 14 de 14 filas. Revisó todo (165 888 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 4 choferes, 14 giras, 5 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 7 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 8 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 9 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 10 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 11 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 12 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 13 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 14 | jue 7 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 14 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 42 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 147 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 165 888; ramas descartadas porque rompen una regla: 115 396; ramas descartadas porque dejarían giras sin atender: 93 761 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C4  G5=C1  G6=C2  G7=C3  G8=C4  G9=C1  G10=C2  G11=C3  G12=C4  G13=C1  G14=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C4  G5=C1  G6=C2  G7=C3  G8=C4  G9=C1  G10=C2  G11=C3  G12=C4  G13=C1  G14=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C4  G5=C1  G6=C2  G7=C3  G8=C4  G9=C1  G10=C2  G11=C3  G12=C4  G13=C1  G14=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C4  G5=C1  G6=C2  G7=C3  G8=C4  G9=C1  G10=C2  G11=C3  G12=C4  G13=C1  G14=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C4 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
pone G4 a C4
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...] > C2 lleva 0,5 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...] > C3 lleva 0,5 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...] > C4 lleva 0,5 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...]
pone G5 a C1
pone G6 a C2
pone G7 a C3
pone G8 a C4
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G9,G10,G11,G12,G13,G14] > C2 lleva 1 h, le sirven [G9,G10,G11,G12,G13,G14] > C3 lleva 1 h, le sirven [G9,G10,G11,G12,G13,G14] > C4 lleva 1 h, le sirven [G9,G10,G11,G12,G13,G14]
pone G9 a C1
pone G10 a C2
pone G11 a C3
pone G12 a C4
turnos (prioridad interna 3): C1 lleva 1,5 h, le sirven [G13,G14] > C2 lleva 1,5 h, le sirven [G13,G14] > C3 lleva 1,5 h, le sirven [G13,G14] > C4 lleva 1,5 h, le sirven [G13,G14]
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G1 de C1 a C4, G4 de C4 a C1   (x2)
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G2 de C2 a C4, G4 de C4 a C2   (x2)
rechaza G3 de C3 a C4, G4 de C4 a C3   (x2)
rechaza G5 de C1 a C2, G6 de C2 a C1   (x2)
rechaza G5 de C1 a C3, G7 de C3 a C1
rechaza G5 de C1 a C4, G8 de C4 a C1
... y 26 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 166035, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G5 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G9 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G13 de C1 a C3 -> no mejora
prueba G5 de C1 a nadie -> no mejora
prueba G5 de C1 a nadie, G9 de C1 a nadie -> no mejora
prueba G5 de C1 a nadie, G13 de C1 a C3 -> no mejora
prueba G9 de C1 a nadie -> no mejora
prueba G9 de C1 a nadie, G13 de C1 a C3 -> no mejora
prueba G13 de C1 a C3 -> no mejora
prueba G2 de C2 a nadie -> no mejora
prueba G2 de C2 a nadie, G6 de C2 a nadie -> no mejora
prueba G2 de C2 a nadie, G10 de C2 a nadie -> no mejora
prueba G2 de C2 a nadie, G14 de C2 a C3 -> no mejora
prueba G6 de C2 a nadie -> no mejora
prueba G6 de C2 a nadie, G10 de C2 a nadie -> no mejora
... y 131 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 14 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C1 G14=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C1 G14=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C1 G14=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C2 G14=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C2 G14=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C3 G14=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C3 G14=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C4 G14=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C4 G14=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C4 G9=C1 G13=C4 G14=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C1 G9=C4 G13=C1 G14=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C1 G9=C4 G13=C1 G14=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C1 G6=C2 G7=C3 G8=C4 G10=C2 G11=C3 G12=C1 G9=C4 G13=C1 G14=C4 -> no mejora
... y 165 873 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-04 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-03 (intentos: 1)
   G8: recibe MIC-04 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G11: recibe MIC-03 (intentos: 1)
   G12: recibe MIC-04 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 6 103 515 625
- Cambios probados al reacomodar: 42
- Repartos probados moviendo giras en la búsqueda: 147
- Repartos completos puntuados en la revisión de combinaciones: 165 888
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 14 de 14. Con vehículo: 14 de 14.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C4 | MIC-04 |  |
| 5 | C1 | MIC-01 |  |
| 6 | C2 | MIC-02 |  |
| 7 | C3 | MIC-03 |  |
| 8 | C4 | MIC-04 |  |
| 9 | C1 | MIC-01 |  |
| 10 | C2 | MIC-02 |  |
| 11 | C3 | MIC-03 |  |
| 12 | C4 | MIC-04 |  |
| 13 | C1 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 5, 9, 13 | 0 | 2 h | 0 h | 0 | 19 h |
| C2 | 2, 6, 10, 14 | 0 | 2 h | 0 h | 0 | 19 h |
| C3 | 3, 7, 11 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C4 | 4, 8, 12 | 0 | 1,5 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 150,73 ms, vehículos 0,52 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 14; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 165 888 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e6-b"></a>

### E6-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 14 y vehículo a 14 de 14 filas. Revisó todo (331 776 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 4 choferes, 14 giras, 5 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:30 | 15:00 | 3 | 3 |  |
| 2 | lun 4 10:00 | 18:30 | 4 | 3 |  |
| 3 | lun 4 11:00 | 20:00 | 3 | 3 |  |
| 4 | lun 4 11:00 | 16:30 | 2 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 6 | mar 5 08:30 | 15:30 | 2 | 3 |  |
| 7 | mar 5 10:30 | 17:00 | 4 | 3 |  |
| 8 | mar 5 11:30 | 16:30 | 3 | 3 |  |
| 9 | mié 6 09:00 | 12:30 | 2 | 3 |  |
| 10 | mié 6 09:30 | 14:00 | 2 | 3 |  |
| 11 | mié 6 12:00 | 19:30 | 4 | 3 |  |
| 12 | mié 6 07:30 | 14:30 | 3 | 3 |  |
| 13 | jue 7 05:00 | 11:00 | 4 | 3 |  |
| 14 | jue 7 05:00 | 10:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 6 |
| 5. Repartir lo que queda | asignaciones hechas: 8 |
| 6. Reacomodar | cambios probados: 117; cambios aceptados: 9 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 4 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 294 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 331 776; ramas descartadas porque rompen una regla: 1 126 016; ramas descartadas porque dejarían giras sin atender: 485 930; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=- |
| 5. Primer reparto | G1=C4  G2=C3  G3=C2  G4=C1  G5=C2  G6=C1  G7=C4  G8=C3  G9=C3  G10=C4  G11=C1  G12=C2  G13=C2  G14=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C3  G4=C4  G5=C2  G6=C4  G7=C1  G8=C3  G9=C4  G10=C1  G11=C3  G12=C2  G13=C4  G14=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C3  G3=C1  G4=C4  G5=C2  G6=C4  G7=C3  G8=C1  G9=C4  G10=C1  G11=C3  G12=C2  G13=C4  G14=C1 |
| 8. Resultado | G1=C2  G2=C3  G3=C1  G4=C4  G5=C2  G6=C4  G7=C3  G8=C1  G9=C4  G10=C1  G11=C3  G12=C2  G13=C4  G14=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G14] > C2 lleva 0 h, le sirven [G14] > C3 lleva 0 h, le sirven [G14] > C4 lleva 0 h, le sirven [G14]
pone G14 a C1
turnos (prioridad interna 5): C2 lleva 0 h, le sirven [G3] > C3 lleva 0 h, le sirven [G3] > C4 lleva 0 h, le sirven [G3] > C1 lleva 2,5 h, le sirven [G3]
pone G3 a C2
turnos (prioridad interna 7): C3 lleva 0 h, le sirven [G2,G7,G11,G13] > C4 lleva 0 h, le sirven [G2,G7,G11,G13] > C1 lleva 2,5 h, le sirven [G2,G7,G11] > C2 lleva 3,5 h, le sirven [G7,G11,G13]
pone G2 a C3
pone G7 a C4
pone G11 a C1
pone G13 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 43,5 h, acumulado 5,5 h) > C4 (día libre, extras 0 h, descanso 18 h, acumulado 0,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G4 a C1
G6: en orden de preferencia [C1 (día libre, extras 0 h, descanso 16 h, acumulado 5,5 h) > C3 (día libre, extras 0 h, descanso 14 h, acumulado 2 h) > C2 (día libre, extras 0 h, descanso 12,5 h, acumulado 6 h)] | descartados [C4: se le cruza con otra gira] -> elige C1
pone G6 a C1
G9: en orden de preferencia [C3 (día libre, extras 0 h, descanso 38,5 h, acumulado 2 h) > C2 (día libre, extras 0 h, descanso 16,5 h, acumulado 6 h) > C4 (día libre, extras 0 h, descanso 16 h, acumulado 0,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C3
pone G9 a C3
G10: en orden de preferencia [C4 (día libre, extras 0 h, descanso 16,5 h, acumulado 0,5 h) > C2 (día libre, extras 0 h, descanso 15 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C4
pone G10 a C4
G1: en orden de preferencia [C4 (día libre, extras 0 h, descanso 19,5 h, acumulado 0,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C4
pone G1 a C4
G8: en orden de preferencia [C3 (día libre, extras 0 h, descanso 16,5 h, acumulado 2 h) > C2 (día libre, extras 0 h, descanso 15,5 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C3
pone G8 a C3
G12: en orden de preferencia [C2 (día libre, extras 0 h, descanso 14,5 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C2
pone G12 a C2
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 12 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C2
pone G5 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de C3 a C1, G4 de C1 a C3
ACEPTA G2 de C3 a C2, G3 de C2 a C3
rechaza G5 de C2 a C1, G6 de C1 a C2
rechaza G5 de C2 a C3, G8 de C3 a C2
ACEPTA G5 de C2 a C4, G7 de C4 a C2
ACEPTA G6 de C1 a C2, G7 de C2 a C1
rechaza G11 de C1 a C2, G12 de C2 a C1
ACEPTA G11 de C1 a C3, G9 de C3 a C1
ACEPTA G13 de C2 a C4
rechaza G1 de C4 a C1, G4 de C1 a C4
rechaza G1 de C4 a C2, G2 de C2 a C4
rechaza G1 de C4 a C3, G3 de C3 a C4   (x2)
rechaza G3 de C3 a C1, G4 de C1 a C3
rechaza G2 de C2 a C3, G3 de C3 a C2
rechaza G7 de C1 a C3, G8 de C3 a C1
... y 101 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 166036, mejoras 1, revisó todo: sí, llegó al tope: no
quita G7 a C1
quita G2 a C1
quita G8 a C3
quita G3 a C3
pone G7 a C3
pone G2 a C3
pone G8 a C1
pone G3 a C1
fin de la vuelta: repartos puntuados 166035, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G14 de C1 a C2 -> no mejora
prueba G14 de C1 a C2, G2 de C1 a nadie -> no mejora
prueba G14 de C1 a C2, G7 de C1 a nadie -> no mejora
prueba G14 de C1 a C2, G10 de C1 a nadie -> no mejora
prueba G2 de C1 a nadie -> no mejora
prueba G2 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G2 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G10 de C1 a nadie -> no mejora
prueba G1 de C2 a nadie -> no mejora
prueba G1 de C2 a nadie, G5 de C2 a nadie -> no mejora
prueba G1 de C2 a nadie, G12 de C2 a nadie -> no mejora
prueba G5 de C2 a nadie -> no mejora
prueba G5 de C2 a nadie, G12 de C2 a nadie -> no mejora
prueba G12 de C2 a nadie -> no mejora
... y 278 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 14 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C4 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C2 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C3 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C4 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C2 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C2 G9=C4 G10=C1 G11=C3 G13=C3 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C4 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C2 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C1 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C3 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C4 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C2 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C1 G6=C4 G7=C2 G8=C3 G12=C3 G9=C4 G10=C1 G11=C2 G13=C3 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C3 G8=C1 G12=C2 G9=C4 G10=C1 G11=C3 G13=C4 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C3 G8=C1 G12=C2 G9=C4 G10=C1 G11=C3 G13=C2 G14=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=C4 G5=C2 G6=C4 G7=C3 G8=C1 G12=C2 G9=C4 G10=C1 G11=C3 G13=C3 G14=C1 -> no mejora
... y 331 763 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G4: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
   G2: recibe MIC-04 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-04 (intentos: 1)
   G11: recibe MIC-04 (intentos: 1)
   G13: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 6 103 515 625
- Cambios probados al reacomodar: 117
- Repartos probados moviendo giras en la búsqueda: 295
- Repartos completos puntuados en la revisión de combinaciones: 331 776
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 14 de 14. Con vehículo: 14 de 14.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-02 |  |
| 2 | C3 | MIC-04 |  |
| 3 | C1 | MIC-03 |  |
| 4 | C4 | MIC-01 |  |
| 5 | C2 | MIC-03 |  |
| 6 | C4 | MIC-01 |  |
| 7 | C3 | MIC-04 |  |
| 8 | C1 | MIC-02 |  |
| 9 | C4 | MIC-01 |  |
| 10 | C1 | MIC-02 |  |
| 11 | C3 | MIC-04 |  |
| 12 | C2 | MIC-03 |  |
| 13 | C4 | MIC-02 |  |
| 14 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 8, 10, 14 | 0 | 6 h | 0 h | 0 | 15 h |
| C2 | 1, 5, 12 | 0 | 0 h | 0 h | 0 | 17 h |
| C3 | 2, 7, 11 | 0 | 5,5 h | 0 h | 0 | 16 h |
| C4 | 4, 6, 9, 13 | 0 | 2,5 h | 0 h | 0 | 16 h |

**Comprobaciones independientes**

- Tiempo: choferes 413,07 ms, vehículos 0,62 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 14; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 165 888 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e6-c"></a>

### E6-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 14 y vehículo a 14 de 14 filas. Revisó todo (414 720 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 4 choferes, 14 giras, 5 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |
| C4 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15), SED-05 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 12:00 | 15:30 | 2 | 3 |  |
| 2 | lun 4 11:00 | 14:00 | 3 | 3 | ya trae SED-03 |
| 3 | lun 4 06:30 | 12:00 | 2 | 3 | ya trae MIC-01 |
| 4 | lun 4 09:30 | 17:30 | 2 | 3 |  |
| 5 | mar 5 12:30 | 17:30 | 4 | 3 | ya trae SED-02 |
| 6 | mar 5 05:00 | 09:00 | 2 | 3 |  |
| 7 | mar 5 09:30 | 13:30 | 4 | 3 |  |
| 8 | mar 5 10:30 | 16:00 | 2 | 3 | ya trae SED-05 |
| 9 | mié 6 07:00 | 16:00 | 2 | 3 |  |
| 10 | mié 6 11:30 | 19:30 | 3 | 3 |  |
| 11 | mié 6 10:30 | 14:00 | 2 | 3 |  |
| 12 | mié 6 12:00 | 18:30 | 4 | 3 |  |
| 13 | jue 7 09:00 | 14:30 | 2 | 3 | ya trae SED-05 |
| 14 | jue 7 13:00 | 17:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 8 |
| 5. Repartir lo que queda | asignaciones hechas: 6 |
| 6. Reacomodar | cambios probados: 79; cambios aceptados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 4 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 242 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 414 720; ramas descartadas porque rompen una regla: 2 075 344; ramas descartadas porque dejarían giras sin atender: 951 030; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=- |
| 5. Primer reparto | G1=C3  G2=C4  G3=C1  G4=C2  G5=C2  G6=C4  G7=C3  G8=C1  G9=C3  G10=C1  G11=C2  G12=C4  G13=C2  G14=C3 |
| 6. Después de reacomodar | G1=C1  G2=C4  G3=C3  G4=C2  G5=C2  G6=C3  G7=C4  G8=C1  G9=C3  G10=C4  G11=C2  G12=C1  G13=C2  G14=C3 |
| 7. Después de la búsqueda | G1=C1  G2=C4  G3=C3  G4=C2  G5=C2  G6=C3  G7=C4  G8=C1  G9=C3  G10=C1  G11=C4  G12=C2  G13=C4  G14=C3 |
| 8. Resultado | G1=C1  G2=C4  G3=C3  G4=C2  G5=C2  G6=C3  G7=C4  G8=C1  G9=C3  G10=C1  G11=C4  G12=C2  G13=C4  G14=C3 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G4,G6,G9,G14] > C4 lleva 0 h, le sirven [G4,G6,G9,G14] > C1 lleva 0 h, le sirven [G3,G4,G6,G9,G14] > C3 lleva 0 h, le sirven [G3,G4,G6,G9,G14]
pone G4 a C2
pone G6 a C4
pone G3 a C1
pone G9 a C3
turnos (prioridad interna 3): C3 lleva 0,5 h, le sirven [G14] > C1 lleva 1 h, le sirven [G14] > C2 lleva 1 h, le sirven [G14] > C4 lleva 2,5 h, le sirven [G14]
pone G14 a C3
turnos (prioridad interna 5): C1 lleva 1 h, le sirven [G10] > C2 lleva 1 h, le sirven [G10] > C4 lleva 2,5 h, le sirven [G10]
pone G10 a C1
turnos (prioridad interna 7): C2 lleva 1 h, le sirven [G5,G12] > C4 lleva 2,5 h, le sirven [G5,G12] > C1 lleva 4 h, le sirven [G5]
pone G5 a C2
pone G12 a C4
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G1: en orden de preferencia [C3 (día libre, extras 0 h, descanso 39,5 h, acumulado 1 h) > C4 (día libre, extras 0 h, descanso 13,5 h, acumulado 4,5 h) > C1 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 4 h)] | descartados [C2: se le cruza con otra gira] -> elige C3
pone G1 a C3
G8: en orden de preferencia [C1 (día libre, extras 0 h, descanso 19,5 h, acumulado 4 h) > C4 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 4,5 h)] | descartados [C2: se le cruza con otra gira; C3: no puede manejar ese vehículo] -> elige C1
pone G8 a C1
G11: en orden de preferencia [C2 (día libre, extras 0 h, descanso 17 h, acumulado 2 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C2
pone G11 a C2
G13: en orden de preferencia [C2 (día libre, extras 0 h, descanso 19 h, acumulado 2 h) > C4 (día libre, extras 0 h, descanso 14,5 h, acumulado 4,5 h) > C1 (día libre, extras 0 h, descanso 13,5 h, acumulado 4 h)] | descartados [C3: no puede manejar ese vehículo] -> elige C2
pone G13 a C2
G2: en orden de preferencia [C4 (día libre, extras 0 h, descanso 15 h, acumulado 4,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: no puede manejar ese vehículo] -> elige C4
pone G2 a C4
G7: en orden de preferencia [C3 (día libre, extras 0 h, descanso 17,5 h, acumulado 1 h) > C4 (ya trabaja ese día, extras 0 h, descanso 0,5 h, acumulado 4,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G7 a C3
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G5 de C2 a C4
rechaza G5 de C2 a C1, G8 de C1 a C2
rechaza G5 de C2 a C4, G6 de C4 a C2
rechaza G7 de C3 a C4
ACEPTA G6 de C4 a C3, G7 de C3 a C4
ACEPTA G10 de C1 a C4, G12 de C4 a C1
rechaza G2 de C4 a C2, G4 de C2 a C4   (x2)
rechaza G10 de C4 a C1, G12 de C1 a C4
rechaza G10 de C4 a C2, G11 de C2 a C4
rechaza G10 de C4 a C3, G9 de C3 a C4
rechaza G1 de C3 a C1
ACEPTA G1 de C3 a C1, G3 de C1 a C3
rechaza G3 de C3 a C1
rechaza G1 de C1 a C3, G3 de C3 a C1
rechaza G1 de C1 a C2, G4 de C2 a C1
... y 63 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 207482, mejoras 1, revisó todo: sí, llegó al tope: no
quita G12 a C1
quita G11 a C2
quita G13 a C2
quita G10 a C4
pone G12 a C2
pone G11 a C4
pone G13 a C4
pone G10 a C1
fin de la vuelta: repartos puntuados 207481, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G12 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G1 de C1 a C3 -> no mejora
prueba G12 de C1 a nadie, G8 de C1 a nadie -> no mejora
prueba G1 de C1 a C3 -> no mejora
prueba G1 de C1 a C3, G8 de C1 a nadie -> no mejora
prueba G8 de C1 a nadie -> no mejora
prueba G4 de C2 a nadie -> no mejora
prueba G4 de C2 a nadie, G5 de C2 a nadie -> no mejora
prueba G4 de C2 a nadie, G11 de C2 a nadie -> no mejora
prueba G4 de C2 a nadie, G13 de C2 a C1 -> no mejora
prueba G5 de C2 a nadie -> no mejora
prueba G5 de C2 a nadie, G11 de C2 a nadie -> no mejora
prueba G5 de C2 a nadie, G13 de C2 a C1 -> no mejora
prueba G11 de C2 a nadie -> no mejora
prueba G11 de C2 a nadie, G13 de C2 a C1 -> no mejora
prueba G13 de C2 a C1 -> no mejora
... y 226 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 14 (límite para revisar todo: 16)
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C4 G8=C1 G5=C2 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C2 G8=C1 G5=C4 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C2 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C4 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C4 G8=C1 G5=C2 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C2 G8=C1 G5=C4 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C2 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C4 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C3 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C4 G8=C1 G5=C2 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C2 G8=C1 G5=C4 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C2 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C4 G9=C3 G11=C2 G10=C4 G12=C1 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C4 G8=C1 G5=C2 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C2 G8=C1 G5=C4 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C1 -> no mejora
combinación G3=C3 G4=C2 G2=C4 G1=C1 G6=C3 G7=C3 G8=C1 G5=C2 G9=C3 G11=C2 G10=C1 G12=C4 G13=C2 G14=C1 -> no mejora
... y 414 707 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe SED-02 (intentos: 1)
   G4: recibe SED-05 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G11: recibe SED-02 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G10: recibe SED-03 (intentos: 1)
   G7: recibe SED-03 (intentos: 1)
   G12: recibe SED-05 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 6 103 515 625
- Cambios probados al reacomodar: 79
- Repartos probados moviendo giras en la búsqueda: 243
- Repartos completos puntuados en la revisión de combinaciones: 414 720
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 14 de 14. Con vehículo: 14 de 14.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | SED-02 |  |
| 2 | C4 | SED-03 |  |
| 3 | C3 | MIC-01 |  |
| 4 | C2 | SED-05 |  |
| 5 | C2 | SED-02 |  |
| 6 | C3 | MIC-01 |  |
| 7 | C4 | SED-03 |  |
| 8 | C1 | SED-05 |  |
| 9 | C3 | MIC-01 |  |
| 10 | C1 | SED-03 |  |
| 11 | C4 | SED-02 |  |
| 12 | C2 | SED-05 |  |
| 13 | C4 | SED-05 |  |
| 14 | C3 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 8, 10 | 0 | 3 h | 0 h | 0 | 19 h |
| C2 | 4, 5, 12 | 0 | 4 h | 0 h | 0 | 18,5 h |
| C3 | 3, 6, 9, 14 | 0 | 4,5 h | 0 h | 0 | 17 h |
| C4 | 2, 7, 11, 13 | 0 | 0 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 639,61 ms, vehículos 0,42 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 14; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 207 360 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e6-d"></a>

### E6-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 14 filas. Revisó todo (13 824 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 4 choferes, 14 giras, 5 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 3 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 4 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 5 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 6 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 7 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 8 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 9 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 10 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 11 | mié 6 08:00 | 12:00 | 1 | 10 |  |
| 12 | mié 6 08:00 | 12:00 | 1 | 10 |  |
| 13 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 14 | mié 6 08:00 | 12:00 | 2 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 0 | 0 |
| 2. Prioridad 1 con 5 o más | 5 | 5 |
| 3. Prioridad 2 | 4 | 4 |
| 4. Prioridad 3 | 3 | 3 |
| 5. Prioridad 4 | 2 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 12 |
| 6. Reacomodar | cambios probados: 44 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 132 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 239 236; combinaciones completas puntuadas: 13 824; ramas descartadas porque dejarían giras sin atender: 47 489 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=- |
| 5. Primer reparto | G1=C4  G2=C1  G3=-  G4=C3  G5=C2  G6=C1  G7=C2  G8=-  G9=C4  G10=C3  G11=C4  G12=C1  G13=C2  G14=C3 |
| 6. Después de reacomodar | G1=C4  G2=C1  G3=-  G4=C3  G5=C2  G6=C1  G7=C2  G8=-  G9=C4  G10=C3  G11=C4  G12=C1  G13=C2  G14=C3 |
| 7. Después de la búsqueda | G1=C4  G2=C1  G3=-  G4=C3  G5=C2  G6=C1  G7=C2  G8=-  G9=C4  G10=C3  G11=C4  G12=C1  G13=C2  G14=C3 |
| 8. Resultado | G1=C4  G2=C1  G3=-  G4=C3  G5=C2  G6=C1  G7=C2  G8=-  G9=C4  G10=C3  G11=C4  G12=C1  G13=C2  G14=C3 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G5 a C2
G10: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C3
pone G10 a C3
G11: en orden de preferencia [C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C4
pone G11 a C4
G12: en orden de preferencia [C1 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C4: se le cruza con otra gira] -> elige C1
pone G12 a C1
G6: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C4 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C3: se le cruza con otra gira] -> elige C1
pone G6 a C1
G7: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C4 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G7 a C2
G13: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C2
pone G13 a C2
... y 12 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C4 a nadie, G3 de nadie a C4
rechaza G1 de C4 a C1, G2 de C1 a C4
rechaza G1 de C4 a C2, G5 de C2 a C4
rechaza G1 de C4 a C3, G4 de C3 a C4   (x2)
rechaza G3 de nadie a C3, G4 de C3 a nadie
rechaza G2 de C1 a C3, G4 de C3 a C1
rechaza G4 de C3 a C2, G5 de C2 a C3
rechaza G8 de nadie a C4, G9 de C4 a nadie
rechaza G6 de C1 a C4, G9 de C4 a C1   (x2)
rechaza G7 de C2 a C4, G9 de C4 a C2
rechaza G10 de C3 a C4, G9 de C4 a C3
rechaza G6 de C1 a nadie, G8 de nadie a C1
rechaza G6 de C1 a C2, G7 de C2 a C1
rechaza G10 de C3 a C1, G6 de C1 a C3
... y 32 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 13956, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G3 de nadie a C1 -> no válido
prueba G3 de nadie a C2 -> no válido
prueba G3 de nadie a C3 -> no válido
prueba G3 de nadie a C4 -> no válido
prueba G2 de C1 a nadie, G3 de nadie a C1 -> no mejora
prueba G5 de C2 a nadie, G3 de nadie a C2 -> no mejora
prueba G4 de C3 a nadie, G3 de nadie a C3 -> no mejora
prueba G1 de C4 a nadie, G3 de nadie a C4 -> no mejora
prueba G8 de nadie a C1 -> no válido
prueba G8 de nadie a C2 -> no válido
prueba G8 de nadie a C3 -> no válido
prueba G8 de nadie a C4 -> no válido
prueba G6 de C1 a nadie, G8 de nadie a C1 -> no mejora
prueba G7 de C2 a nadie, G8 de nadie a C2 -> no mejora
prueba G10 de C3 a nadie, G8 de nadie a C3 -> no mejora
prueba G9 de C4 a nadie, G8 de nadie a C4 -> no mejora
... y 114 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 14 (límite para revisar todo: 16)
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C1 G7=C2 G8=- G9=C4 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C1 G7=C2 G8=- G9=C4 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C1 G7=C2 G8=- G9=C4 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C1 G7=C2 G8=- G9=C4 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C1 G7=C4 G8=- G9=C2 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C1 G7=C4 G8=- G9=C2 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C1 G7=C4 G8=- G9=C2 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C1 G7=C4 G8=- G9=C2 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C2 G7=C1 G8=- G9=C4 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C2 G7=C1 G8=- G9=C4 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C2 G7=C1 G8=- G9=C4 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C2 G7=C1 G8=- G9=C4 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C2 G7=C4 G8=- G9=C1 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C3 G2=C1 G3=- G4=C4 G5=C2 G10=C3 G6=C2 G7=C4 G8=- G9=C1 G11=C4 G12=C1 G13=C2 G14=C3 -> no mejora
combinación G1=C4 G2=C1 G3=- G4=C3 G5=C2 G10=C3 G6=C2 G7=C4 G8=- G9=C1 G11=C4 G12=C1 G13=C3 G14=C2 -> no mejora
... y 13 809 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-03 (intentos: 1)
   G13: recibe MIC-03 (intentos: 1)
   G14: recibe MIC-04 (intentos: 1)
   G1: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-04 (intentos: 1)
   G9: recibe MIC-04 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 6 103 515 625
- Cambios probados al reacomodar: 44
- Repartos probados moviendo giras en la búsqueda: 132
- Repartos completos puntuados en la revisión de combinaciones: 13 824
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 12 de 14. Con vehículo: 12 de 14.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C4 | MIC-03 |  |
| 2 | C1 | MIC-01 |  |
| 3 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 5 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+2 motivos) |
| 4 | C3 | MIC-04 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C1 | MIC-02 |  |
| 7 | C2 | MIC-03 |  |
| 8 | - | - | El chofer C1 ya está asignado a la gira 6 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+2 motivos) |
| 9 | C4 | MIC-04 |  |
| 10 | C3 | MIC-01 |  |
| 11 | C4 | MIC-01 |  |
| 12 | C1 | MIC-02 |  |
| 13 | C2 | MIC-03 |  |
| 14 | C3 | MIC-04 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 6, 12 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 5, 7, 13 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 4, 10, 14 | 0 | 0 h | 0 h | 0 | 20 h |
| C4 | 1, 9, 11 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 34,63 ms, vehículos 0,54 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 14; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 13 824 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e6-e"></a>

### E6-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 8 y vehículo a 8 de 14 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo. Es el primer caso de los escenarios que no se completa.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 4 choferes, 14 giras, 5 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | jue 7 07:30 | 11:00 | 2 | 12 |  |
| 2 | lun 11 05:00 | 08:00 | 4 | 12 |  |
| 3 | sáb 9 13:00 | 21:00 | 1 | 4 |  |
| 4 | lun 11 12:00 | 19:30 | 3 | 11 |  |
| 5 | jue 7 07:30 | 11:00 | 4 | 2 |  |
| 6 | vie 8 09:00 | sáb 9 14:00 | 3 | 6 |  |
| 7 | jue 7 09:00 | 14:00 | 3 | 5 |  |
| 8 | dom 10 06:00 | 10:30 | 4 | 1 |  |
| 9 | dom 10 11:30 | 18:30 | 4 | 15 |  |
| 10 | jue 7 05:00 | sáb 9 10:00 | 6 | 10 |  |
| 11 | sáb 9 12:30 | 16:00 | 2 | 7 |  |
| 12 | lun 11 09:30 | 15:00 | 2 | 2 |  |
| 13 | sáb 9 09:00 | 16:30 | 1 | 14 |  |
| 14 | vie 8 05:30 | 08:30 | 1 | 10 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 16 |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 37 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 96 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 1 038 666; combinaciones completas puntuadas: 499 905 |
| 8. Último rescate de prioridad 1 | rescates probados: 3; asignaciones hechas: 3 |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C1  G4=C1  G5=C2  G6=-  G7=C4  G8=-  G9=-  G10=-  G11=-  G12=C2  G13=-  G14=C1 |
| 6. Después de reacomodar | G1=C3  G2=C1  G3=C1  G4=C1  G5=C2  G6=-  G7=C4  G8=-  G9=-  G10=-  G11=-  G12=C2  G13=-  G14=C1 |
| 7. Después de la búsqueda | G1=C3  G2=C1  G3=C1  G4=C1  G5=C2  G6=-  G7=C4  G8=-  G9=-  G10=-  G11=-  G12=C2  G13=-  G14=C1 |
| 8. Resultado | G1=C3  G2=C1  G3=C1  G4=C1  G5=C2  G6=-  G7=C4  G8=-  G9=-  G10=-  G11=-  G12=C2  G13=-  G14=C1 |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G3: pueden [C1,C2,C3,C4] -> cubre C1
pone G3 a C1
pone G14 a C1
pone G4 a C1
pone G2 a C1
quita G3 a C1
quita G14 a C1
quita G4 a C1
quita G2 a C1
obligatoria G3: pueden [C2,C3,C4] -> cubre C2
pone G3 a C2
pone G14 a C2
pone G4 a C2
pone G2 a C2
intento de pasar las obligatorias de C1 a otro chofer: se deshace
quita G3 a C1
... y 19 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G13: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G12: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G12 a C2
G1: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 94,5 h, acumulado 0 h) > C1 (día libre, extras 8 h, descanso 18,5 h, acumulado 15,5 h)] -> elige C3
pone G1 a C3
G11: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G7: en orden de preferencia [C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 91,5 h, acumulado 0 h) > C1 (día libre, extras 8 h, descanso 15,5 h, acumulado 15,5 h)] | descartados [C3: se le cruza con otra gira] -> elige C4
pone G7 a C4
G6: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 94,5 h, acumulado 0 h) > C1 (día libre, extras 8 h, descanso 18,5 h, acumulado 15,5 h)] | descartados [C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C2
pone G5 a C2
G8: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G9: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G10: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> queda sin chofer
... y 4 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de C1 a C3
rechaza G2 de C1 a C4
rechaza G2 de C1 a C2
rechaza G2 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G1 de C3 a C1, G2 de C1 a C3
rechaza G2 de C1 a C4, G7 de C4 a C1   (x2)
rechaza G5 de C2 a C1
rechaza G14 de C1 a C2, G5 de C2 a C1
rechaza G1 de C3 a C2, G5 de C2 a C3
rechaza G5 de C2 a C4, G7 de C4 a C2   (x2)
rechaza G7 de C4 a C1
rechaza G14 de C1 a C4, G7 de C4 a C1
rechaza G4 de C1 a C4, G7 de C4 a C1
... y 33 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500001, mejoras 0, revisó todo: no, llegó al tope: sí
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G13 de nadie a C1 -> no válido
prueba G13 de nadie a C2 -> no válido
prueba G13 de nadie a C3 -> no válido
prueba G13 de nadie a C4 -> no válido
prueba G5 de C2 a C1, G13 de nadie a C2 -> no válido
prueba G5 de C2 a C1, G12 de C2 a C3, G13 de nadie a C2 -> no válido
prueba G12 de C2 a C3, G13 de nadie a C2 -> no válido
prueba G1 de C3 a C1, G13 de nadie a C3 -> no válido
prueba G7 de C4 a C1, G13 de nadie a C4 -> no válido
prueba G11 de nadie a C1 -> no válido
prueba G11 de nadie a C2 -> no válido
prueba G11 de nadie a C3 -> no válido
prueba G11 de nadie a C4 -> no válido
prueba G5 de C2 a C1, G11 de nadie a C2 -> no válido
prueba G1 de C3 a C1, G11 de nadie a C3 -> no válido
prueba G7 de C4 a C1, G11 de nadie a C4 -> no válido
... y 74 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 13 (límite para revisar todo: 16)
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C1 G2=C1 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C1 G2=C2 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C1 G2=C3 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C1 G2=C4 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C1 G2=- G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C2 G2=C1 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C2 G2=C2 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C2 G2=C3 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C2 G2=C4 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C2 G2=- G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C3 G2=C1 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C3 G2=C2 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C3 G2=C3 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C3 G2=C4 G12=C2 G4=C1 -> no válida
combinación G10=- G1=C3 G5=C2 G7=C4 G14=C1 G6=C4 G13=C2 G11=C3 G3=C1 G8=C1 G9=C3 G2=- G12=C2 G4=C1 -> no válida
... y 499 890 líneas más del mismo tipo
```

</details>

<details><summary>8. Último rescate de prioridad 1: detalle</summary>

```text
prueba rescatar G13 con C2
pone G13 a C2
quita G13 a C2
prueba rescatar G13 con C3
pone G13 a C3
quita G13 a C3
prueba rescatar G13 con C4
pone G13 a C4
quita G13 a C4
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G3: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 6 103 515 625
- Cambios probados al reacomodar: 37
- Repartos probados moviendo giras en la búsqueda: 96
- Repartos completos puntuados en la revisión de combinaciones: 499 905
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 8 de 14. Con vehículo: 8 de 14.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-01 |  |
| 2 | C1 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C1 | MIC-02 |  |
| 5 | C2 | MIC-03 |  |
| 6 | - | - | El chofer C1 ya está asignado a la gira 3 (del 09/05/2026 13:00 al 09/05/2026 21:00), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4 de 28 horas). (+2 motivos) |
| 7 | C4 | MIC-02 |  |
| 8 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 7.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+2 motivos) |
| 9 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 7.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+2 motivos) |
| 10 | - | - | El chofer C1 ya está asignado a la gira 14 (del 08/05/2026 05:30 al 08/05/2026 08:30), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 5 (del 07/05/2026 07:30 al 07/05/2026 11:00), que se cruza con las fechas de esta gira. (+2 motivos) |
| 11 | - | - | El chofer C1 ya está asignado a la gira 3 (del 09/05/2026 13:00 al 09/05/2026 21:00), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+2 motivos) |
| 12 | C2 | MIC-01 |  |
| 13 | - | - | El chofer C1 ya está asignado a la gira 3 (del 09/05/2026 13:00 al 09/05/2026 21:00), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 0 de 28 horas). (+2 motivos) |
| 14 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 14, 3, 2, 4 | 1 | 7,5 h | 8 h | 1 | 4 h |
| C2 | 5, 12 | 0 | 0 h | 0 h | 0 | 94,5 h |
| C3 | 1 | 0 | 0 h | 0 h | 0 | - |
| C4 | 7 | 0 | 0 h | 0 h | 0 | - |

Avisos del programa:

- Gira 3: Asignada a C1 con sobresueldo al 26.7% (7.5 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 278,86 ms, vehículos 0,37 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Giras que se pueden mover: 13; fijas por regla: 1.
- Fuerza bruta independiente: no terminó en 40 s (0 repartos completos revisados), sin hallar nada mejor hasta ahí.
- Búsqueda independiente al azar durante 15 s (436 767 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

## Escenario 7: 16 giras y 2 choferes

16 giras, el máximo que intenta revisar completo, con solo 2 choferes. Hay pocas combinaciones y las revisa todas en los cinco casos.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E7-A](#e7-a) | Horarios iguales | 2 | 16 | 16 / 16 de 16 | Sí | 256 | 152 | 6,0 ms | Óptimo comprobado |
| [E7-B](#e7-b) | Horarios y prioridades variados | 2 | 16 | 16 / 16 de 16 | Sí | 4 096 | 305 | 27 ms | Óptimo comprobado |
| [E7-C](#e7-c) | Restricciones de vehículo | 2 | 16 | 16 / 16 de 16 | Sí | 1 024 | 305 | 11 ms | Óptimo comprobado |
| [E7-D](#e7-d) | Faltan choferes | 2 | 16 | 11 / 11 de 16 | Sí | 128 | 106 | 3,3 ms | Óptimo comprobado |
| [E7-E](#e7-e) | Mes mezclado | 2 | 16 | 7 / 7 de 16 | Sí | 12 192 | 74 | 13 ms | Óptimo comprobado |

<a id="e7-a"></a>

### E7-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. Revisó todo (256 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 16 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 6 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 7 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 8 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 9 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 10 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 11 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 12 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 13 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 14 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 15 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 16 | mié 13 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 16 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 16 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 152 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 256; ramas descartadas porque rompen una regla: 510; ramas descartadas porque dejarían giras sin atender: 765 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C1  G16=C2 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C1  G16=C2 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C1  G16=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C1  G16=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G3,G4,G5,G6,G7,G8,G9,G10,...] > C2 lleva 0,5 h, le sirven [G3,G4,G5,G6,G7,G8,G9,G10,...]
pone G3 a C1
pone G4 a C2
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...] > C2 lleva 1 h, le sirven [G5,G6,G7,G8,G9,G10,G11,G12,...]
pone G5 a C1
pone G6 a C2
turnos (prioridad interna 3): C1 lleva 1,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C2 lleva 1,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...]
pone G7 a C1
pone G8 a C2
turnos (prioridad interna 3): C1 lleva 2 h, le sirven [G9,G10,G11,G12,G13,G14,G15,G16] > C2 lleva 2 h, le sirven [G9,G10,G11,G12,G13,G14,G15,G16]
pone G9 a C1
pone G10 a C2
turnos (prioridad interna 3): C1 lleva 2,5 h, le sirven [G11,G12,G13,G14,G15,G16] > C2 lleva 2,5 h, le sirven [G11,G12,G13,G14,G15,G16]
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
rechaza G5 de C1 a C2, G6 de C2 a C1   (x2)
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G10 de C2 a C1, G9 de C1 a C2   (x2)
rechaza G11 de C1 a C2, G12 de C2 a C1   (x2)
rechaza G13 de C1 a C2, G14 de C2 a C1   (x2)
rechaza G15 de C1 a C2, G16 de C2 a C1   (x2)
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 408, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G5 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G9 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G11 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G15 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G5 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G9 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G11 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G15 de C1 a nadie -> no mejora
prueba G5 de C1 a nadie -> no mejora
... y 136 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C2 G12=C1 G13=C1 G14=C2 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C2 G12=C1 G13=C1 G14=C2 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C2 G12=C1 G13=C2 G14=C1 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C2 G9=C1 G11=C2 G12=C1 G13=C2 G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C1 G12=C2 G13=C1 G14=C2 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C1 G12=C2 G13=C1 G14=C2 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C1 G12=C2 G13=C2 G14=C1 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C1 G12=C2 G13=C2 G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C2 G12=C1 G13=C1 G14=C2 G15=C1 G16=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C2 G12=C1 G13=C1 G14=C2 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G5=C1 G6=C2 G7=C1 G8=C2 G10=C1 G9=C2 G11=C2 G12=C1 G13=C2 G14=C1 G15=C1 G16=C2 -> no mejora
... y 241 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-02 (intentos: 1)
   G15: recibe MIC-01 (intentos: 1)
   G16: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 43 046 721
- Cambios probados al reacomodar: 16
- Repartos probados moviendo giras en la búsqueda: 152
- Repartos completos puntuados en la revisión de combinaciones: 256
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |
| 5 | C1 | MIC-01 |  |
| 6 | C2 | MIC-02 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C1 | MIC-01 |  |
| 10 | C2 | MIC-02 |  |
| 11 | C1 | MIC-01 |  |
| 12 | C2 | MIC-02 |  |
| 13 | C1 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |
| 15 | C1 | MIC-01 |  |
| 16 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3, 5, 7, 9, 11, 13, 15 | 0 | 4 h | 0 h | 0 | 19 h |
| C2 | 2, 4, 6, 8, 10, 12, 14, 16 | 0 | 4 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 6,03 ms, vehículos 0,42 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 256 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e7-b"></a>

### E7-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. Revisó todo (4 096 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 16 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 06:30 | 11:30 | 2 | 3 |  |
| 2 | lun 4 13:00 | 20:00 | 3 | 3 |  |
| 3 | mar 5 06:00 | 13:30 | 4 | 3 |  |
| 4 | mar 5 09:00 | 15:00 | 4 | 3 |  |
| 5 | mié 6 12:30 | 17:30 | 4 | 3 |  |
| 6 | mié 6 11:30 | 19:00 | 2 | 3 |  |
| 7 | jue 7 11:30 | 20:30 | 2 | 3 |  |
| 8 | jue 7 10:30 | 17:30 | 4 | 3 |  |
| 9 | vie 8 13:00 | 18:30 | 2 | 3 |  |
| 10 | vie 8 05:00 | 10:30 | 2 | 3 |  |
| 11 | lun 11 05:30 | 08:30 | 2 | 3 |  |
| 12 | lun 11 10:00 | 16:30 | 2 | 3 |  |
| 13 | mar 12 08:30 | 15:00 | 3 | 3 |  |
| 14 | mar 12 09:00 | 16:30 | 4 | 3 |  |
| 15 | mié 13 10:30 | 16:00 | 2 | 3 |  |
| 16 | mié 13 09:30 | 17:30 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 11 |
| 5. Repartir lo que queda | asignaciones hechas: 5 |
| 6. Reacomodar | cambios probados: 65; cambios aceptados: 2 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 6 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 304 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 4 096; ramas descartadas porque rompen una regla: 16 896; ramas descartadas porque dejarían giras sin atender: 20 990; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C1  G4=C2  G5=C1  G6=C2  G7=C1  G8=C2  G9=C2  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C2  G16=C1 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C1  G4=C2  G5=C2  G6=C1  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C1  G14=C2  G15=C2  G16=C1 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C1  G4=C2  G5=C2  G6=C1  G7=C1  G8=C2  G9=C1  G10=C2  G11=C2  G12=C1  G13=C2  G14=C1  G15=C1  G16=C2 |
| 8. Resultado | G1=C1  G2=C2  G3=C1  G4=C2  G5=C2  G6=C1  G7=C1  G8=C2  G9=C1  G10=C2  G11=C2  G12=C1  G13=C2  G14=C1  G15=C1  G16=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G6,G7,G9,G10,G11,G16] > C2 lleva 0 h, le sirven [G1,G6,G7,G9,G10,G11,G16]
pone G1 a C1
pone G6 a C2
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G7,G9,G10,G11,G16] > C2 lleva 2,5 h, le sirven [G7,G9,G10,G11,G16]
pone G7 a C1
pone G9 a C2
turnos (prioridad interna 3): C2 lleva 4,5 h, le sirven [G10,G11,G16] > C1 lleva 5 h, le sirven [G10,G11,G16]
pone G10 a C2
pone G11 a C1
turnos (prioridad interna 3): C1 lleva 7 h, le sirven [G16] > C2 lleva 7 h, le sirven [G16]
pone G16 a C1
turnos (prioridad interna 5): C2 lleva 7 h, le sirven [G2] > C1 lleva 8 h, le sirven [G2]
pone G2 a C2
turnos (prioridad interna 7): C1 lleva 8 h, le sirven [G3,G5] > C2 lleva 10,5 h, le sirven [G3,G8]
pone G3 a C1
pone G8 a C2
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G12: en orden de preferencia [C2 (día libre, extras 0 h, descanso 63,5 h, acumulado 11,5 h) > C1 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 10,5 h)] -> elige C2
pone G12 a C2
G15: en orden de preferencia [C2 (día libre, extras 0 h, descanso 42 h, acumulado 11,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G15 a C2
G13: en orden de preferencia [C1 (día libre, extras 0 h, descanso 18,5 h, acumulado 10,5 h) > C2 (día libre, extras 0 h, descanso 16 h, acumulado 11,5 h)] -> elige C1
pone G13 a C1
G4: en orden de preferencia [C2 (día libre, extras 0 h, descanso 13 h, acumulado 11,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G4 a C2
G14: en orden de preferencia [C2 (día libre, extras 0 h, descanso 16,5 h, acumulado 11,5 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G14 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C1 a C2, G4 de C2 a C1   (x2)
ACEPTA G5 de C1 a C2, G6 de C2 a C1
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G13 de C1 a C2, G14 de C2 a C1   (x2)
rechaza G2 de C2 a C1
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G11 de C1 a C2, G2 de C2 a C1
rechaza G1 de C1 a C2
rechaza G1 de C1 a C2, G9 de C2 a C1
rechaza G1 de C1 a C2, G10 de C2 a C1
rechaza G1 de C1 a C2, G12 de C2 a C1
rechaza G5 de C2 a C1, G6 de C1 a C2
... y 49 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 2201, mejoras 1, revisó todo: sí, llegó al tope: no
quita G11 a C1
quita G16 a C1
quita G13 a C1
quita G12 a C2
quita G15 a C2
quita G14 a C2
pone G11 a C2
pone G16 a C2
pone G13 a C2
pone G12 a C1
pone G15 a C1
pone G14 a C1
fin de la vuelta: repartos puntuados 2200, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G7 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G6 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G9 de C1 a C2 -> no mejora
prueba G7 de C1 a nadie, G11 de C1 a C2 -> no mejora
prueba G7 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G1 de C1 a C2 -> no mejora
prueba G7 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G9 de C1 a C2 -> no mejora
prueba G6 de C1 a nadie, G11 de C1 a C2 -> no mejora
prueba G6 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G1 de C1 a C2 -> no mejora
prueba G6 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G9 de C1 a C2 -> no mejora
... y 288 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C1 G15=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C2 G4=C1 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G1=C1 G2=C1 G3=C1 G4=C2 G6=C1 G5=C2 G8=C2 G7=C1 G10=C2 G9=C1 G11=C1 G12=C2 G13=C2 G14=C1 G16=C2 G15=C1 -> no mejora
... y 4 083 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-01 (intentos: 1)
   G15: recibe MIC-01 (intentos: 1)
   G16: recibe MIC-02 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G14: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 43 046 721
- Cambios probados al reacomodar: 65
- Repartos probados moviendo giras en la búsqueda: 305
- Repartos completos puntuados en la revisión de combinaciones: 4 096
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-01 |  |
| 3 | C1 | MIC-01 |  |
| 4 | C2 | MIC-02 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C1 | MIC-01 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C1 | MIC-01 |  |
| 10 | C2 | MIC-01 |  |
| 11 | C2 | MIC-01 |  |
| 12 | C1 | MIC-01 |  |
| 13 | C2 | MIC-01 |  |
| 14 | C1 | MIC-02 |  |
| 15 | C1 | MIC-01 |  |
| 16 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 3, 6, 7, 9, 12, 14, 15 | 0 | 11 h | 0 h | 0 | 16,5 h |
| C2 | 2, 4, 5, 8, 10, 11, 13, 16 | 0 | 11 h | 0 h | 0 | 11,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 26,7 ms, vehículos 0,45 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 2 048 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e7-c"></a>

### E7-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. Revisó todo (1 024 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 16 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 10:30 | 17:00 | 3 | 3 | ya trae SED-02 |
| 2 | lun 4 08:00 | 15:00 | 2 | 3 |  |
| 3 | mar 5 12:30 | 17:30 | 3 | 3 |  |
| 4 | mar 5 09:30 | 14:30 | 3 | 3 |  |
| 5 | mié 6 05:00 | 10:00 | 2 | 3 |  |
| 6 | mié 6 11:00 | 17:00 | 4 | 3 | ya trae SED-02 |
| 7 | jue 7 10:00 | 14:30 | 4 | 3 |  |
| 8 | jue 7 13:00 | 17:00 | 2 | 3 |  |
| 9 | vie 8 05:30 | 10:30 | 2 | 3 | ya trae SED-03 |
| 10 | vie 8 09:30 | 13:00 | 2 | 3 |  |
| 11 | lun 11 06:00 | 14:00 | 4 | 3 | ya trae SED-02 |
| 12 | lun 11 06:30 | 10:00 | 4 | 3 | ya trae SED-03 |
| 13 | mar 12 08:00 | 13:00 | 2 | 3 | ya trae SED-02 |
| 14 | mar 12 09:30 | 17:30 | 4 | 3 |  |
| 15 | mié 13 08:30 | 12:30 | 4 | 3 |  |
| 16 | mié 13 08:00 | 12:30 | 3 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 9 |
| 5. Repartir lo que queda | asignaciones hechas: 7 |
| 6. Reacomodar | cambios probados: 35; cambios aceptados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 10 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 304 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 1 024; ramas descartadas porque rompen una regla: 3 808; ramas descartadas porque dejarían giras sin atender: 4 830; repartos probados con un movimiento: 1; mejoras aplicadas: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C2  G4=C1  G5=C1  G6=C1  G7=C1  G8=C2  G9=C2  G10=C1  G11=C2  G12=C1  G13=C1  G14=C2  G15=C2  G16=C1 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C2  G4=C1  G5=C1  G6=C2  G7=C2  G8=C1  G9=C2  G10=C1  G11=C2  G12=C1  G13=C1  G14=C2  G15=C2  G16=C1 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C2  G4=C1  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C2  G14=C1  G15=C1  G16=C2 |
| 8. Resultado | G1=C2  G2=C1  G3=C2  G4=C1  G5=C1  G6=C2  G7=C1  G8=C2  G9=C1  G10=C2  G11=C1  G12=C2  G13=C2  G14=C1  G15=C1  G16=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G5,G8,G9] > C2 lleva 0 h, le sirven [G5,G8,G9]
pone G5 a C1
pone G8 a C2
turnos (prioridad interna 3): C2 lleva 0,5 h, le sirven [G9] > C1 lleva 2,5 h, le sirven [G9]
pone G9 a C2
turnos (prioridad interna 5): C1 lleva 2,5 h, le sirven [G1,G3] > C2 lleva 2,5 h, le sirven [G1,G3]
pone G1 a C1
pone G3 a C2
turnos (prioridad interna 7): C1 lleva 3 h, le sirven [G6,G11,G12,G14] > C2 lleva 3,5 h, le sirven [G6,G11,G12,G14]
pone G6 a C1
pone G11 a C2
turnos (prioridad interna 7): C1 lleva 3,5 h, le sirven [G12,G14] > C2 lleva 5 h, le sirven [G14]
pone G12 a C1
pone G14 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso 21,5 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G10: en orden de preferencia [C1 (día libre, extras 0 h, descanso 40,5 h, acumulado 4,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G10 a C1
G13: en orden de preferencia [C1 (día libre, extras 0 h, descanso 22 h, acumulado 4,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G13 a C1
G4: en orden de preferencia [C1 (día libre, extras 0 h, descanso 14,5 h, acumulado 4,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G4 a C1
G16: en orden de preferencia [C1 (día libre, extras 0 h, descanso 19 h, acumulado 4,5 h) > C2 (día libre, extras 0 h, descanso 14,5 h, acumulado 6 h)] -> elige C1
pone G16 a C1
G7: en orden de preferencia [C1 (día libre, extras 0 h, descanso 17 h, acumulado 4,5 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G7 a C1
G15: en orden de preferencia [C2 (día libre, extras 0 h, descanso 15 h, acumulado 6 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G15 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G6 de C1 a C2
ACEPTA G7 de C1 a C2, G8 de C2 a C1
rechaza G11 de C2 a C1, G12 de C1 a C2   (x2)
rechaza G13 de C1 a C2, G14 de C2 a C1
rechaza G15 de C2 a C1, G16 de C1 a C2   (x2)
ACEPTA G1 de C1 a C2, G2 de C2 a C1
rechaza G3 de C2 a C1, G4 de C1 a C2   (x2)
rechaza G1 de C2 a C1, G2 de C1 a C2
rechaza G5 de C1 a C2
rechaza G5 de C1 a C2, G6 de C2 a C1
rechaza G7 de C2 a C1, G8 de C1 a C2
rechaza G10 de C1 a C2, G9 de C2 a C1   (x2)
... y 19 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 665, mejoras 1, revisó todo: sí, llegó al tope: no
quita G12 a C1
quita G10 a C1
quita G13 a C1
quita G16 a C1
quita G8 a C1
quita G9 a C2
quita G11 a C2
quita G14 a C2
quita G15 a C2
quita G7 a C2
pone G12 a C2
pone G10 a C2
pone G13 a C2
pone G16 a C2
pone G8 a C2
... y 6 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G5 de C1 a C2 -> no mejora
prueba G5 de C1 a C2, G12 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G8 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G2 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G4 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G10 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G13 de C1 a nadie -> no mejora
prueba G5 de C1 a C2, G16 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G8 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G2 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G4 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G8 de C1 a nadie -> no mejora
... y 288 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C1 G3=C2 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C1 G15=C2 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C2 G7=C2 G8=C1 G9=C2 G10=C1 G11=C1 G12=C2 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
combinación G2=C1 G1=C2 G4=C2 G3=C1 G5=C1 G6=C1 G7=C2 G8=C1 G9=C2 G10=C1 G11=C2 G12=C1 G13=C1 G14=C2 G16=C2 G15=C1 -> no mejora
... y 1 011 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe SED-03 (intentos: 1)
   G5: recibe SED-02 (intentos: 1)
   G8: recibe SED-02 (intentos: 1)
   G10: recibe SED-02 (intentos: 1)
   G3: recibe SED-02 (intentos: 1)
   G4: recibe SED-03 (intentos: 1)
   G16: recibe SED-02 (intentos: 1)
   G7: recibe SED-03 (intentos: 1)
   G14: recibe SED-03 (intentos: 1)
   G15: recibe SED-03 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 43 046 721
- Cambios probados al reacomodar: 35
- Repartos probados moviendo giras en la búsqueda: 305
- Repartos completos puntuados en la revisión de combinaciones: 1 024
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | SED-02 |  |
| 2 | C1 | SED-03 |  |
| 3 | C2 | SED-02 |  |
| 4 | C1 | SED-03 |  |
| 5 | C1 | SED-02 |  |
| 6 | C2 | SED-02 |  |
| 7 | C1 | SED-03 |  |
| 8 | C2 | SED-02 |  |
| 9 | C1 | SED-03 |  |
| 10 | C2 | SED-02 |  |
| 11 | C1 | SED-02 |  |
| 12 | C2 | SED-03 |  |
| 13 | C2 | SED-02 |  |
| 14 | C1 | SED-03 |  |
| 15 | C1 | SED-03 |  |
| 16 | C2 | SED-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 4, 5, 7, 9, 11, 14, 15 | 0 | 7 h | 0 h | 0 | 14,5 h |
| C2 | 1, 3, 6, 8, 10, 12, 13, 16 | 0 | 3,5 h | 0 h | 0 | 16,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 11 ms, vehículos 0,4 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 512 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e7-d"></a>

### E7-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 11 y vehículo a 11 de 16 filas. Revisó todo (128 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 16 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 1 | 3 |  |
| 6 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 7 | mié 6 08:00 | 12:00 | 1 | 3 |  |
| 8 | mié 6 08:00 | 12:00 | 1 | 10 |  |
| 9 | mié 6 08:00 | 12:00 | 3 | 3 |  |
| 10 | jue 7 08:00 | 12:00 | 4 | 3 |  |
| 11 | jue 7 08:00 | 12:00 | 2 | 3 |  |
| 12 | jue 7 08:00 | 12:00 | 2 | 3 |  |
| 13 | vie 8 08:00 | 12:00 | 3 | 3 |  |
| 14 | vie 8 08:00 | 12:00 | 3 | 3 |  |
| 15 | vie 8 08:00 | 12:00 | 2 | 3 |  |
| 16 | lun 11 08:00 | 12:00 | 1 | 10 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 2 | 2 |
| 2. Prioridad 1 con 5 o más | 3 | 3 |
| 3. Prioridad 2 | 4 | 4 |
| 4. Prioridad 3 | 4 | 2 |
| 5. Prioridad 4 | 3 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 11 |
| 6. Reacomodar | cambios probados: 21 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 106 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 1 576; combinaciones completas puntuadas: 128; ramas descartadas porque dejarían giras sin atender: 295 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C2  G2=-  G3=C1  G4=-  G5=C1  G6=C2  G7=C2  G8=C1  G9=-  G10=-  G11=C1  G12=C2  G13=C2  G14=-  G15=C1  G16=C1 |
| 6. Después de reacomodar | G1=C2  G2=-  G3=C1  G4=-  G5=C1  G6=C2  G7=C2  G8=C1  G9=-  G10=-  G11=C1  G12=C2  G13=C2  G14=-  G15=C1  G16=C1 |
| 7. Después de la búsqueda | G1=C2  G2=-  G3=C1  G4=-  G5=C1  G6=C2  G7=C2  G8=C1  G9=-  G10=-  G11=C1  G12=C2  G13=C2  G14=-  G15=C1  G16=C1 |
| 8. Resultado | G1=C2  G2=-  G3=C1  G4=-  G5=C1  G6=C2  G7=C2  G8=C1  G9=-  G10=-  G11=C1  G12=C2  G13=C2  G14=-  G15=C1  G16=C1 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G5: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G5 a C1
G7: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G7 a C2
G6: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G6 a C2
G8: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G8 a C1
G16: en orden de preferencia [C1 (día libre, extras 0 h, descanso 116 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 116 h, acumulado 0 h)] -> elige C1
pone G16 a C1
G3: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G3 a C1
G11: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C1
pone G11 a C1
G12: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G12 a C2
... y 16 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C2 a nadie, G2 de nadie a C2
rechaza G1 de C2 a C1, G3 de C1 a C2   (x2)
rechaza G13 de C2 a nadie, G14 de nadie a C2
rechaza G13 de C2 a C1, G15 de C1 a C2   (x2)
rechaza G2 de nadie a C1, G3 de C1 a nadie
rechaza G10 de nadie a C1, G11 de C1 a nadie
rechaza G11 de C1 a C2, G12 de C2 a C1   (x2)
rechaza G10 de nadie a C2, G12 de C2 a nadie
rechaza G14 de nadie a C1, G15 de C1 a nadie
rechaza G4 de nadie a C2, G6 de C2 a nadie
rechaza G5 de C1 a C2, G6 de C2 a C1
rechaza G8 de C1 a nadie, G9 de nadie a C1
rechaza G7 de C2 a C1, G8 de C1 a C2
... y 15 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 234, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G9 de nadie a C1 -> no válido
prueba G9 de nadie a C2 -> no válido
prueba G8 de C1 a nadie, G9 de nadie a C1 -> no mejora
prueba G7 de C2 a nadie, G9 de nadie a C2 -> no mejora
prueba G7 de C2 a nadie, G1 de C2 a nadie, G9 de nadie a C2 -> no mejora
prueba G7 de C2 a nadie, G1 de C2 a nadie, G13 de C2 a nadie, G9 de nadie a C2 -> no mejora
prueba G7 de C2 a nadie, G13 de C2 a nadie, G9 de nadie a C2 -> no mejora
prueba G14 de nadie a C1 -> no válido
prueba G14 de nadie a C2 -> no válido
prueba G15 de C1 a nadie, G14 de nadie a C1 -> no mejora
prueba G13 de C2 a nadie, G14 de nadie a C2 -> no mejora
prueba G13 de C2 a nadie, G1 de C2 a nadie, G14 de nadie a C2 -> no mejora
prueba G2 de nadie a C1 -> no válido
prueba G2 de nadie a C2 -> no válido
prueba G3 de C1 a nadie, G2 de nadie a C1 -> no mejora
prueba G1 de C2 a nadie, G2 de nadie a C2 -> no mejora
... y 85 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=C2 G14=- G15=C1 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=- G14=C2 G15=C1 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=C1 G14=- G15=C2 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=- G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=C2 G14=- G15=C1 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=- G14=C2 G15=C1 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=C1 G14=- G15=C2 G16=C1 -> no mejora
combinación G1=C2 G2=- G3=C1 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=- G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=C2 G14=- G15=C1 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=- G14=C2 G15=C1 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=C1 G14=- G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C1 G12=C2 G13=- G14=C1 G15=C2 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=C2 G14=- G15=C1 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=- G14=C2 G15=C1 G16=C1 -> no mejora
combinación G1=C1 G2=- G3=C2 G4=- G5=C1 G6=C2 G7=C2 G8=C1 G9=- G10=- G11=C2 G12=C1 G13=C1 G14=- G15=C2 G16=C1 -> no mejora
... y 113 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G5: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G16: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G15: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-02 (intentos: 1)
   G13: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 43 046 721
- Cambios probados al reacomodar: 21
- Repartos probados moviendo giras en la búsqueda: 106
- Repartos completos puntuados en la revisión de combinaciones: 128
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 11 de 16. Con vehículo: 11 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-02 |  |
| 2 | - | - | El chofer C1 ya está asignado a la gira 3 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 3 | C1 | MIC-01 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 6 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 5 | C1 | MIC-01 |  |
| 6 | C2 | MIC-02 |  |
| 7 | C2 | MIC-01 |  |
| 8 | C1 | MIC-02 |  |
| 9 | - | - | El chofer C1 ya está asignado a la gira 8 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 10 | - | - | El chofer C1 ya está asignado a la gira 11 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 12 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 11 | C1 | MIC-01 |  |
| 12 | C2 | MIC-02 |  |
| 13 | C2 | MIC-02 |  |
| 14 | - | - | El chofer C1 ya está asignado a la gira 15 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 13 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. |
| 15 | C1 | MIC-01 |  |
| 16 | C1 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 5, 8, 11, 15, 16 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 1, 6, 7, 12, 13 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 3,3 ms, vehículos 0,32 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 128 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e7-e"></a>

### E7-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 7 y vehículo a 7 de 16 filas. Revisó todo (12 192 repartos completos puntuados). La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 2 choferes, 16 giras, 3 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | vie 8 11:30 | 14:30 | 2 | 5 |  |
| 2 | sáb 16 11:30 | 20:30 | 2 | 8 |  |
| 3 | dom 10 09:00 | 16:30 | 3 | 9 |  |
| 4 | dom 10 06:30 | 10:00 | 2 | 10 |  |
| 5 | mar 12 06:00 | 12:00 | 2 | 6 |  |
| 6 | sáb 16 12:30 | lun 18 16:00 | 3 | 7 |  |
| 7 | mar 12 10:30 | 16:30 | 2 | 1 |  |
| 8 | dom 10 05:00 | 12:30 | 3 | 12 |  |
| 9 | mar 12 10:00 | 16:00 | 1 | 2 |  |
| 10 | lun 11 09:30 | 15:30 | 2 | 11 |  |
| 11 | mié 13 11:30 | 20:30 | 3 | 3 |  |
| 12 | vie 8 11:00 | 19:00 | 2 | 4 |  |
| 13 | dom 10 07:00 | 11:30 | 6 | 12 |  |
| 14 | vie 8 10:30 | 19:30 | 7 | 2 | Servicios Generales |
| 15 | jue 14 10:30 | 13:30 | 6 | 13 | Servicios Generales |
| 16 | dom 10 07:00 | 11:00 | 7 | 1 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 4 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 42; cambios aceptados: 6 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 74 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 24 592; combinaciones completas puntuadas: 12 192; ramas descartadas porque dejarían giras sin atender: 79 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=-  G2=-  G3=-  G4=-  G5=C2  G6=-  G7=-  G8=-  G9=C1  G10=C1  G11=C1  G12=C2  G13=-  G14=C1  G15=C2  G16=- |
| 6. Después de reacomodar | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=C1  G8=-  G9=C2  G10=C1  G11=C2  G12=C1  G13=-  G14=C2  G15=C1  G16=- |
| 7. Después de la búsqueda | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=C1  G8=-  G9=C2  G10=C1  G11=C2  G12=C1  G13=-  G14=C2  G15=C1  G16=- |
| 8. Resultado | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=C1  G8=-  G9=C2  G10=C1  G11=C2  G12=C1  G13=-  G14=C2  G15=C1  G16=- |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 1): C1 lleva 0 h, le sirven [G14] > C2 lleva 0 h, le sirven [G14]
pone G14 a C1
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G12]
pone G12 a C2
turnos (prioridad interna 4): C2 lleva 2,5 h, le sirven [G5] > C1 lleva 3 h, le sirven [G5]
pone G5 a C2
turnos (prioridad interna 5): C1 lleva 3 h, le sirven [G11] > C2 lleva 4 h, le sirven [G11]
pone G11 a C1
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G9: en orden de preferencia [C1 (día libre, extras 0 h, descanso 19,5 h, acumulado 7 h)] | descartados [C2: se le cruza con otra gira] -> elige C1
pone G9 a C1
G15: en orden de preferencia [C2 (día libre, extras 0 h, descanso 46,5 h, acumulado 4 h) > C1 (día libre, extras 0 h, descanso 14 h, acumulado 7 h)] -> elige C2
pone G15 a C2
G7: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer   (x2)
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G10: en orden de preferencia [C1 (día libre, extras 0 h, descanso 18,5 h, acumulado 7 h) > C2 (día libre, extras 0 h, descanso 14,5 h, acumulado 4 h)] -> elige C1
pone G10 a C1
G2: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G8: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G6: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G13: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G16: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G11 de C1 a C2
ACEPTA G11 de C1 a C2, G15 de C2 a C1
rechaza G10 de C1 a C2
rechaza G10 de C1 a C2, G11 de C2 a C1
ACEPTA G5 de C2 a nadie, G7 de nadie a C2
rechaza G1 de nadie a C2, G12 de C2 a nadie
ACEPTA G12 de C2 a C1, G14 de C1 a C2
rechaza G1 de nadie a C2, G14 de C2 a nadie
rechaza G12 de C1 a C2, G14 de C2 a C1
rechaza G15 de C1 a C2
ACEPTA G11 de C2 a C1, G15 de C1 a C2
rechaza G5 de nadie a C1, G9 de C1 a nadie
ACEPTA G7 de C2 a C1, G9 de C1 a C2
G1: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer
G4: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G5: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> queda sin chofer
... y 62 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 12266, mejoras 0, revisó todo: sí, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de nadie a C1 -> no válido
prueba G1 de nadie a C2 -> no válido
prueba G12 de C1 a nadie, G1 de nadie a C1 -> no mejora
prueba G12 de C1 a nadie, G10 de C1 a C2, G1 de nadie a C1 -> no mejora
prueba G14 de C2 a nadie, G1 de nadie a C2 -> no mejora
prueba G14 de C2 a nadie, G11 de C2 a C1, G1 de nadie a C2 -> no mejora
prueba G4 de nadie a C1 -> no válido
prueba G4 de nadie a C2 -> no válido
prueba G10 de C1 a C2, G4 de nadie a C1 -> no válido
prueba G11 de C2 a C1, G4 de nadie a C2 -> no válido
prueba G5 de nadie a C1 -> no válido
prueba G5 de nadie a C2 -> no válido
prueba G7 de C1 a nadie, G5 de nadie a C1 -> no mejora
prueba G7 de C1 a nadie, G10 de C1 a C2, G5 de nadie a C1 -> no mejora
prueba G9 de C2 a nadie, G5 de nadie a C2 -> no mejora
prueba G9 de C2 a nadie, G11 de C2 a C1, G5 de nadie a C2 -> no mejora
... y 49 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G14=C2 G12=C1 G1=- G8=C2 G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=C2 G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=C2 G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=C2 G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=C2 G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=C2 G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=C2 G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=C2 G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C2 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=C2 G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C1 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=C2 G4=C1 G13=- G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C1 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=C2 G10=C1 G5=- G9=C2 G7=C1 G11=C1 G15=C1 G2=C1 G6=C2 -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=- G16=- G3=C2 G10=C1 G5=- G9=C2 G7=C1 G11=C1 G15=C1 G2=C1 G6=- -> no válida
combinación G14=C2 G12=C1 G1=- G8=- G4=C1 G13=C2 G16=- G3=- G10=C1 G5=- G9=C2 G7=C1 G11=C1 G15=C1 G2=C1 G6=C2 -> no válida
... y 12 177 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G9: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G15: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 43 046 721
- Cambios probados al reacomodar: 42
- Repartos probados moviendo giras en la búsqueda: 74
- Repartos completos puntuados en la revisión de combinaciones: 12 192
- ¿Garantiza haber revisado todo?: **Sí**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 7 de 16. Con vehículo: 7 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 12 (del 08/05/2026 11:00 al 08/05/2026 19:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 14 (del 08/05/2026 10:30 al 08/05/2026 19:30), que se cruza con las fechas de esta gira. |
| 2 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 3 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 4 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 5 | - | - | El chofer C1 ya está asignado a la gira 7 (del 12/05/2026 10:30 al 12/05/2026 16:30), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 12/05/2026 10:00 al 12/05/2026 16:00), que se cruza con las fechas de esta gira. |
| 6 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 7 | C1 | MIC-02 |  |
| 8 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 9 | C2 | MIC-01 |  |
| 10 | C1 | MIC-01 |  |
| 11 | C2 | MIC-01 |  |
| 12 | C1 | MIC-02 |  |
| 13 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |
| 14 | C2 | MIC-01 |  |
| 15 | C1 | MIC-01 |  |
| 16 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 7 de 28 horas). |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 12, 10, 7, 15 | 0 | 2,5 h | 0 h | 0 | 19 h |
| C2 | 14, 9, 11 | 0 | 7 h | 0 h | 0 | 19,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 12,87 ms, vehículos 0,26 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 32 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

## Escenario 8: 16 giras y 6 choferes

Las mismas 16 giras con 6 choferes. Ningún caso se completa. En el caso C se comprobó que existía un reparto con mejor descanso.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E8-A](#e8-a) | Horarios iguales | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 785 | 216 | 486 ms | No se halló mejor |
| [E8-B](#e8-b) | Horarios y prioridades variados | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 785 | 216 | 657 ms | No se halló mejor |
| [E8-C](#e8-c) | Restricciones de vehículo | 6 | 16 | 16 / 16 de 16 | No (tope de esfuerzo) | 499 831 | 171 | 519 ms | Hay uno mejor (descanso) |
| [E8-D](#e8-d) | Faltan choferes | 6 | 16 | 12 / 12 de 16 | No (tope de esfuerzo) | 257 473 | 193 | 631 ms | No se halló mejor |
| [E8-E](#e8-e) | Mes mezclado | 6 | 16 | 12 / 12 de 16 | No (tope de esfuerzo) | 499 809 | 192 | 291 ms | No se halló mejor |

<a id="e8-a"></a>

### E8-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 16 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 5 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 6 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 7 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 8 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 9 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 10 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 11 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 12 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 13 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 14 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 15 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 16 | mié 6 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 16 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 80 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 216 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 499 785; ramas descartadas porque rompen una regla: 601 967; ramas descartadas porque dejarían giras sin atender: 220 342 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C4  G5=C5  G6=C6  G7=C1  G8=C2  G9=C3  G10=C4  G11=C5  G12=C6  G13=C1  G14=C2  G15=C3  G16=C4 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C4  G5=C5  G6=C6  G7=C1  G8=C2  G9=C3  G10=C4  G11=C5  G12=C6  G13=C1  G14=C2  G15=C3  G16=C4 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C4  G5=C5  G6=C6  G7=C1  G8=C2  G9=C3  G10=C4  G11=C5  G12=C6  G13=C1  G14=C2  G15=C3  G16=C4 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C4  G5=C5  G6=C6  G7=C1  G8=C2  G9=C3  G10=C4  G11=C5  G12=C6  G13=C1  G14=C2  G15=C3  G16=C4 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C4 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C5 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C6 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
pone G4 a C4
pone G5 a C5
pone G6 a C6
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C2 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C3 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C4 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C5 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C6 lleva 0,5 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...]
pone G7 a C1
pone G8 a C2
pone G9 a C3
pone G10 a C4
pone G11 a C5
pone G12 a C6
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G13,G14,G15,G16] > C2 lleva 1 h, le sirven [G13,G14,G15,G16] > C3 lleva 1 h, le sirven [G13,G14,G15,G16] > C4 lleva 1 h, le sirven [G13,G14,G15,G16] > C5 lleva 1 h, le sirven [G13,G14,G15,G16] > C6 lleva 1 h, le sirven [G13,G14,G15,G16]
pone G13 a C1
... y 3 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G1 de C1 a C4, G4 de C4 a C1   (x2)
rechaza G1 de C1 a C5, G5 de C5 a C1
rechaza G1 de C1 a C6, G6 de C6 a C1
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G2 de C2 a C4, G4 de C4 a C2
rechaza G2 de C2 a C5, G5 de C5 a C2
rechaza G2 de C2 a C6, G6 de C6 a C2
rechaza G3 de C3 a C4, G4 de C4 a C3
rechaza G3 de C3 a C5, G5 de C5 a C3
rechaza G3 de C3 a C6, G6 de C6 a C3
... y 64 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500001, mejoras 0, revisó todo: no, llegó al tope: sí
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G13 de C1 a C5 -> no mejora
prueba G7 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G13 de C1 a C5 -> no mejora
prueba G13 de C1 a C5 -> no mejora
prueba G2 de C2 a nadie -> no mejora
prueba G2 de C2 a nadie, G8 de C2 a nadie -> no mejora
prueba G2 de C2 a nadie, G14 de C2 a C5 -> no mejora
prueba G8 de C2 a nadie -> no mejora
prueba G8 de C2 a nadie, G14 de C2 a C5 -> no mejora
prueba G14 de C2 a C5 -> no mejora
prueba G3 de C3 a nadie -> no mejora
prueba G3 de C3 a nadie, G9 de C3 a nadie -> no mejora
prueba G3 de C3 a nadie, G15 de C3 a C5 -> no mejora
prueba G9 de C3 a nadie -> no mejora
... y 200 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C5 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C6 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C4 G16=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C4 G16=C5 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C4 G16=C6 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C5 G16=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C5 G16=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C5 G16=C6 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C6 G16=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C6 G16=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C6 G16=C5 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C3 G15=C2 G16=C4 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C3 G15=C2 G16=C5 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C3 G15=C2 G16=C6 -> no mejora
... y 499 770 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-04 (intentos: 1)
   G5: recibe MIC-05 (intentos: 1)
   G6: recibe MIC-06 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
   G10: recibe MIC-04 (intentos: 1)
   G11: recibe MIC-05 (intentos: 1)
   G12: recibe MIC-06 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-02 (intentos: 1)
   G15: recibe MIC-03 (intentos: 1)
   G16: recibe MIC-04 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 33 232 930 569 601
- Cambios probados al reacomodar: 80
- Repartos probados moviendo giras en la búsqueda: 216
- Repartos completos puntuados en la revisión de combinaciones: 499 785
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C4 | MIC-04 |  |
| 5 | C5 | MIC-05 |  |
| 6 | C6 | MIC-06 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C3 | MIC-03 |  |
| 10 | C4 | MIC-04 |  |
| 11 | C5 | MIC-05 |  |
| 12 | C6 | MIC-06 |  |
| 13 | C1 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |
| 15 | C3 | MIC-03 |  |
| 16 | C4 | MIC-04 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 7, 13 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C2 | 2, 8, 14 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C3 | 3, 9, 15 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C4 | 4, 10, 16 | 0 | 1,5 h | 0 h | 0 | 19 h |
| C5 | 5, 11 | 0 | 1 h | 0 h | 0 | 19 h |
| C6 | 6, 12 | 0 | 1 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 485,9 ms, vehículos 0,64 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (591 504 repartos completos revisados), sin hallar nada mejor hasta ahí.
- Búsqueda independiente al azar durante 15 s (665 084 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e8-b"></a>

### E8-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 16 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:30 | 13:00 | 4 | 3 |  |
| 2 | lun 4 12:00 | 17:00 | 2 | 3 |  |
| 3 | lun 4 09:00 | 15:00 | 3 | 3 |  |
| 4 | lun 4 05:00 | 11:30 | 3 | 3 |  |
| 5 | lun 4 07:30 | 12:30 | 3 | 3 |  |
| 6 | lun 4 08:30 | 17:00 | 4 | 3 |  |
| 7 | mar 5 09:30 | 16:00 | 3 | 3 |  |
| 8 | mar 5 11:00 | 16:30 | 4 | 3 |  |
| 9 | mar 5 09:30 | 16:30 | 3 | 3 |  |
| 10 | mar 5 06:30 | 09:30 | 2 | 3 |  |
| 11 | mar 5 11:30 | 18:30 | 3 | 3 |  |
| 12 | mar 5 07:00 | 14:30 | 4 | 3 |  |
| 13 | mié 6 09:00 | 12:30 | 2 | 3 |  |
| 14 | mié 6 07:30 | 13:30 | 3 | 3 |  |
| 15 | mié 6 06:30 | 09:30 | 3 | 3 |  |
| 16 | mié 6 11:00 | 17:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 9 |
| 5. Repartir lo que queda | asignaciones hechas: 7 |
| 6. Reacomodar | cambios probados: 261; cambios aceptados: 13 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 216 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 499 785; ramas descartadas porque rompen una regla: 2 097 898; ramas descartadas porque dejarían giras sin atender: 519 534 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C3  G2=C1  G3=C6  G4=C4  G5=C5  G6=C2  G7=C3  G8=C6  G9=C4  G10=C2  G11=C5  G12=C1  G13=C4  G14=C2  G15=C6  G16=C3 |
| 6. Después de reacomodar | G1=C4  G2=C3  G3=C1  G4=C6  G5=C2  G6=C5  G7=C4  G8=C3  G9=C1  G10=C6  G11=C5  G12=C2  G13=C4  G14=C2  G15=C6  G16=C1 |
| 7. Después de la búsqueda | G1=C4  G2=C3  G3=C1  G4=C6  G5=C2  G6=C5  G7=C4  G8=C3  G9=C1  G10=C6  G11=C5  G12=C2  G13=C4  G14=C2  G15=C6  G16=C1 |
| 8. Resultado | G1=C4  G2=C3  G3=C1  G4=C6  G5=C2  G6=C5  G7=C4  G8=C3  G9=C1  G10=C6  G11=C5  G12=C2  G13=C4  G14=C2  G15=C6  G16=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G2,G10,G16] > C2 lleva 0 h, le sirven [G2,G10,G16] > C3 lleva 0 h, le sirven [G2,G10,G16] > C4 lleva 0 h, le sirven [G2,G10,G16] > C5 lleva 0 h, le sirven [G2,G10,G16] > C6 lleva 0 h, le sirven [G2,G10,G16]
pone G2 a C1
pone G10 a C2
pone G16 a C3
turnos (prioridad interna 5): C4 lleva 0 h, le sirven [G4,G11,G15] > C5 lleva 0 h, le sirven [G4,G11,G15] > C6 lleva 0 h, le sirven [G4,G11,G15] > C1 lleva 0,5 h, le sirven [G4,G11,G15] > C3 lleva 0,5 h, le sirven [G4,G11,G15] > C2 lleva 1 h, le sirven [G4,G11,G15]
pone G4 a C4
pone G11 a C5
pone G15 a C6
turnos (prioridad interna 7): C1 lleva 0,5 h, le sirven [G12] > C3 lleva 0,5 h, le sirven [G1,G6,G12] > C2 lleva 1 h, le sirven [G1,G6] > C6 lleva 1 h, le sirven [G1,G6,G12] > C5 lleva 2 h, le sirven [G1,G6] > C4 lleva 2,5 h, le sirven [G12]
pone G12 a C1
pone G1 a C3
pone G6 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G13: en orden de preferencia [C4 (día libre, extras 0 h, descanso 45,5 h, acumulado 2,5 h) > C2 (día libre, extras 0 h, descanso 23,5 h, acumulado 1,5 h) > C1 (día libre, extras 0 h, descanso 18,5 h, acumulado 1 h) > C5 (día libre, extras 0 h, descanso 14,5 h, acumulado 2 h)] | descartados [C3: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C4
pone G13 a C4
G3: en orden de preferencia [C6 (día libre, extras 0 h, descanso 39,5 h, acumulado 1 h) > C5 (día libre, extras 0 h, descanso 20,5 h, acumulado 2 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C6
pone G3 a C6
G5: en orden de preferencia [C5 (día libre, extras 0 h, descanso 23 h, acumulado 2 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C5
pone G5 a C5
G7: en orden de preferencia [C3 (día libre, extras 0 h, descanso 19 h, acumulado 2,5 h) > C4 (día libre, extras 0 h, descanso 17 h, acumulado 2,5 h) > C6 (día libre, extras 0 h, descanso 14,5 h, acumulado 1 h) > C2 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 1,5 h)] | descartados [C1: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C3
pone G7 a C3
G9: en orden de preferencia [C4 (día libre, extras 0 h, descanso 16,5 h, acumulado 2,5 h) > C6 (día libre, extras 0 h, descanso 14 h, acumulado 1 h) > C2 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 1,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C4
pone G9 a C4
G14: en orden de preferencia [C2 (día libre, extras 0 h, descanso 22 h, acumulado 1,5 h) > C1 (día libre, extras 0 h, descanso 17 h, acumulado 1 h) > C5 (día libre, extras 0 h, descanso 13 h, acumulado 2 h)] | descartados [C3: se le cruza con otra gira; C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C2
pone G14 a C2
G8: en orden de preferencia [C6 (día libre, extras 0 h, descanso 14 h, acumulado 1 h) > C2 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 1,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C6
pone G8 a C6
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C3 a C1, G2 de C1 a C3
ACEPTA G1 de C1 a C2, G6 de C2 a C1
rechaza G8 de C6 a C2
ACEPTA G12 de C1 a C6, G8 de C6 a C1
rechaza G12 de C6 a C1, G8 de C1 a C6
ACEPTA G10 de C2 a C6, G12 de C6 a C2
rechaza G3 de C6 a C1, G6 de C1 a C6
ACEPTA G1 de C2 a C6, G3 de C6 a C2
rechaza G4 de C4 a C3
rechaza G4 de C4 a C1, G6 de C1 a C4
ACEPTA G3 de C2 a C4, G4 de C4 a C2
ACEPTA G5 de C5 a C1, G6 de C1 a C5
rechaza G7 de C3 a C6
ACEPTA G7 de C3 a C1, G8 de C1 a C3
rechaza G9 de C4 a C6
ACEPTA G7 de C1 a C4, G9 de C4 a C1
... y 245 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500001, mejoras 0, revisó todo: no, llegó al tope: sí
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G16 de C1 a C3 -> no mejora
prueba G16 de C1 a C3, G3 de C1 a nadie -> no mejora
prueba G16 de C1 a C3, G9 de C1 a C6 -> no mejora
prueba G3 de C1 a nadie -> no mejora
prueba G3 de C1 a nadie, G9 de C1 a C6 -> no mejora
prueba G9 de C1 a C6 -> no mejora
prueba G12 de C2 a nadie -> no mejora
prueba G12 de C2 a nadie, G5 de C2 a nadie -> no mejora
prueba G12 de C2 a nadie, G14 de C2 a C3 -> no mejora
prueba G5 de C2 a nadie -> no mejora
prueba G5 de C2 a nadie, G14 de C2 a C3 -> no mejora
prueba G14 de C2 a C3 -> no mejora
prueba G2 de C3 a C6 -> no mejora
prueba G2 de C3 a C6, G8 de C3 a C6 -> no mejora
prueba G8 de C3 a C6 -> no mejora
prueba G1 de C4 a nadie -> no mejora
... y 200 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C3 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C2 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C3 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C2 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C2 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C3 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C2 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C4 G5=C2 G6=C5 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C3 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C2 G7=C4 G9=C1 G8=C6 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
combinación G4=C6 G1=C5 G5=C2 G6=C4 G3=C1 G2=C3 G10=C6 G12=C3 G7=C4 G9=C1 G8=C2 G11=C5 G15=C6 G14=C3 G13=C4 G16=C1 -> no mejora
... y 499 770 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G16: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G9: recibe MIC-02 (intentos: 1)
   G11: recibe MIC-03 (intentos: 1)
   G14: recibe MIC-03 (intentos: 1)
   G15: recibe MIC-02 (intentos: 1)
   G1: recibe MIC-04 (intentos: 1)
   G6: recibe MIC-05 (intentos: 1)
   G8: recibe MIC-04 (intentos: 1)
   G12: recibe MIC-05 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 33 232 930 569 601
- Cambios probados al reacomodar: 261
- Repartos probados moviendo giras en la búsqueda: 216
- Repartos completos puntuados en la revisión de combinaciones: 499 785
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C4 | MIC-04 |  |
| 2 | C3 | MIC-01 |  |
| 3 | C1 | MIC-02 |  |
| 4 | C6 | MIC-01 |  |
| 5 | C2 | MIC-03 |  |
| 6 | C5 | MIC-05 |  |
| 7 | C4 | MIC-01 |  |
| 8 | C3 | MIC-04 |  |
| 9 | C1 | MIC-02 |  |
| 10 | C6 | MIC-01 |  |
| 11 | C5 | MIC-03 |  |
| 12 | C2 | MIC-05 |  |
| 13 | C4 | MIC-01 |  |
| 14 | C2 | MIC-03 |  |
| 15 | C6 | MIC-02 |  |
| 16 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 9, 16 | 0 | 0,5 h | 0 h | 0 | 18,5 h |
| C2 | 5, 12, 14 | 0 | 0,5 h | 0 h | 0 | 17 h |
| C3 | 2, 8 | 0 | 0,5 h | 0 h | 0 | 18 h |
| C4 | 1, 7, 13 | 0 | 2 h | 0 h | 0 | 17 h |
| C5 | 6, 11 | 0 | 2,5 h | 0 h | 0 | 18,5 h |
| C6 | 4, 10, 15 | 0 | 4,5 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 657,35 ms, vehículos 0,57 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (515 639 repartos completos revisados), sin hallar nada mejor hasta ahí.
- Búsqueda independiente al azar durante 15 s (647 637 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e8-c"></a>

### E8-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 16 y vehículo a 16 de 16 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente **sí encontró un reparto mejor**.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 16 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |
| C4 | 07:30 - 16:30 | no maneja microbús |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15), SED-05 (sedán, 4), SED-06 (sedán, 4), MIC-07 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 13:00 | 16:00 | 4 | 3 | ya trae MIC-04 |
| 2 | lun 4 06:30 | 12:00 | 2 | 3 | ya trae SED-05 |
| 3 | lun 4 13:00 | 18:30 | 4 | 3 |  |
| 4 | lun 4 11:30 | 20:00 | 2 | 3 | ya trae SED-02 |
| 5 | lun 4 10:30 | 14:30 | 2 | 3 |  |
| 6 | lun 4 11:00 | 17:30 | 2 | 3 |  |
| 7 | mar 5 12:30 | 16:00 | 3 | 3 | ya trae SED-06 |
| 8 | mar 5 11:00 | 16:30 | 2 | 3 |  |
| 9 | mar 5 08:30 | 15:30 | 2 | 3 | ya trae SED-03 |
| 10 | mar 5 08:00 | 15:00 | 3 | 3 |  |
| 11 | mar 5 06:30 | 13:30 | 2 | 3 | ya trae SED-05 |
| 12 | mar 5 13:00 | 18:30 | 4 | 3 |  |
| 13 | mié 6 11:00 | 16:00 | 2 | 3 | ya trae MIC-07 |
| 14 | mié 6 08:30 | 11:30 | 3 | 3 | ya trae SED-03 |
| 15 | mié 6 05:00 | 11:00 | 4 | 3 |  |
| 16 | mié 6 11:30 | 16:00 | 4 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 7 |
| 5. Repartir lo que queda | asignaciones hechas: 9 |
| 6. Reacomodar | cambios probados: 126; cambios aceptados: 6 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 170 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | combinaciones completas puntuadas: 499 831; ramas descartadas porque rompen una regla: 305 282; ramas descartadas porque dejarían giras sin atender: 170 890; repartos probados con un movimiento: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C1  G2=C1  G3=C5  G4=C2  G5=C6  G6=C3  G7=C2  G8=C1  G9=C5  G10=C3  G11=C4  G12=C6  G13=C5  G14=C4  G15=C3  G16=C2 |
| 6. Después de reacomodar | G1=C5  G2=C4  G3=C2  G4=C6  G5=C3  G6=C1  G7=C2  G8=C1  G9=C5  G10=C3  G11=C4  G12=C6  G13=C5  G14=C4  G15=C3  G16=C2 |
| 7. Después de la búsqueda | G1=C5  G2=C4  G3=C2  G4=C6  G5=C3  G6=C1  G7=C2  G8=C1  G9=C5  G10=C3  G11=C4  G12=C6  G13=C5  G14=C4  G15=C3  G16=C2 |
| 8. Resultado | G1=C5  G2=C4  G3=C2  G4=C6  G5=C3  G6=C1  G7=C2  G8=C1  G9=C5  G10=C3  G11=C4  G12=C6  G13=C5  G14=C4  G15=C3  G16=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C3 lleva 0 h, le sirven [G6] > C1 lleva 0 h, le sirven [G2,G4,G6,G11] > C2 lleva 0 h, le sirven [G2,G4,G6,G11] > C4 lleva 0 h, le sirven [G2,G4,G6,G11] > C5 lleva 0 h, le sirven [G2,G4,G6,G11] > C6 lleva 0 h, le sirven [G2,G4,G6,G11]
pone G6 a C3
pone G2 a C1
pone G4 a C2
pone G11 a C4
turnos (prioridad interna 7): C5 lleva 0 h, le sirven [G3,G12,G15] > C6 lleva 0 h, le sirven [G3,G12,G15] > C3 lleva 1 h, le sirven [G12,G15] > C4 lleva 1 h, le sirven [G3,G15] > C1 lleva 1 h, le sirven [G3,G12,G15] > C2 lleva 3,5 h, le sirven [G12,G15]
pone G3 a C5
pone G12 a C6
pone G15 a C3
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G5: en orden de preferencia [C6 (día libre, extras 0 h, descanso 22,5 h, acumulado 2 h) > C4 (día libre, extras 0 h, descanso 16 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C6
pone G5 a C6
G8: en orden de preferencia [C1 (día libre, extras 0 h, descanso 23 h, acumulado 1 h) > C5 (día libre, extras 0 h, descanso 16,5 h, acumulado 2 h) > C2 (día libre, extras 0 h, descanso 15 h, acumulado 3,5 h) > C3 (día libre, extras 0 h, descanso 12,5 h, acumulado 3,5 h)] | descartados [C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C1
pone G8 a C1
G9: en orden de preferencia [C5 (día libre, extras 0 h, descanso 14 h, acumulado 2 h) > C2 (día libre, extras 0 h, descanso 12,5 h, acumulado 3,5 h)] | descartados [C1: se le cruza con otra gira; C3: no puede manejar ese vehículo; C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C5
pone G9 a C5
G13: en orden de preferencia [C5 (día libre, extras 0 h, descanso 19,5 h, acumulado 2 h) > C1 (día libre, extras 0 h, descanso 18,5 h, acumulado 1 h) > C3 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 3,5 h)] | descartados [C2: no puede manejar ese vehículo; C4: no puede manejar ese vehículo; C6: no puede manejar ese vehículo] -> elige C5
pone G13 a C5
G7: en orden de preferencia [C2 (día libre, extras 0 h, descanso 16,5 h, acumulado 3,5 h)] | descartados [C1: se le cruza con otra gira; C3: no puede manejar ese vehículo; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C2
pone G7 a C2
G10: en orden de preferencia [C3 (día libre, extras 0 h, descanso 14 h, acumulado 3,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C3
pone G10 a C3
G14: en orden de preferencia [C4 (día libre, extras 0 h, descanso 19 h, acumulado 1 h) > C2 (día libre, extras 0 h, descanso 16,5 h, acumulado 3,5 h) > C1 (día libre, extras 0 h, descanso 16 h, acumulado 1 h) > C6 (día libre, extras 0 h, descanso 14 h, acumulado 2 h)] | descartados [C3: no puede manejar ese vehículo; C5: se le cruza con otra gira] -> elige C4
pone G14 a C4
G1: en orden de preferencia [C1 (ya trabaja ese día, extras 0 h, descanso 1 h, acumulado 1 h)] | descartados [C2: no puede manejar ese vehículo; C3: se le cruza con otra gira; C4: no puede manejar ese vehículo; C5: se le cruza con otra gira; C6: no puede manejar ese vehículo] -> elige C1
pone G1 a C1
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G1 de C1 a C5, G3 de C5 a C1
ACEPTA G3 de C1 a C4
rechaza G12 de C6 a C1, G8 de C1 a C6
rechaza G12 de C6 a C2, G7 de C2 a C6
rechaza G10 de C3 a C6, G12 de C6 a C3
rechaza G11 de C4 a C6, G12 de C6 a C4
rechaza G12 de C6 a C5, G9 de C5 a C6
rechaza G15 de C3 a C1
rechaza G15 de C3 a C6
rechaza G15 de C3 a C2
rechaza G15 de C3 a C5
rechaza G15 de C3 a C2, G16 de C2 a C3
rechaza G13 de C5 a C3, G15 de C3 a C5
rechaza G16 de C2 a C1
rechaza G16 de C2 a C6
rechaza G16 de C2 a C3
... y 110 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500002, mejoras 1, revisó todo: no, llegó al tope: sí
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G6 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G8 de C1 a nadie -> no mejora
prueba G8 de C1 a nadie -> no mejora
prueba G3 de C2 a C4 -> no mejora
prueba G3 de C2 a C4, G7 de C2 a nadie -> no mejora
prueba G3 de C2 a C4, G16 de C2 a C1 -> no mejora
prueba G7 de C2 a nadie -> no mejora
prueba G7 de C2 a nadie, G16 de C2 a C1 -> no mejora
prueba G16 de C2 a C1 -> no mejora
prueba G15 de C3 a C1 -> no mejora
prueba G15 de C3 a C1, G5 de C3 a nadie -> no mejora
prueba G15 de C3 a C1, G10 de C3 a nadie -> no mejora
prueba G5 de C3 a nadie -> no mejora
prueba G5 de C3 a nadie, G10 de C3 a nadie -> no mejora
prueba G10 de C3 a nadie -> no mejora
prueba G2 de C4 a C2 -> no mejora
... y 154 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C3 G14=C4 G13=C5 G16=C2 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C3 G14=C4 G13=C5 G16=C1 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C3 G14=C4 G13=C5 G16=C3 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C3 G14=C4 G13=C5 G16=C4 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C3 G14=C4 G13=C5 G16=C6 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C1 G14=C4 G13=C5 G16=C2 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C1 G14=C4 G13=C5 G16=C1 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C1 G14=C4 G13=C5 G16=C3 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C1 G14=C4 G13=C5 G16=C4 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C1 G14=C4 G13=C5 G16=C6 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C2 G14=C4 G13=C5 G16=C2 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C2 G14=C4 G13=C5 G16=C1 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C2 G14=C4 G13=C5 G16=C3 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C2 G14=C4 G13=C5 G16=C4 -> no mejora
combinación G2=C4 G5=C3 G6=C1 G4=C6 G1=C5 G3=C2 G11=C4 G10=C3 G9=C5 G8=C1 G7=C2 G12=C6 G15=C2 G14=C4 G13=C5 G16=C6 -> no mejora
... y 499 816 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G5: recibe MIC-01 (intentos: 1)
   G6: recibe SED-03 (intentos: 1)
   G8: recibe SED-02 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G3: recibe SED-05 (intentos: 1)
   G12: recibe SED-02 (intentos: 2)
   G15: recibe MIC-01 (intentos: 1)
   G16: recibe SED-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 33 232 930 569 601
- Cambios probados al reacomodar: 126
- Repartos probados moviendo giras en la búsqueda: 171
- Repartos completos puntuados en la revisión de combinaciones: 499 831
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 16 de 16. Con vehículo: 16 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C5 | MIC-04 |  |
| 2 | C4 | SED-05 |  |
| 3 | C2 | SED-05 |  |
| 4 | C6 | SED-02 |  |
| 5 | C3 | MIC-01 |  |
| 6 | C1 | SED-03 |  |
| 7 | C2 | SED-06 |  |
| 8 | C1 | MIC-04 |  |
| 9 | C5 | SED-03 |  |
| 10 | C3 | MIC-01 |  |
| 11 | C4 | SED-05 |  |
| 12 | C6 | SED-02 |  |
| 13 | C5 | MIC-07 |  |
| 14 | C4 | SED-03 |  |
| 15 | C3 | MIC-01 |  |
| 16 | C2 | SED-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 6, 8 | 0 | 1 h | 0 h | 0 | 17,5 h |
| C2 | 3, 7, 16 | 0 | 2 h | 0 h | 0 | 18 h |
| C3 | 5, 10, 15 | 0 | 2,5 h | 0 h | 0 | 14 h |
| C4 | 2, 11, 14 | 0 | 2 h | 0 h | 0 | 18,5 h |
| C5 | 1, 9, 13 | 0 | 0 h | 0 h | 0 | 16,5 h |
| C6 | 4, 12 | 0 | 5,5 h | 0 h | 0 | 17 h |

**Comprobaciones independientes**

- Tiempo: choferes 519,18 ms, vehículos 1,03 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (536 799 repartos completos revisados) y **ya había hallado uno mejor**. Solo cambia el espacio entre giras (índice 0,5389 a 0,5369, menor es más descanso).

  | Chofer | Programa: giras | Programa: sobresueldo + extras | Mejor hallado: giras | Mejor hallado: sobresueldo + extras |
  |---|---|---|---|---|
  | C1 | 6, 8 | 1 h | 2, 11, 15 | 4,5 h |
  | C2 | 3, 7, 16 | 2 h | 5, 10, 14 | 0 h |
  | C3 | 5, 10, 15 | 2,5 h | 6, 8 | 1 h |
  | C4 | 2, 11, 14 | 2 h | 4, 12 | 5,5 h |
  | C5 | 1, 9, 13 | 0 h | 1, 9, 13 | 0 h |
  | C6 | 4, 12 | 5,5 h | 3, 7, 16 | 2 h |

- Búsqueda independiente al azar durante 15 s (661 131 intentos) partiendo del resultado del programa: **encontró repartos mejores** (1 mejora). Solo cambia el espacio entre giras (índice 0,5389 a 0,5373, menor es más descanso).

  | Criterio | Programa | Mejor hallado |
  |---|---|---|
  | Giras movibles atendidas | 16 | 16 |
  | Horas que faltan para el 95 % | 146,6 | 146,6 |
  | Días con doble gira | 0 | 0 |
  | Desigualdad de extras (menor es mejor) | 0 | 0 |
  | Cercanía entre giras (menor es mejor) | 0,54 | 0,54 |

<a id="e8-d"></a>

### E8-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 16 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 16 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 1 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 4 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 5 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 6 | lun 4 08:00 | 12:00 | 1 | 3 |  |
| 7 | lun 4 08:00 | 12:00 | 1 | 3 |  |
| 8 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 9 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 10 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 11 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 12 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 13 | mar 5 08:00 | 12:00 | 1 | 3 |  |
| 14 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 15 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 16 | mar 5 08:00 | 12:00 | 4 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 4 | 4 |
| 2. Prioridad 1 con 5 o más | 2 | 2 |
| 3. Prioridad 2 | 1 | 1 |
| 4. Prioridad 3 | 6 | 5 |
| 5. Prioridad 4 | 3 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 12 |
| 6. Reacomodar | cambios probados: 72 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 193 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 6 927 472; combinaciones completas puntuadas: 257 473; ramas descartadas porque dejarían giras sin atender: 467 168; revisiones cortadas por tope de esfuerzo: 1 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=-  G2=C1  G3=C4  G4=C6  G5=C5  G6=C2  G7=C3  G8=-  G9=C2  G10=-  G11=C3  G12=C6  G13=C4  G14=C1  G15=C5  G16=- |
| 6. Después de reacomodar | G1=-  G2=C1  G3=C4  G4=C6  G5=C5  G6=C2  G7=C3  G8=-  G9=C2  G10=-  G11=C3  G12=C6  G13=C4  G14=C1  G15=C5  G16=- |
| 7. Después de la búsqueda | G1=-  G2=C1  G3=C4  G4=C6  G5=C5  G6=C2  G7=C3  G8=-  G9=C2  G10=-  G11=C3  G12=C6  G13=C4  G14=C1  G15=C5  G16=- |
| 8. Resultado | G1=-  G2=C1  G3=C4  G4=C6  G5=C5  G6=C2  G7=C3  G8=-  G9=C2  G10=-  G11=C3  G12=C6  G13=C4  G14=C1  G15=C5  G16=- |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G2 a C1
G6: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G6 a C2
G7: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G7 a C3
G13: en orden de preferencia [C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C4
pone G13 a C4
G5: en orden de preferencia [C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C5
pone G5 a C5
G12: en orden de preferencia [C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C5 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C4: se le cruza con otra gira] -> elige C6
pone G12 a C6
G14: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C5 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C1
pone G14 a C1
G3: en orden de preferencia [C4 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C6 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C4
pone G3 a C4
... y 16 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G3 de C4 a nadie, G8 de nadie a C4
rechaza G2 de C1 a C4, G3 de C4 a C1
rechaza G3 de C4 a C2, G6 de C2 a C4
rechaza G3 de C4 a C3, G7 de C3 a C4
rechaza G3 de C4 a C5, G5 de C5 a C4
rechaza G3 de C4 a C6, G4 de C6 a C4   (x2)
rechaza G4 de C6 a nadie, G8 de nadie a C6
rechaza G2 de C1 a C6, G4 de C6 a C1
rechaza G4 de C6 a C2, G6 de C2 a C6
rechaza G4 de C6 a C3, G7 de C3 a C6
rechaza G4 de C6 a C5, G5 de C5 a C6
rechaza G10 de nadie a C2, G9 de C2 a nadie
rechaza G14 de C1 a C2, G9 de C2 a C1
rechaza G11 de C3 a C2, G9 de C2 a C3
rechaza G13 de C4 a C2, G9 de C2 a C4
... y 64 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 257666, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G8 de nadie a C1 -> no válido
prueba G8 de nadie a C2 -> no válido
prueba G8 de nadie a C3 -> no válido
prueba G8 de nadie a C4 -> no válido
prueba G8 de nadie a C5 -> no válido
prueba G8 de nadie a C6 -> no válido
prueba G2 de C1 a nadie, G8 de nadie a C1 -> no mejora
prueba G6 de C2 a nadie, G8 de nadie a C2 -> no mejora
prueba G6 de C2 a nadie, G9 de C2 a nadie, G8 de nadie a C2 -> no mejora
prueba G7 de C3 a nadie, G8 de nadie a C3 -> no mejora
prueba G7 de C3 a nadie, G11 de C3 a nadie, G8 de nadie a C3 -> no mejora
prueba G3 de C4 a nadie, G8 de nadie a C4 -> no mejora
prueba G5 de C5 a nadie, G8 de nadie a C5 -> no mejora
prueba G5 de C5 a nadie, G15 de C5 a nadie, G8 de nadie a C5 -> no mejora
prueba G4 de C6 a nadie, G8 de nadie a C6 -> no mejora
prueba G1 de nadie a C1 -> no válido
... y 173 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C2 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C2 G16=- G9=C5 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C2 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C3 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C2 G12=C6 G13=C4 G14=C1 G15=C3 G16=- G9=C5 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C5 G12=C6 G13=C4 G14=C1 G15=C2 G16=- G9=C3 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=C6 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C5 G12=C6 G13=C4 G14=C1 G15=C3 G16=- G9=C2 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C2 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C2 G16=- G9=C5 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C2 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C3 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C2 G12=C6 G13=C4 G14=C1 G15=C3 G16=- G9=C5 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C5 G12=C6 G13=C4 G14=C1 G15=C2 G16=- G9=C3 -> no mejora
combinación G1=- G2=C1 G3=C4 G4=- G5=C5 G6=C2 G7=C3 G8=C6 G10=- G11=C5 G12=C6 G13=C4 G14=C1 G15=C3 G16=- G9=C2 -> no mejora
combinación G1=- G2=C1 G3=C6 G4=C4 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C2 -> no mejora
combinación G1=- G2=C1 G3=C6 G4=C4 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C3 G12=C6 G13=C4 G14=C1 G15=C2 G16=- G9=C5 -> no mejora
combinación G1=- G2=C1 G3=C6 G4=C4 G5=C5 G6=C2 G7=C3 G8=- G10=- G11=C2 G12=C6 G13=C4 G14=C1 G15=C5 G16=- G9=C3 -> no mejora
... y 257 458 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-03 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-04 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G14: recibe MIC-03 (intentos: 1)
   G3: recibe MIC-05 (intentos: 1)
   G4: recibe MIC-06 (intentos: 1)
   G9: recibe MIC-04 (intentos: 1)
   G11: recibe MIC-05 (intentos: 1)
   G15: recibe MIC-06 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 33 232 930 569 601
- Cambios probados al reacomodar: 72
- Repartos probados moviendo giras en la búsqueda: 193
- Repartos completos puntuados en la revisión de combinaciones: 257 473
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 12 de 16. Con vehículo: 12 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 6 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 2 | C1 | MIC-01 |  |
| 3 | C4 | MIC-05 |  |
| 4 | C6 | MIC-06 |  |
| 5 | C5 | MIC-04 |  |
| 6 | C2 | MIC-02 |  |
| 7 | C3 | MIC-03 |  |
| 8 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 6 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 9 | C2 | MIC-04 |  |
| 10 | - | - | El chofer C1 ya está asignado a la gira 14 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 11 | C3 | MIC-05 |  |
| 12 | C6 | MIC-02 |  |
| 13 | C4 | MIC-01 |  |
| 14 | C1 | MIC-03 |  |
| 15 | C5 | MIC-06 |  |
| 16 | - | - | El chofer C1 ya está asignado a la gira 14 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 14 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 6, 9 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 7, 11 | 0 | 0 h | 0 h | 0 | 20 h |
| C4 | 3, 13 | 0 | 0 h | 0 h | 0 | 20 h |
| C5 | 5, 15 | 0 | 0 h | 0 h | 0 | 20 h |
| C6 | 4, 12 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 630,84 ms, vehículos 0,44 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (803 250 repartos completos revisados), sin hallar nada mejor hasta ahí.
- Búsqueda independiente al azar durante 15 s (740 573 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e8-e"></a>

### E8-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 12 y vehículo a 12 de 16 filas. No garantiza haber revisado todo: gastó su tope de esfuerzo. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 16 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 11 09:00 | 13:00 | 4 | 6 |  |
| 2 | vie 8 08:00 | 11:00 | 2 | 7 |  |
| 3 | sáb 9 12:30 | 18:30 | 4 | 10 |  |
| 4 | jue 7 05:30 | 14:30 | 2 | 8 |  |
| 5 | lun 11 12:00 | 17:00 | 2 | 3 |  |
| 6 | lun 11 10:30 | 15:30 | 3 | 7 |  |
| 7 | lun 11 06:00 | 10:30 | 3 | 12 |  |
| 8 | vie 8 06:30 | 15:00 | 2 | 6 |  |
| 9 | sáb 9 10:00 | 18:30 | 4 | 9 |  |
| 10 | sáb 9 10:30 | lun 11 19:00 | 1 | 10 |  |
| 11 | vie 8 07:00 | 13:00 | 3 | 11 |  |
| 12 | lun 11 10:30 | 17:30 | 4 | 1 |  |
| 13 | lun 11 06:30 | 11:00 | 6 | 15 | Servicios Generales |
| 14 | dom 10 07:30 | mar 12 12:00 | 2 | 2 |  |
| 15 | jue 7 07:30 | 14:30 | 3 | 5 |  |
| 16 | jue 7 07:00 | 12:00 | 2 | 4 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 8 |
| 5. Repartir lo que queda | asignaciones hechas: 4 |
| 6. Reacomodar | cambios probados: 199; cambios aceptados: 3 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 192 |
| 7b. Búsqueda: revisión de TODAS las combinaciones | ramas descartadas porque rompen una regla: 1 774 037; combinaciones completas puntuadas: 499 809 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=- |
| 5. Primer reparto | G1=C5  G2=C3  G3=-  G4=C4  G5=C3  G6=C4  G7=C2  G8=C5  G9=-  G10=-  G11=C6  G12=C6  G13=C1  G14=-  G15=C1  G16=C2 |
| 6. Después de reacomodar | G1=C4  G2=C6  G3=-  G4=C4  G5=C5  G6=C3  G7=C2  G8=C5  G9=-  G10=-  G11=C3  G12=C6  G13=C1  G14=-  G15=C1  G16=C2 |
| 7. Después de la búsqueda | G1=C4  G2=C6  G3=-  G4=C4  G5=C5  G6=C3  G7=C2  G8=C5  G9=-  G10=-  G11=C3  G12=C6  G13=C1  G14=-  G15=C1  G16=C2 |
| 8. Resultado | G1=C4  G2=C6  G3=-  G4=C4  G5=C5  G6=C3  G7=C2  G8=C5  G9=-  G10=-  G11=C3  G12=C6  G13=C1  G14=-  G15=C1  G16=C2 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 1): C1 lleva 0 h, le sirven [G13] > C2 lleva 0 h, le sirven [G13] > C3 lleva 0 h, le sirven [G13] > C4 lleva 0 h, le sirven [G13] > C5 lleva 0 h, le sirven [G13] > C6 lleva 0 h, le sirven [G13]
pone G13 a C1
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G16,G5] > C3 lleva 0 h, le sirven [G16,G5] > C4 lleva 0 h, le sirven [G16,G5] > C5 lleva 0 h, le sirven [G16,G5] > C6 lleva 0 h, le sirven [G16,G5] > C1 lleva 1 h, le sirven [G16,G5]
pone G16 a C2
pone G5 a C3
turnos (prioridad interna 4): C4 lleva 0 h, le sirven [G4,G8] > C5 lleva 0 h, le sirven [G4,G8] > C6 lleva 0 h, le sirven [G4,G8] > C2 lleva 0,5 h, le sirven [G8] > C3 lleva 0,5 h, le sirven [G4,G8] > C1 lleva 1 h, le sirven [G4,G8]
pone G4 a C4
pone G8 a C5
turnos (prioridad interna 6): C6 lleva 0 h, le sirven [G11,G7] > C2 lleva 0,5 h, le sirven [G11,G7] > C3 lleva 0,5 h, le sirven [G11,G7] > C1 lleva 1 h, le sirven [G11] > C5 lleva 1 h, le sirven [G7] > C4 lleva 2 h, le sirven [G11,G7]
pone G11 a C6
pone G7 a C2
turnos (prioridad interna 7): C6 lleva 0,5 h, le sirven [G12] > C5 lleva 1 h, le sirven [G12] > C2 lleva 2 h, le sirven [G12] > C4 lleva 2 h, le sirven [G12]
pone G12 a C6
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G10: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: tendría extras sin el 95 % de sobresueldo; C5: tendría extras sin el 95 % de sobresueldo; C6: se le cruza con otra gira] -> queda sin chofer
G14: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: tendría extras sin el 95 % de sobresueldo; C5: tendría extras sin el 95 % de sobresueldo; C6: se le cruza con otra gira] -> queda sin chofer
G2: en orden de preferencia [C3 (día libre, extras 0 h, descanso 73 h, acumulado 0,5 h) > C1 (día libre, extras 0 h, descanso 67,5 h, acumulado 1 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 2 h) > C4 (día libre, extras 0 h, descanso 17,5 h, acumulado 2 h)] | descartados [C5: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C3
pone G2 a C3
G15: en orden de preferencia [C1 (día libre, extras 0 h, descanso 88 h, acumulado 1 h) > C3 (día libre, extras 0 h, descanso 17,5 h, acumulado 0,5 h) > C6 (día libre, extras 0 h, descanso 16,5 h, acumulado 1,5 h) > C5 (día libre, extras 0 h, descanso 16 h, acumulado 1 h)] | descartados [C2: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C1
pone G15 a C1
G6: en orden de preferencia [C4 (día libre, extras 0 h, descanso 92 h, acumulado 2 h) > C5 (día libre, extras 0 h, descanso 67,5 h, acumulado 1 h) > C2 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 2 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C4
pone G6 a C4
G3: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo; C5: tendría extras sin el 95 % de sobresueldo; C6: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G9: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo; C5: tendría extras sin el 95 % de sobresueldo; C6: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer   (x2)
G1: en orden de preferencia [C5 (día libre, extras 0 h, descanso 66 h, acumulado 1 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C6: se le cruza con otra gira] -> elige C5
pone G1 a C5
G10: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira] -> queda sin chofer
G14: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira] -> queda sin chofer
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C5 a C1, G13 de C1 a C5
rechaza G1 de C5 a C2, G7 de C2 a C5
ACEPTA G1 de C5 a C3, G5 de C3 a C5
rechaza G12 de C6 a C2
rechaza G12 de C6 a C1, G13 de C1 a C6
rechaza G12 de C6 a C2, G16 de C2 a C6
rechaza G12 de C6 a C2, G7 de C2 a C6
rechaza G1 de C3 a C6, G12 de C6 a C3
rechaza G12 de C6 a C4, G6 de C4 a C6
rechaza G12 de C6 a C5, G5 de C5 a C6
rechaza G15 de C1 a C3
rechaza G15 de C1 a C6
rechaza G15 de C1 a C5
rechaza G15 de C1 a C2, G16 de C2 a C1
rechaza G15 de C1 a C3, G2 de C3 a C1
rechaza G15 de C1 a C4, G4 de C4 a C1
... y 195 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500001, mejoras 0, revisó todo: no, llegó al tope: sí
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G10 de nadie a C1 -> no válido
prueba G10 de nadie a C2 -> no válido
prueba G10 de nadie a C3 -> no válido
prueba G10 de nadie a C4 -> no válido
prueba G10 de nadie a C5 -> no válido
prueba G10 de nadie a C6 -> no válido
prueba G13 de C1 a C5, G10 de nadie a C1 -> no válido
prueba G13 de C1 a C5, G15 de C1 a C3, G10 de nadie a C1 -> no válido
prueba G7 de C2 a C3, G10 de nadie a C2 -> no válido
prueba G7 de C2 a C3, G16 de C2 a C3, G10 de nadie a C2 -> no válido
prueba G6 de C3 a C2, G10 de nadie a C3 -> no válido
prueba G6 de C3 a C2, G11 de C3 a C1, G10 de nadie a C3 -> no válido
prueba G1 de C4 a nadie, G10 de nadie a C4 -> no válido
prueba G1 de C4 a nadie, G4 de C4 a C3, G10 de nadie a C4 -> no válido
prueba G5 de C5 a C1, G10 de nadie a C5 -> no válido
prueba G5 de C5 a C1, G8 de C5 a C1, G10 de nadie a C5 -> no válido
... y 172 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión de TODAS las combinaciones: detalle</summary>

```text
giras que se pueden mover en este momento: 16 (límite para revisar todo: 16)
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C1 G10=C2 G3=C3 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C1 G10=C2 G3=C4 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C1 G10=C2 G3=C5 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C1 G10=C2 G3=C6 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C1 G10=C2 G3=- G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C3 G10=C2 G3=C1 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C3 G10=C2 G3=C4 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C3 G10=C2 G3=C5 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C3 G10=C2 G3=C6 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C3 G10=C2 G3=- G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C4 G10=C2 G3=C1 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C4 G10=C2 G3=C3 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C4 G10=C2 G3=C5 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C4 G10=C2 G3=C6 G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
combinación G4=C4 G16=C2 G15=C1 G8=C5 G11=C3 G2=C6 G9=C4 G10=C2 G3=- G14=C3 G7=C4 G13=C1 G1=- G12=C6 G6=C4 G5=C5 -> no válida
... y 499 794 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G13: recibe MIC-01 (intentos: 1)
   G16: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G2: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G15: recibe MIC-03 (intentos: 1)
   G11: recibe MIC-03 (intentos: 1)
   G6: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
   G1: recibe MIC-04 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 33 232 930 569 601
- Cambios probados al reacomodar: 199
- Repartos probados moviendo giras en la búsqueda: 192
- Repartos completos puntuados en la revisión de combinaciones: 499 809
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 12 de 16. Con vehículo: 12 de 16.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C4 | MIC-04 |  |
| 2 | C6 | MIC-01 |  |
| 3 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 1 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 2 de 28 horas). (+4 motivos) |
| 4 | C4 | MIC-02 |  |
| 5 | C5 | MIC-01 |  |
| 6 | C3 | MIC-02 |  |
| 7 | C2 | MIC-02 |  |
| 8 | C5 | MIC-02 |  |
| 9 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 1 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 2 de 28 horas). (+4 motivos) |
| 10 | - | - | El chofer C1 ya está asignado a la gira 13 (del 11/05/2026 06:30 al 11/05/2026 11:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 11/05/2026 06:00 al 11/05/2026 10:30), que se cruza con las fechas de esta gira. (+4 motivos) |
| 11 | C3 | MIC-03 |  |
| 12 | C6 | MIC-03 |  |
| 13 | C1 | MIC-01 |  |
| 14 | - | - | El chofer C1 ya está asignado a la gira 13 (del 11/05/2026 06:30 al 11/05/2026 11:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 7 (del 11/05/2026 06:00 al 11/05/2026 10:30), que se cruza con las fechas de esta gira. (+4 motivos) |
| 15 | C1 | MIC-03 |  |
| 16 | C2 | MIC-01 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 15, 13 | 0 | 1 h | 0 h | 0 | 88 h |
| C2 | 16, 7 | 0 | 2 h | 0 h | 0 | 90 h |
| C3 | 11, 6 | 0 | 0,5 h | 0 h | 0 | 69,5 h |
| C4 | 4, 1 | 0 | 2 h | 0 h | 0 | 90,5 h |
| C5 | 8, 5 | 0 | 1,5 h | 0 h | 0 | 69 h |
| C6 | 2, 12 | 0 | 1 h | 0 h | 0 | 71,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 291,37 ms, vehículos 0,45 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 16; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (0 repartos completos revisados), sin hallar nada mejor hasta ahí.
- Búsqueda independiente al azar durante 15 s (592 100 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

## Escenario 9: 18 giras y 3 choferes

18 giras: pasa el umbral de 16. Ya no intenta revisar todo y revisa por parejas de choferes. En A, C y D igual llegó al mejor reparto. En B existe uno con horas más parejas, demostrado por fuerza bruta, y en E uno con mejor descanso.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E9-A](#e9-a) | Horarios iguales | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 192 | 207 | 6,3 ms | Óptimo comprobado |
| [E9-B](#e9-b) | Horarios y prioridades variados | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 1 024 | 832 | 46 ms | Hay uno mejor (horas parejas) |
| [E9-C](#e9-c) | Restricciones de vehículo | 3 | 18 | 18 / 18 de 18 | No (solo parejas) | 1 008 | 502 | 14 ms | Óptimo comprobado |
| [E9-D](#e9-d) | Faltan choferes | 3 | 18 | 14 / 14 de 18 | No (solo parejas) | 352 | 176 | 4,7 ms | Óptimo comprobado |
| [E9-E](#e9-e) | Mes mezclado | 3 | 18 | 14 / 14 de 18 | No (solo parejas) | 5 407 | 211 | 46 ms | Hay uno mejor (descanso) |

<a id="e9-a"></a>

### E9-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 18 y vehículo a 18 de 18 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 18 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 5 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 6 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 7 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 8 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 9 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 10 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 11 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 12 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 13 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 14 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 15 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 16 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 17 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 18 | lun 11 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 18 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 36 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 207 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 3; combinaciones completas puntuadas: 192; ramas descartadas porque rompen una regla: 378; ramas descartadas porque dejarían giras sin atender: 567 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=-  G17=-  G18=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3  G13=C1  G14=C2  G15=C3  G16=C1  G17=C2  G18=C3 |
| 6. Después de reacomodar | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3  G13=C1  G14=C2  G15=C3  G16=C1  G17=C2  G18=C3 |
| 7. Después de la búsqueda | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3  G13=C1  G14=C2  G15=C3  G16=C1  G17=C2  G18=C3 |
| 8. Resultado | G1=C1  G2=C2  G3=C3  G4=C1  G5=C2  G6=C3  G7=C1  G8=C2  G9=C3  G10=C1  G11=C2  G12=C3  G13=C1  G14=C2  G15=C3  G16=C1  G17=C2  G18=C3 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
turnos (prioridad interna 3): C1 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...] > C2 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...] > C3 lleva 0,5 h, le sirven [G4,G5,G6,G7,G8,G9,G10,G11,...]
pone G4 a C1
pone G5 a C2
pone G6 a C3
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C2 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...] > C3 lleva 1 h, le sirven [G7,G8,G9,G10,G11,G12,G13,G14,...]
pone G7 a C1
pone G8 a C2
pone G9 a C3
turnos (prioridad interna 3): C1 lleva 1,5 h, le sirven [G10,G11,G12,G13,G14,G15,G16,G17,...] > C2 lleva 1,5 h, le sirven [G10,G11,G12,G13,G14,G15,G16,G17,...] > C3 lleva 1,5 h, le sirven [G10,G11,G12,G13,G14,G15,G16,G17,...]
pone G10 a C1
pone G11 a C2
pone G12 a C3
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G2 de C2 a C3, G3 de C3 a C2   (x2)
rechaza G4 de C1 a C2, G5 de C2 a C1   (x2)
rechaza G4 de C1 a C3, G6 de C3 a C1   (x2)
rechaza G5 de C2 a C3, G6 de C3 a C2   (x2)
rechaza G7 de C1 a C2, G8 de C2 a C1   (x2)
rechaza G7 de C1 a C3, G9 de C3 a C1
rechaza G8 de C2 a C3, G9 de C3 a C2
... y 20 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 399, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G4 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G4 de C1 a nadie -> no mejora
prueba G4 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G4 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G4 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G4 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G16 de C1 a nadie -> no mejora
prueba G10 de C1 a nadie -> no mejora
... y 191 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 18 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 G13=C1 G14=C2 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 G13=C1 G14=C2 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 G13=C2 G14=C1 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C1 G11=C2 G12=C3 G13=C2 G14=C1 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C1 G12=C3 G13=C1 G14=C2 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C1 G12=C3 G13=C1 G14=C2 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C1 G12=C3 G13=C2 G14=C1 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C1 G8=C2 G9=C3 G10=C2 G11=C1 G12=C3 G13=C2 G14=C1 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C2 G12=C3 G13=C1 G14=C2 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C2 G12=C3 G13=C1 G14=C2 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C2 G12=C3 G13=C2 G14=C1 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C1 G11=C2 G12=C3 G13=C2 G14=C1 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C2 G11=C1 G12=C3 G13=C1 G14=C2 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C2 G11=C1 G12=C3 G13=C1 G14=C2 G15=C3 G16=C2 G17=C1 G18=C3 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C1 G5=C2 G6=C3 G7=C2 G8=C1 G9=C3 G10=C2 G11=C1 G12=C3 G13=C2 G14=C1 G15=C3 G16=C1 G17=C2 G18=C3 -> no mejora
... y 177 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G9: recibe MIC-03 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
   G13: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-02 (intentos: 1)
   G15: recibe MIC-03 (intentos: 1)
   G16: recibe MIC-01 (intentos: 1)
   ... 2 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 68 719 476 736
- Cambios probados al reacomodar: 36
- Repartos probados moviendo giras en la búsqueda: 207
- Repartos completos puntuados en la revisión de combinaciones: 192
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 18 de 18. Con vehículo: 18 de 18.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C2 | MIC-02 |  |
| 6 | C3 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C3 | MIC-03 |  |
| 10 | C1 | MIC-01 |  |
| 11 | C2 | MIC-02 |  |
| 12 | C3 | MIC-03 |  |
| 13 | C1 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |
| 15 | C3 | MIC-03 |  |
| 16 | C1 | MIC-01 |  |
| 17 | C2 | MIC-02 |  |
| 18 | C3 | MIC-03 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 4, 7, 10, 13, 16 | 0 | 3 h | 0 h | 0 | 19 h |
| C2 | 2, 5, 8, 11, 14, 17 | 0 | 3 h | 0 h | 0 | 19 h |
| C3 | 3, 6, 9, 12, 15, 18 | 0 | 3 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 6,3 ms, vehículos 0,44 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 18; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 46 656 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e9-b"></a>

### E9-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 18 y vehículo a 18 de 18 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente **sí encontró un reparto mejor**. El programa deja a los choferes con 9, 10 y 5 horas de sobresueldo y extras; existe un reparto con 6,5, 7,5 y 10, igual en todo lo anterior.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 18 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 12:30 | 17:30 | 2 | 3 |  |
| 2 | lun 4 10:30 | 14:00 | 2 | 3 |  |
| 3 | lun 4 12:30 | 16:30 | 2 | 3 |  |
| 4 | mar 5 07:00 | 13:00 | 4 | 3 |  |
| 5 | mar 5 11:30 | 16:30 | 4 | 3 |  |
| 6 | mar 5 11:30 | 20:30 | 4 | 3 |  |
| 7 | mié 6 11:00 | 20:00 | 3 | 3 |  |
| 8 | mié 6 06:00 | 14:00 | 4 | 3 |  |
| 9 | mié 6 05:00 | 08:30 | 2 | 3 |  |
| 10 | jue 7 10:00 | 14:30 | 4 | 3 |  |
| 11 | jue 7 05:30 | 14:30 | 2 | 3 |  |
| 12 | jue 7 10:00 | 17:00 | 2 | 3 |  |
| 13 | vie 8 12:30 | 17:00 | 4 | 3 |  |
| 14 | vie 8 11:30 | 20:00 | 3 | 3 |  |
| 15 | vie 8 11:30 | 18:00 | 4 | 3 |  |
| 16 | lun 11 12:00 | 18:00 | 2 | 3 |  |
| 17 | lun 11 06:00 | 11:00 | 4 | 3 |  |
| 18 | lun 11 09:30 | 13:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 13 |
| 5. Repartir lo que queda | asignaciones hechas: 5 |
| 6. Reacomodar | cambios probados: 75; cambios aceptados: 5 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 11 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 828 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 12; combinaciones completas puntuadas: 1 024; ramas descartadas porque rompen una regla: 2 616; ramas descartadas porque dejarían giras sin atender: 3 628; repartos probados con un movimiento: 4; mejoras aplicadas: 4 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=-  G17=-  G18=- |
| 5. Primer reparto | G1=C1  G2=C2  G3=C3  G4=C3  G5=C2  G6=C1  G7=C1  G8=C3  G9=C2  G10=C2  G11=C3  G12=C1  G13=C1  G14=C2  G15=C3  G16=C3  G17=C2  G18=C1 |
| 6. Después de reacomodar | G1=C3  G2=C2  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C2  G9=C3  G10=C2  G11=C3  G12=C1  G13=C1  G14=C3  G15=C2  G16=C3  G17=C1  G18=C2 |
| 7. Después de la búsqueda | G1=C3  G2=C2  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C1  G11=C2  G12=C3  G13=C3  G14=C2  G15=C1  G16=C2  G17=C3  G18=C1 |
| 8. Resultado | G1=C3  G2=C2  G3=C1  G4=C2  G5=C3  G6=C1  G7=C1  G8=C3  G9=C2  G10=C1  G11=C2  G12=C3  G13=C3  G14=C2  G15=C1  G16=C2  G17=C3  G18=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G9,G11,G12,G16] > C2 lleva 0 h, le sirven [G1,G9,G11,G12,G16] > C3 lleva 0 h, le sirven [G1,G9,G11,G12,G16]
pone G1 a C1
pone G9 a C2
pone G11 a C3
turnos (prioridad interna 3): C1 lleva 1 h, le sirven [G12,G16] > C3 lleva 2 h, le sirven [G16] > C2 lleva 2,5 h, le sirven [G12,G16]
pone G12 a C1
pone G16 a C3
turnos (prioridad interna 5): C1 lleva 1,5 h, le sirven [G7,G14] > C2 lleva 2,5 h, le sirven [G14] > C3 lleva 3,5 h, le sirven [G7,G14]
pone G7 a C1
pone G14 a C2
turnos (prioridad interna 7): C3 lleva 3,5 h, le sirven [G4,G6,G8,G13,G15,G17] > C1 lleva 5 h, le sirven [G4,G6,G13,G15,G17] > C2 lleva 6 h, le sirven [G4,G6,G17]
pone G4 a C3
pone G6 a C1
pone G17 a C2
turnos (prioridad interna 7): C3 lleva 4 h, le sirven [G8,G13,G15] > C1 lleva 9 h, le sirven [G13,G15]
pone G8 a C3
... y 3 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G2: en orden de preferencia [C2 (día libre, extras 0 h, descanso 39 h, acumulado 7,5 h) > C3 (día libre, extras 0 h, descanso 17 h, acumulado 7 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G2 a C2
G3: en orden de preferencia [C3 (día libre, extras 0 h, descanso 14,5 h, acumulado 7 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G3 a C3
G18: en orden de preferencia [C1 (día libre, extras 0 h, descanso 64,5 h, acumulado 9,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G18 a C1
G5: en orden de preferencia [C2 (día libre, extras 0 h, descanso 12,5 h, acumulado 7,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G5 a C2
G10: en orden de preferencia [C2 (día libre, extras 0 h, descanso 21 h, acumulado 7,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G10 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G4 de C3 a C1, G6 de C1 a C3
ACEPTA G4 de C3 a C2, G5 de C2 a C3
rechaza G5 de C3 a C1, G6 de C1 a C3   (x2)
rechaza G4 de C2 a C3, G5 de C3 a C2
rechaza G4 de C2 a C1, G6 de C1 a C2
rechaza G7 de C1 a C3, G8 de C3 a C1
ACEPTA G8 de C3 a C2, G9 de C2 a C3
rechaza G10 de C2 a C1, G12 de C1 a C2
rechaza G10 de C2 a C3, G11 de C3 a C2
rechaza G13 de C1 a C2, G14 de C2 a C1
rechaza G13 de C1 a C3, G15 de C3 a C1   (x2)
ACEPTA G14 de C2 a C3, G15 de C3 a C2
rechaza G17 de C2 a C3
ACEPTA G17 de C2 a C1, G18 de C1 a C2
... y 59 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1393, mejoras 4, revisó todo: no, llegó al tope: no
quita G12 a C1
quita G13 a C1
quita G17 a C1
quita G10 a C2
quita G8 a C2
quita G15 a C2
quita G18 a C2
quita G11 a C3
quita G16 a C3
quita G9 a C3
quita G14 a C3
pone G12 a C3
pone G13 a C3
pone G17 a C3
pone G10 a C1
... y 8 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G6 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G17 de C1 a C3 -> no mejora
prueba G6 de C1 a nadie, G12 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G6 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G17 de C1 a C3 -> no mejora
prueba G7 de C1 a nadie, G12 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G7 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G17 de C1 a C3 -> no mejora
prueba G17 de C1 a C3, G12 de C1 a nadie -> no mejora
prueba G17 de C1 a C3, G13 de C1 a nadie -> no mejora
prueba G17 de C1 a C3, G3 de C1 a nadie -> no mejora
prueba G12 de C1 a nadie -> no mejora
... y 812 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 18 (límite para revisar todo: 16)
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C1 G18=C2 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C2 G7=C1 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C2 G5=C3 G6=C1 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C1 G13=C2 G17=C2 G18=C1 G16=C3 -> no mejora
combinación G2=C2 G1=C3 G3=C1 G4=C1 G5=C3 G6=C2 G9=C3 G8=C1 G7=C2 G11=C3 G10=C2 G12=C1 G14=C3 G15=C2 G13=C1 G17=C2 G18=C1 G16=C3 -> no mejora
... y 1 016 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G16: recibe MIC-01 (intentos: 1)
   G18: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-03 (intentos: 1)
   G8: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-03 (intentos: 1)
   G13: recibe MIC-02 (intentos: 1)
   ... 2 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 68 719 476 736
- Cambios probados al reacomodar: 75
- Repartos probados moviendo giras en la búsqueda: 832
- Repartos completos puntuados en la revisión de combinaciones: 1 024
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 18 de 18. Con vehículo: 18 de 18.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C1 | MIC-03 |  |
| 4 | C2 | MIC-01 |  |
| 5 | C3 | MIC-02 |  |
| 6 | C1 | MIC-03 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C3 | MIC-02 |  |
| 9 | C2 | MIC-01 |  |
| 10 | C1 | MIC-03 |  |
| 11 | C2 | MIC-01 |  |
| 12 | C3 | MIC-02 |  |
| 13 | C3 | MIC-02 |  |
| 14 | C2 | MIC-01 |  |
| 15 | C1 | MIC-03 |  |
| 16 | C2 | MIC-01 |  |
| 17 | C3 | MIC-01 |  |
| 18 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 6, 7, 10, 15, 18 | 0 | 9 h | 0 h | 0 | 14 h |
| C2 | 2, 4, 9, 11, 14, 16 | 0 | 10 h | 0 h | 0 | 16 h |
| C3 | 1, 5, 8, 12, 13, 17 | 0 | 5 h | 0 h | 0 | 13,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 46,04 ms, vehículos 1,94 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 18; fijas por regla: 0.
- Fuerza bruta independiente (terminó): **existe un reparto mejor** que el del programa. Solo cambia el equilibrio de horas (índice 206 a 198,5, menor es más parejo).

  | Chofer | Programa: giras | Programa: sobresueldo + extras | Mejor hallado: giras | Mejor hallado: sobresueldo + extras |
  |---|---|---|---|---|
  | C1 | 3, 6, 7, 10, 15, 18 | 9 h | 2, 4, 9, 11, 15, 18 | 6,5 h |
  | C2 | 2, 4, 9, 11, 14, 16 | 10 h | 1, 5, 8, 10, 14, 16 | 7,5 h |
  | C3 | 1, 5, 8, 12, 13, 17 | 5 h | 3, 6, 7, 12, 13, 17 | 10 h |

<a id="e9-c"></a>

### E9-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 18 y vehículo a 18 de 18 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 18 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 11:30 | 18:30 | 4 | 3 |  |
| 2 | lun 4 08:00 | 17:00 | 4 | 3 |  |
| 3 | lun 4 09:00 | 17:00 | 4 | 3 |  |
| 4 | mar 5 05:00 | 09:00 | 2 | 3 | ya trae MIC-01 |
| 5 | mar 5 12:30 | 19:30 | 4 | 3 | ya trae MIC-04 |
| 6 | mar 5 07:00 | 13:30 | 3 | 3 | ya trae SED-02 |
| 7 | mié 6 06:00 | 09:00 | 4 | 3 | ya trae MIC-01 |
| 8 | mié 6 11:30 | 19:00 | 2 | 3 |  |
| 9 | mié 6 07:30 | 12:00 | 2 | 3 |  |
| 10 | jue 7 10:00 | 18:30 | 2 | 3 |  |
| 11 | jue 7 11:00 | 15:30 | 3 | 3 |  |
| 12 | jue 7 07:00 | 13:00 | 2 | 3 |  |
| 13 | vie 8 05:30 | 11:00 | 2 | 3 | ya trae MIC-04 |
| 14 | vie 8 06:30 | 12:00 | 4 | 3 |  |
| 15 | vie 8 12:30 | 17:30 | 4 | 3 |  |
| 16 | lun 11 08:00 | 13:30 | 4 | 3 |  |
| 17 | lun 11 11:30 | 19:30 | 2 | 3 |  |
| 18 | lun 11 06:00 | 13:00 | 4 | 3 | ya trae MIC-04 |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 15 |
| 5. Repartir lo que queda | asignaciones hechas: 3 |
| 6. Reacomodar | cambios probados: 78; cambios aceptados: 7 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 8 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 500 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 9; combinaciones completas puntuadas: 1 008; ramas descartadas porque rompen una regla: 1 722; ramas descartadas porque dejarían giras sin atender: 2 884; repartos probados con un movimiento: 2; mejoras aplicadas: 2 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=-  G17=-  G18=- |
| 5. Primer reparto | G1=C2  G2=C3  G3=C1  G4=C1  G5=C3  G6=C2  G7=C1  G8=C2  G9=C3  G10=C3  G11=C1  G12=C2  G13=C3  G14=C2  G15=C2  G16=C2  G17=C1  G18=C3 |
| 6. Después de reacomodar | G1=C3  G2=C2  G3=C1  G4=C1  G5=C3  G6=C2  G7=C1  G8=C3  G9=C2  G10=C1  G11=C3  G12=C2  G13=C3  G14=C2  G15=C1  G16=C2  G17=C1  G18=C3 |
| 7. Después de la búsqueda | G1=C3  G2=C2  G3=C1  G4=C1  G5=C3  G6=C2  G7=C1  G8=C3  G9=C2  G10=C2  G11=C3  G12=C1  G13=C1  G14=C3  G15=C2  G16=C3  G17=C2  G18=C1 |
| 8. Resultado | G1=C3  G2=C2  G3=C1  G4=C1  G5=C3  G6=C2  G7=C1  G8=C3  G9=C2  G10=C2  G11=C3  G12=C1  G13=C1  G14=C3  G15=C2  G16=C3  G17=C2  G18=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G8,G10,G12,G17] > C1 lleva 0 h, le sirven [G4,G8,G10,G12,G13,G17] > C3 lleva 0 h, le sirven [G4,G8,G10,G12,G13,G17]
pone G8 a C2
pone G4 a C1
pone G10 a C3
turnos (prioridad interna 3): C3 lleva 2 h, le sirven [G13,G17] > C2 lleva 2,5 h, le sirven [G12,G17] > C1 lleva 2,5 h, le sirven [G12,G13,G17]
pone G13 a C3
pone G12 a C2
pone G17 a C1
turnos (prioridad interna 5): C2 lleva 3 h, le sirven [G6]
pone G6 a C2
turnos (prioridad interna 7): C2 lleva 3,5 h, le sirven [G1,G2,G3,G14,G15] > C3 lleva 4 h, le sirven [G1,G2,G3,G5,G7,G15,G18] > C1 lleva 5,5 h, le sirven [G1,G2,G3,G5,G7,G14,G15]
pone G1 a C2
pone G2 a C3
pone G3 a C1
turnos (prioridad interna 7): C3 lleva 4,5 h, le sirven [G5,G7,G15,G18] > C2 lleva 5,5 h, le sirven [G14,G15] > C1 lleva 6 h, le sirven [G5,G7,G14,G15]
pone G5 a C3
... y 5 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G9: en orden de preferencia [C3 (día libre, extras 0 h, descanso 12 h, acumulado 9 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G9 a C3
G11: en orden de preferencia [C1 (día libre, extras 0 h, descanso 26 h, acumulado 7,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G11 a C1
G16: en orden de preferencia [C2 (día libre, extras 0 h, descanso 62,5 h, acumulado 7,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G16 a C2
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C2 a C1, G3 de C1 a C2
ACEPTA G1 de C2 a C3, G2 de C3 a C2
rechaza G2 de C2 a C1, G3 de C1 a C2   (x2)
rechaza G1 de C3 a C2, G2 de C2 a C3
rechaza G1 de C3 a C1, G3 de C1 a C3
rechaza G5 de C3 a C1
rechaza G4 de C1 a C3, G5 de C3 a C1
rechaza G7 de C1 a C3, G9 de C3 a C1
ACEPTA G14 de C2 a C1
rechaza G15 de C2 a C3
rechaza G15 de C2 a C1
ACEPTA G14 de C1 a C2, G15 de C2 a C1
rechaza G16 de C2 a C1, G17 de C1 a C2
rechaza G17 de C1 a C3, G18 de C3 a C1
ACEPTA G11 de C1 a C2, G12 de C2 a C1
... y 62 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 1016, mejoras 2, revisó todo: no, llegó al tope: no
quita G17 a C1
quita G15 a C1
quita G10 a C1
quita G16 a C2
quita G14 a C2
quita G12 a C2
quita G13 a C3
quita G18 a C3
pone G17 a C2
pone G15 a C2
pone G10 a C2
pone G16 a C3
pone G14 a C3
pone G12 a C1
pone G13 a C1
... y 2 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G17 de C1 a nadie -> no mejora
prueba G17 de C1 a nadie, G4 de C1 a C3 -> no mejora
prueba G17 de C1 a nadie, G10 de C1 a nadie -> no mejora
prueba G17 de C1 a nadie, G7 de C1 a C3 -> no mejora
prueba G17 de C1 a nadie, G15 de C1 a C2 -> no mejora
prueba G17 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G4 de C1 a C3 -> no mejora
prueba G4 de C1 a C3, G10 de C1 a nadie -> no mejora
prueba G4 de C1 a C3, G7 de C1 a C3 -> no mejora
prueba G4 de C1 a C3, G15 de C1 a C2 -> no mejora
prueba G4 de C1 a C3, G3 de C1 a nadie -> no mejora
prueba G10 de C1 a nadie -> no mejora
prueba G10 de C1 a nadie, G7 de C1 a C3 -> no mejora
prueba G10 de C1 a nadie, G15 de C1 a C2 -> no mejora
prueba G10 de C1 a nadie, G3 de C1 a nadie -> no mejora
prueba G7 de C1 a C3 -> no mejora
... y 484 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 18 (límite para revisar todo: 16)
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C1 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C2 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C1 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C2 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C1 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C2 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C1 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C2 G18=C3 G16=C2 G17=C1 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C1 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C2 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C1 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C2 G3=C1 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C2 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C1 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C2 G15=C2 G18=C3 G16=C1 G17=C2 -> no mejora
combinación G2=C1 G3=C2 G1=C3 G4=C1 G6=C2 G5=C3 G7=C1 G9=C2 G8=C3 G12=C2 G10=C1 G11=C3 G13=C3 G14=C1 G15=C1 G18=C3 G16=C1 G17=C2 -> no mejora
... y 997 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G8: recibe MIC-01 (intentos: 1)
   G9: recibe SED-02 (intentos: 1)
   G10: recibe SED-02 (intentos: 1)
   G12: recibe SED-03 (intentos: 1)
   G17: recibe SED-02 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe SED-02 (intentos: 1)
   G3: recibe SED-03 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G15: recibe SED-02 (intentos: 1)
   G16: recibe MIC-01 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 68 719 476 736
- Cambios probados al reacomodar: 78
- Repartos probados moviendo giras en la búsqueda: 502
- Repartos completos puntuados en la revisión de combinaciones: 1 008
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 18 de 18. Con vehículo: 18 de 18.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-01 |  |
| 2 | C2 | SED-02 |  |
| 3 | C1 | SED-03 |  |
| 4 | C1 | MIC-01 |  |
| 5 | C3 | MIC-04 |  |
| 6 | C2 | SED-02 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C3 | MIC-01 |  |
| 9 | C2 | SED-02 |  |
| 10 | C2 | SED-02 |  |
| 11 | C3 | MIC-01 |  |
| 12 | C1 | SED-03 |  |
| 13 | C1 | MIC-04 |  |
| 14 | C3 | MIC-01 |  |
| 15 | C2 | SED-02 |  |
| 16 | C3 | MIC-01 |  |
| 17 | C2 | SED-02 |  |
| 18 | C1 | MIC-04 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 3, 4, 7, 12, 13, 18 | 0 | 8,5 h | 0 h | 0 | 12 h |
| C2 | 2, 6, 9, 10, 15, 17 | 0 | 7 h | 0 h | 0 | 14 h |
| C3 | 1, 5, 8, 11, 14, 16 | 0 | 8,5 h | 0 h | 0 | 15 h |

**Comprobaciones independientes**

- Tiempo: choferes 14,03 ms, vehículos 0,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 18; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 69 120 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e9-d"></a>

### E9-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 14 y vehículo a 14 de 18 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La fuerza bruta independiente no encontró ningún reparto mejor.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 18 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 4 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 5 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 6 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 7 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 8 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 9 | mié 6 08:00 | 12:00 | 3 | 3 |  |
| 10 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 11 | mié 6 08:00 | 12:00 | 1 | 3 |  |
| 12 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 13 | jue 7 08:00 | 12:00 | 1 | 10 |  |
| 14 | jue 7 08:00 | 12:00 | 1 | 3 |  |
| 15 | jue 7 08:00 | 12:00 | 1 | 3 |  |
| 16 | jue 7 08:00 | 12:00 | 4 | 3 |  |
| 17 | vie 8 08:00 | 12:00 | 2 | 3 |  |
| 18 | vie 8 08:00 | 12:00 | 4 | 3 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 3 | 3 |
| 2. Prioridad 1 con 5 o más | 2 | 2 |
| 3. Prioridad 2 | 4 | 4 |
| 4. Prioridad 3 | 5 | 3 |
| 5. Prioridad 4 | 4 | 2 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 14 |
| 6. Reacomodar | cambios probados: 40 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 176 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 3; ramas descartadas porque rompen una regla: 3 038; combinaciones completas puntuadas: 352; ramas descartadas porque dejarían giras sin atender: 763 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=-  G17=-  G18=- |
| 5. Primer reparto | G1=C2  G2=C1  G3=C3  G4=-  G5=C1  G6=C2  G7=C3  G8=-  G9=-  G10=C2  G11=C1  G12=C3  G13=C1  G14=C2  G15=C3  G16=-  G17=C1  G18=C2 |
| 6. Después de reacomodar | G1=C2  G2=C1  G3=C3  G4=-  G5=C1  G6=C2  G7=C3  G8=-  G9=-  G10=C2  G11=C1  G12=C3  G13=C1  G14=C2  G15=C3  G16=-  G17=C1  G18=C2 |
| 7. Después de la búsqueda | G1=C2  G2=C1  G3=C3  G4=-  G5=C1  G6=C2  G7=C3  G8=-  G9=-  G10=C2  G11=C1  G12=C3  G13=C1  G14=C2  G15=C3  G16=-  G17=C1  G18=C2 |
| 8. Resultado | G1=C2  G2=C1  G3=C3  G4=-  G5=C1  G6=C2  G7=C3  G8=-  G9=-  G10=C2  G11=C1  G12=C3  G13=C1  G14=C2  G15=C3  G16=-  G17=C1  G18=C2 |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G11: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G11 a C1
G14: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G14 a C2
G15: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C3
pone G15 a C3
G6: en orden de preferencia [C2 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G6 a C2
G13: en orden de preferencia [C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G13 a C1
G3: en orden de preferencia [C3 (día libre, extras 0 h, descanso 68 h, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 44 h, acumulado 0 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C3
pone G3 a C3
G10: en orden de preferencia [C2 (día libre, extras 0 h, descanso 20 h, acumulado 0 h) > C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C2
pone G10 a C2
G12: en orden de preferencia [C3 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G12 a C3
... y 20 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C2 a nadie, G4 de nadie a C2
rechaza G1 de C2 a C1, G2 de C1 a C2   (x2)
rechaza G1 de C2 a C3, G3 de C3 a C2
rechaza G18 de C2 a C3
rechaza G17 de C1 a C2, G18 de C2 a C1
rechaza G2 de C1 a nadie, G4 de nadie a C1
rechaza G2 de C1 a C3, G3 de C3 a C1   (x2)
rechaza G5 de C1 a nadie, G8 de nadie a C1
rechaza G5 de C1 a C2, G6 de C2 a C1
rechaza G5 de C1 a C3, G7 de C3 a C1   (x2)
rechaza G7 de C3 a nadie, G8 de nadie a C3
rechaza G6 de C2 a C3, G7 de C3 a C2
rechaza G3 de C3 a nadie, G4 de nadie a C3
... y 32 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 528, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G8 de nadie a C1 -> no válido
prueba G8 de nadie a C2 -> no válido
prueba G8 de nadie a C3 -> no válido
prueba G5 de C1 a nadie, G8 de nadie a C1 -> no mejora
prueba G5 de C1 a nadie, G2 de C1 a nadie, G8 de nadie a C1 -> no mejora
prueba G6 de C2 a nadie, G8 de nadie a C2 -> no mejora
prueba G6 de C2 a nadie, G1 de C2 a nadie, G8 de nadie a C2 -> no mejora
prueba G6 de C2 a nadie, G1 de C2 a nadie, G18 de C2 a C3, G8 de nadie a C2 -> no mejora
prueba G6 de C2 a nadie, G18 de C2 a C3, G8 de nadie a C2 -> no mejora
prueba G7 de C3 a nadie, G8 de nadie a C3 -> no mejora
prueba G9 de nadie a C1 -> no válido
prueba G9 de nadie a C2 -> no válido
prueba G9 de nadie a C3 -> no válido
prueba G11 de C1 a nadie, G9 de nadie a C1 -> no mejora
prueba G11 de C1 a nadie, G2 de C1 a nadie, G9 de nadie a C1 -> no mejora
prueba G11 de C1 a nadie, G2 de C1 a nadie, G5 de C1 a nadie, G9 de nadie a C1 -> no mejora
... y 156 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 18 (límite para revisar todo: 16)
combinación G1=C2 G2=C1 G3=C3 G4=- G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=- G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=- G2=C2 G3=C3 G4=C1 G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=- G2=C2 G3=C3 G4=C1 G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C1 G18=C2 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=- G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=C2 G2=C1 G3=C3 G4=- G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=- G2=C1 G3=C3 G4=C2 G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=- G2=C2 G3=C3 G4=C1 G5=C1 G6=C2 G7=C3 G8=- G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=- G5=- G6=C2 G7=C3 G8=C1 G10=C2 G11=C1 G12=C3 G9=- G13=C1 G14=C2 G15=C3 G16=- G17=C2 G18=C1 -> no mejora
... y 337 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G11: recibe MIC-01 (intentos: 1)
   G14: recibe MIC-01 (intentos: 1)
   G15: recibe MIC-02 (intentos: 1)
   G6: recibe MIC-01 (intentos: 1)
   G13: recibe MIC-03 (intentos: 1)
   G3: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G12: recibe MIC-03 (intentos: 1)
   G17: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-02 (intentos: 1)
   G7: recibe MIC-03 (intentos: 1)
   G1: recibe MIC-03 (intentos: 1)
   G18: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 68 719 476 736
- Cambios probados al reacomodar: 40
- Repartos probados moviendo giras en la búsqueda: 176
- Repartos completos puntuados en la revisión de combinaciones: 352
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 14 de 18. Con vehículo: 14 de 18.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C2 | MIC-03 |  |
| 2 | C1 | MIC-02 |  |
| 3 | C3 | MIC-01 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 2 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 1 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 5 | C1 | MIC-02 |  |
| 6 | C2 | MIC-01 |  |
| 7 | C3 | MIC-03 |  |
| 8 | - | - | El chofer C1 ya está asignado a la gira 5 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 6 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 9 | - | - | El chofer C1 ya está asignado a la gira 11 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 10 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 10 | C2 | MIC-02 |  |
| 11 | C1 | MIC-01 |  |
| 12 | C3 | MIC-03 |  |
| 13 | C1 | MIC-03 |  |
| 14 | C2 | MIC-01 |  |
| 15 | C3 | MIC-02 |  |
| 16 | - | - | El chofer C1 ya está asignado a la gira 13 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 14 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. (+1 motivos) |
| 17 | C1 | MIC-01 |  |
| 18 | C2 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 5, 11, 13, 17 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 1, 6, 10, 14, 18 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 3, 7, 12, 15 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 4,65 ms, vehículos 0,32 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 18; fijas por regla: 0.
- Fuerza bruta independiente (terminó; revisó 46 656 repartos que podían igualar o superar al del programa): **no existe ninguno mejor**.

<a id="e9-e"></a>

### E9-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 14 y vehículo a 14 de 18 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente **sí encontró un reparto mejor**.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 3 choferes, 18 giras, 4 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15).

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | mié 13 12:30 | 17:00 | 1 | 10 |  |
| 2 | mié 13 05:30 | 08:30 | 6 | 14 |  |
| 3 | lun 11 05:30 | 10:00 | 3 | 12 |  |
| 4 | vie 8 07:00 | 14:30 | 1 | 15 |  |
| 5 | mié 13 09:30 | 16:00 | 2 | 7 |  |
| 6 | sáb 9 10:00 | 16:30 | 2 | 11 |  |
| 7 | lun 11 09:00 | 13:30 | 1 | 14 |  |
| 8 | mar 12 12:30 | 15:30 | 4 | 7 |  |
| 9 | jue 7 09:00 | 12:30 | 3 | 11 |  |
| 10 | jue 14 07:00 | 12:00 | 4 | 4 |  |
| 11 | lun 11 09:30 | 15:00 | 4 | 6 |  |
| 12 | lun 11 11:30 | 18:00 | 1 | 8 |  |
| 13 | sáb 9 06:30 | 10:30 | 2 | 7 |  |
| 14 | mié 13 07:30 | 13:30 | 7 | 11 | Servicios Generales |
| 15 | dom 10 11:00 | 18:30 | 3 | 1 |  |
| 16 | dom 10 05:30 | 10:30 | 3 | 2 |  |
| 17 | mar 12 10:30 | 16:00 | 4 | 8 |  |
| 18 | vie 8 05:30 | 09:00 | 2 | 12 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 7 |
| 5. Repartir lo que queda | asignaciones hechas: 6 |
| 6. Reacomodar | cambios probados: 77; cambios aceptados: 10 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 211 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 3; ramas descartadas porque rompen una regla: 1 733; combinaciones completas puntuadas: 5 407; revisiones cortadas por tope de esfuerzo: 3 |
| 8. Último rescate de prioridad 1 | nada que hacer |

**Cómo va quedando el reparto**

| Momento | Reparto |
|---|---|
| 0. Lo que ya venía puesto | G1=-  G2=-  G3=-  G4=-  G5=-  G6=-  G7=-  G8=-  G9=-  G10=-  G11=-  G12=-  G13=-  G14=-  G15=-  G16=-  G17=-  G18=- |
| 5. Primer reparto | G1=C3  G2=C2  G3=C1  G4=C1  G5=C2  G6=-  G7=C3  G8=C3  G9=C2  G10=C2  G11=-  G12=C2  G13=-  G14=C1  G15=-  G16=-  G17=C1  G18=C3 |
| 6. Después de reacomodar | G1=C3  G2=C3  G3=C2  G4=C3  G5=C2  G6=-  G7=C1  G8=C2  G9=C2  G10=C1  G11=C3  G12=C2  G13=-  G14=C1  G15=-  G16=-  G17=C1  G18=C1 |
| 7. Después de la búsqueda | G1=C3  G2=C3  G3=C2  G4=C3  G5=C2  G6=-  G7=C1  G8=C2  G9=C2  G10=C1  G11=C3  G12=C2  G13=-  G14=C1  G15=-  G16=-  G17=C1  G18=C1 |
| 8. Resultado | G1=C3  G2=C3  G3=C2  G4=C3  G5=C2  G6=-  G7=C1  G8=C2  G9=C2  G10=C1  G11=C3  G12=C2  G13=-  G14=C1  G15=-  G16=-  G17=C1  G18=C1 |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 2): C1 lleva 0 h, le sirven [G4,G12,G1] > C2 lleva 0 h, le sirven [G4,G12,G1] > C3 lleva 0 h, le sirven [G4,G12,G1]
pone G4 a C1
pone G12 a C2
pone G1 a C3
turnos (prioridad interna 4): C3 lleva 0,5 h, le sirven [G18] > C2 lleva 1,5 h, le sirven [G18]
pone G18 a C3
turnos (prioridad interna 6): C1 lleva 0,5 h, le sirven [G3] > C2 lleva 1,5 h, le sirven [G3] > C3 lleva 2,5 h, le sirven [G3]
pone G3 a C1
turnos (prioridad interna 7): C2 lleva 1,5 h, le sirven [G10] > C1 lleva 2,5 h, le sirven [G10] > C3 lleva 2,5 h, le sirven [G10]
pone G10 a C2
turnos (prioridad interna 12): C2 lleva 2 h, le sirven [G2] > C1 lleva 2,5 h, le sirven [G2] > C3 lleva 2,5 h, le sirven [G2]
pone G2 a C2
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G14: en orden de preferencia [C1 (día libre, extras 0 h, descanso 45,5 h, acumulado 2,5 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C1
pone G14 a C1
G7: en orden de preferencia [C3 (día libre, extras 0 h, descanso 47 h, acumulado 2,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira] -> elige C3
pone G7 a C3
G6: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G13: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G5: en orden de preferencia [C2 (ya trabaja ese día, extras 0 h, descanso 1 h, acumulado 4 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C2
pone G5 a C2
G15: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G16: en orden de preferencia [] | descartados [C1: tendría extras sin el 95 % de sobresueldo; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G9: en orden de preferencia [C2 (día libre, extras 0 h, descanso 95 h, acumulado 4 h) > C1 (día libre, extras 0 h, descanso 18,5 h, acumulado 2,5 h) > C3 (día libre, extras 0 h, descanso 17 h, acumulado 2,5 h)] -> elige C2
pone G9 a C2
G11: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> queda sin chofer
G8: en orden de preferencia [C3 (día libre, extras 0 h, descanso 21 h, acumulado 2,5 h) > C1 (día libre, extras 0 h, descanso 16 h, acumulado 2,5 h) > C2 (día libre, extras 0 h, descanso 14 h, acumulado 4 h)] -> elige C3
pone G8 a C3
G17: en orden de preferencia [C1 (día libre, extras 0 h, descanso 15,5 h, acumulado 2,5 h) > C2 (día libre, extras 0 h, descanso 13,5 h, acumulado 4 h)] | descartados [C3: se le cruza con otra gira] -> elige C1
... y 6 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G2 de C2 a C3
ACEPTA G8 de C3 a C2
rechaza G17 de C1 a C3
rechaza G17 de C1 a C2, G8 de C2 a C1
ACEPTA G10 de C2 a C1
rechaza G9 de C2 a C1
rechaza G9 de C2 a C3
ACEPTA G4 de C1 a C2, G9 de C2 a C1
ACEPTA G11 de nadie a C1, G3 de C1 a C2
rechaza G18 de C3 a C1
ACEPTA G18 de C3 a C1, G9 de C1 a C3
rechaza G14 de C1 a C2, G5 de C2 a C1
rechaza G1 de C3 a C2, G5 de C2 a C3
rechaza G4 de C2 a C3
ACEPTA G18 de C1 a C2, G4 de C2 a C1
ACEPTA G11 de C1 a C3, G7 de C3 a C1
... y 77 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 5618, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G13 de nadie a C1 -> no válido
prueba G13 de nadie a C2 -> no válido
prueba G13 de nadie a C3 -> no válido
prueba G18 de C1 a C2, G13 de nadie a C1 -> no válido
prueba G18 de C1 a C2, G10 de C1 a C2, G13 de nadie a C1 -> no válido
prueba G18 de C1 a C2, G17 de C1 a C3, G13 de nadie a C1 -> no válido
prueba G10 de C1 a C2, G13 de nadie a C1 -> no válido
prueba G10 de C1 a C2, G17 de C1 a C3, G13 de nadie a C1 -> no válido
prueba G17 de C1 a C3, G13 de nadie a C1 -> no válido
prueba G3 de C2 a nadie, G13 de nadie a C2 -> no válido
prueba G3 de C2 a nadie, G9 de C2 a C1, G13 de nadie a C2 -> no válido
prueba G3 de C2 a nadie, G8 de C2 a C3, G13 de nadie a C2 -> no válido
prueba G3 de C2 a nadie, G5 de C2 a nadie, G13 de nadie a C2 -> no válido
prueba G9 de C2 a C1, G13 de nadie a C2 -> no válido
prueba G9 de C2 a C1, G8 de C2 a C3, G13 de nadie a C2 -> no válido
prueba G9 de C2 a C1, G5 de C2 a nadie, G13 de nadie a C2 -> no válido
... y 191 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 18 (límite para revisar todo: 16)
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C1 G8=C2 G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C1 G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C2 G8=C1 G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C2 G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=C2 G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=C1 G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C1 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C1 G8=C2 G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C1 G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C2 G8=C1 G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C2 G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=C2 G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=C1 G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=- G8=- G2=C3 G14=C1 G5=C2 G1=C3 G10=C2 -> no válida
combinación G9=C2 G18=C1 G4=C3 G13=C1 G6=C2 G16=C1 G15=C2 G3=C2 G7=C1 G11=C3 G12=C2 G17=C1 G8=C2 G2=C3 G14=C1 G5=C2 G1=C3 G10=- -> no válida
... y 5 392 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G14: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-01 (intentos: 1)
   G7: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-02 (intentos: 1)
   G1: recibe MIC-02 (intentos: 1)
   G18: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G9: recibe MIC-01 (intentos: 1)
   G3: recibe MIC-02 (intentos: 1)
   G10: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-03 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G17: recibe MIC-02 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): 68 719 476 736
- Cambios probados al reacomodar: 77
- Repartos probados moviendo giras en la búsqueda: 211
- Repartos completos puntuados en la revisión de combinaciones: 5 407
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 14 de 18. Con vehículo: 14 de 18.

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-02 |  |
| 2 | C3 | MIC-02 |  |
| 3 | C2 | MIC-02 |  |
| 4 | C3 | MIC-01 |  |
| 5 | C2 | MIC-03 |  |
| 6 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 3.5 de 28 horas). (+1 motivos) |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-01 |  |
| 9 | C2 | MIC-01 |  |
| 10 | C1 | MIC-01 |  |
| 11 | C3 | MIC-03 |  |
| 12 | C2 | MIC-02 |  |
| 13 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 3.5 de 28 horas). (+1 motivos) |
| 14 | C1 | MIC-01 |  |
| 15 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 3.5 de 28 horas). (+1 motivos) |
| 16 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 2.5 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 3.5 de 28 horas). (+1 motivos) |
| 17 | C1 | MIC-02 |  |
| 18 | C1 | MIC-02 |  |

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 18, 7, 17, 14, 10 | 0 | 2,5 h | 0 h | 0 | 15,5 h |
| C2 | 9, 3, 12, 8, 5 | 1 | 3,5 h | 0 h | 0 | 1,5 h |
| C3 | 4, 11, 2, 1 | 1 | 3 h | 0 h | 0 | 4 h |

**Comprobaciones independientes**

- Tiempo: choferes 46,2 ms, vehículos 1,35 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 18; fijas por regla: 0.
- Fuerza bruta independiente: no terminó en 40 s (216 repartos completos revisados) y **ya había hallado uno mejor**. Solo cambia el espacio entre giras (índice 0,9289 a 0,9241, menor es más descanso).

  | Chofer | Programa: giras | Programa: sobresueldo + extras | Mejor hallado: giras | Mejor hallado: sobresueldo + extras |
  |---|---|---|---|---|
  | C1 | 7, 10, 14, 17, 18 | 2,5 h | 4, 7, 10, 14, 17 | 1 h |
  | C2 | 3, 5, 8, 9, 12 | 3,5 h | 1, 2, 3, 9, 12 | 6 h |
  | C3 | 1, 2, 4, 11 | 3 h | 5, 8, 11, 18 | 2 h |

- Búsqueda independiente al azar durante 15 s (278 446 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

## Escenario 10: 60 giras y 6 choferes

60 giras y 6 choferes. Revisa parejas, pero la mayoría o todas se cortan por el tope de esfuerzo de cada pareja. La búsqueda al azar no halló nada mejor, sin que eso demuestre que sea el óptimo.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E10-A](#e10-a) | Horarios iguales | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 6 450 | 2 016 | 102 ms | No se halló mejor |
| [E10-B](#e10-b) | Horarios y prioridades variados | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 9 997 | 8 073 | 367 ms | No se halló mejor |
| [E10-C](#e10-c) | Restricciones de vehículo | 6 | 60 | 60 / 60 de 60 | No (solo parejas) | 9 882 | 11 310 | 325 ms | No se halló mejor |
| [E10-D](#e10-d) | Faltan choferes | 6 | 60 | 42 / 42 de 60 | No (solo parejas) | 1 845 | 1 474 | 60 ms | No se halló mejor |
| [E10-E](#e10-e) | Mes mezclado | 6 | 60 | 35 / 35 de 60 | No (solo parejas) | 27 224 | 1 722 | 194 ms | No se halló mejor |

<a id="e10-a"></a>

### E10-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 60 y vehículo a 60 de 60 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 60 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

<details><summary>Ver las 60 giras</summary>

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 5 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 6 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 7 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 8 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 9 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 10 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 11 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 12 | mar 5 07:00 | 12:00 | 2 | 3 |  |
| 13 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 14 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 15 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 16 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 17 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 18 | mié 6 07:00 | 12:00 | 2 | 3 |  |
| 19 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 20 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 21 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 22 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 23 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 24 | jue 7 07:00 | 12:00 | 2 | 3 |  |
| 25 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 26 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 27 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 28 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 29 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 30 | vie 8 07:00 | 12:00 | 2 | 3 |  |
| 31 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 32 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 33 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 34 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 35 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 36 | lun 11 07:00 | 12:00 | 2 | 3 |  |
| 37 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 38 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 39 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 40 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 41 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 42 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 43 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 44 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 45 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 46 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 47 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 48 | mié 13 07:00 | 12:00 | 2 | 3 |  |
| 49 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 50 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 51 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 52 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 53 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 54 | jue 14 07:00 | 12:00 | 2 | 3 |  |
| 55 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 56 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 57 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 58 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 59 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 60 | vie 15 07:00 | 12:00 | 2 | 3 |  |

</details>

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 60 |
| 5. Repartir lo que queda | nada que hacer |
| 6. Reacomodar | cambios probados: 300 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 2 016 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 15; combinaciones completas puntuadas: 6 450; ramas descartadas porque rompen una regla: 12 870; ramas descartadas porque dejarían giras sin atender: 19 125; revisiones cortadas por tope de esfuerzo: 15 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C2 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C3 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C4 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C5 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...] > C6 lleva 0 h, le sirven [G1,G2,G3,G4,G5,G6,G7,G8,...]
pone G1 a C1
pone G2 a C2
pone G3 a C3
pone G4 a C4
pone G5 a C5
... y 64 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G1 de C1 a C2, G2 de C2 a C1   (x2)
rechaza G1 de C1 a C3, G3 de C3 a C1
rechaza G1 de C1 a C4, G4 de C4 a C1
rechaza G1 de C1 a C5, G5 de C5 a C1
rechaza G1 de C1 a C6, G6 de C6 a C1
... y 294 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 8466, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G1 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G7 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G13 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G19 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G25 de C1 a nadie -> no mejora
prueba G1 de C1 a nadie, G31 de C1 a nadie -> no mejora
... y 2 010 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 60 (límite para revisar todo: 16)
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 G17=C5 G18=C6 G19=C1 G20=C2 G21=C3 G22=C4 G23=C5 G24=C6 ... -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 G17=C5 G18=C6 G19=C1 G20=C2 G21=C3 G22=C4 G23=C5 G24=C6 ... -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 G17=C5 G18=C6 G19=C1 G20=C2 G21=C3 G22=C4 G23=C5 G24=C6 ... -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 G17=C5 G18=C6 G19=C1 G20=C2 G21=C3 G22=C4 G23=C5 G24=C6 ... -> no mejora
combinación G1=C1 G2=C2 G3=C3 G4=C4 G5=C5 G6=C6 G10=C4 G11=C5 G12=C6 G7=C1 G8=C2 G9=C3 G13=C1 G14=C2 G15=C3 G16=C4 G17=C5 G18=C6 G19=C1 G20=C2 G21=C3 G22=C4 G23=C5 G24=C6 ... -> no mejora
... y 6 445 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G2: recibe MIC-02 (intentos: 1)
   G3: recibe MIC-03 (intentos: 1)
   G4: recibe MIC-04 (intentos: 1)
   G5: recibe MIC-05 (intentos: 1)
   G6: recibe MIC-06 (intentos: 1)
   ... 54 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 51 cifras
- Cambios probados al reacomodar: 300
- Repartos probados moviendo giras en la búsqueda: 2 016
- Repartos completos puntuados en la revisión de combinaciones: 6 450
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 60 de 60. Con vehículo: 60 de 60.

<details><summary>Ver el resultado gira por gira</summary>

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C1 | MIC-01 |  |
| 2 | C2 | MIC-02 |  |
| 3 | C3 | MIC-03 |  |
| 4 | C4 | MIC-04 |  |
| 5 | C5 | MIC-05 |  |
| 6 | C6 | MIC-06 |  |
| 7 | C1 | MIC-01 |  |
| 8 | C2 | MIC-02 |  |
| 9 | C3 | MIC-03 |  |
| 10 | C4 | MIC-04 |  |
| 11 | C5 | MIC-05 |  |
| 12 | C6 | MIC-06 |  |
| 13 | C1 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |
| 15 | C3 | MIC-03 |  |
| 16 | C4 | MIC-04 |  |
| 17 | C5 | MIC-05 |  |
| 18 | C6 | MIC-06 |  |
| 19 | C1 | MIC-01 |  |
| 20 | C2 | MIC-02 |  |
| 21 | C3 | MIC-03 |  |
| 22 | C4 | MIC-04 |  |
| 23 | C5 | MIC-05 |  |
| 24 | C6 | MIC-06 |  |
| 25 | C1 | MIC-01 |  |
| 26 | C2 | MIC-02 |  |
| 27 | C3 | MIC-03 |  |
| 28 | C4 | MIC-04 |  |
| 29 | C5 | MIC-05 |  |
| 30 | C6 | MIC-06 |  |
| 31 | C1 | MIC-01 |  |
| 32 | C2 | MIC-02 |  |
| 33 | C3 | MIC-03 |  |
| 34 | C4 | MIC-04 |  |
| 35 | C5 | MIC-05 |  |
| 36 | C6 | MIC-06 |  |
| 37 | C1 | MIC-01 |  |
| 38 | C2 | MIC-02 |  |
| 39 | C3 | MIC-03 |  |
| 40 | C4 | MIC-04 |  |
| 41 | C5 | MIC-05 |  |
| 42 | C6 | MIC-06 |  |
| 43 | C1 | MIC-01 |  |
| 44 | C2 | MIC-02 |  |
| 45 | C3 | MIC-03 |  |
| 46 | C4 | MIC-04 |  |
| 47 | C5 | MIC-05 |  |
| 48 | C6 | MIC-06 |  |
| 49 | C1 | MIC-01 |  |
| 50 | C2 | MIC-02 |  |
| 51 | C3 | MIC-03 |  |
| 52 | C4 | MIC-04 |  |
| 53 | C5 | MIC-05 |  |
| 54 | C6 | MIC-06 |  |
| 55 | C1 | MIC-01 |  |
| 56 | C2 | MIC-02 |  |
| 57 | C3 | MIC-03 |  |
| 58 | C4 | MIC-04 |  |
| 59 | C5 | MIC-05 |  |
| 60 | C6 | MIC-06 |  |

</details>

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 1, 7, 13, 19, 25, 31, 37, 43, 49, 55 | 0 | 5 h | 0 h | 0 | 19 h |
| C2 | 2, 8, 14, 20, 26, 32, 38, 44, 50, 56 | 0 | 5 h | 0 h | 0 | 19 h |
| C3 | 3, 9, 15, 21, 27, 33, 39, 45, 51, 57 | 0 | 5 h | 0 h | 0 | 19 h |
| C4 | 4, 10, 16, 22, 28, 34, 40, 46, 52, 58 | 0 | 5 h | 0 h | 0 | 19 h |
| C5 | 5, 11, 17, 23, 29, 35, 41, 47, 53, 59 | 0 | 5 h | 0 h | 0 | 19 h |
| C6 | 6, 12, 18, 24, 30, 36, 42, 48, 54, 60 | 0 | 5 h | 0 h | 0 | 19 h |

**Comprobaciones independientes**

- Tiempo: choferes 101,54 ms, vehículos 2,02 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 60; fijas por regla: 0.
- Búsqueda independiente al azar durante 30 s (390 347 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e10-b"></a>

### E10-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 60 y vehículo a 60 de 60 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 60 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

<details><summary>Ver las 60 giras</summary>

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 16:00 | 3 | 3 |  |
| 2 | lun 4 07:00 | 13:30 | 2 | 3 |  |
| 3 | lun 4 09:30 | 13:30 | 4 | 3 |  |
| 4 | lun 4 09:30 | 15:30 | 2 | 3 |  |
| 5 | lun 4 11:00 | 14:30 | 2 | 3 |  |
| 6 | lun 4 06:30 | 12:30 | 4 | 3 |  |
| 7 | mar 5 07:30 | 11:00 | 4 | 3 |  |
| 8 | mar 5 08:30 | 16:00 | 2 | 3 |  |
| 9 | mar 5 10:00 | 18:30 | 4 | 3 |  |
| 10 | mar 5 07:30 | 15:30 | 2 | 3 |  |
| 11 | mar 5 11:30 | 20:30 | 2 | 3 |  |
| 12 | mar 5 10:00 | 18:00 | 2 | 3 |  |
| 13 | mié 6 10:30 | 19:30 | 2 | 3 |  |
| 14 | mié 6 08:30 | 17:00 | 2 | 3 |  |
| 15 | mié 6 09:30 | 18:30 | 2 | 3 |  |
| 16 | mié 6 08:30 | 12:30 | 2 | 3 |  |
| 17 | mié 6 06:00 | 10:00 | 2 | 3 |  |
| 18 | mié 6 06:00 | 13:30 | 3 | 3 |  |
| 19 | jue 7 05:00 | 09:30 | 3 | 3 |  |
| 20 | jue 7 11:30 | 14:30 | 2 | 3 |  |
| 21 | jue 7 10:00 | 14:30 | 3 | 3 |  |
| 22 | jue 7 13:00 | 22:00 | 3 | 3 |  |
| 23 | jue 7 07:30 | 15:00 | 3 | 3 |  |
| 24 | jue 7 06:30 | 12:00 | 2 | 3 |  |
| 25 | vie 8 10:00 | 17:00 | 4 | 3 |  |
| 26 | vie 8 12:30 | 21:00 | 2 | 3 |  |
| 27 | vie 8 11:30 | 17:00 | 2 | 3 |  |
| 28 | vie 8 05:00 | 08:30 | 2 | 3 |  |
| 29 | vie 8 08:30 | 16:30 | 3 | 3 |  |
| 30 | vie 8 09:00 | 18:00 | 4 | 3 |  |
| 31 | lun 11 08:00 | 11:00 | 4 | 3 |  |
| 32 | lun 11 10:00 | 15:00 | 3 | 3 |  |
| 33 | lun 11 11:00 | 19:00 | 3 | 3 |  |
| 34 | lun 11 09:30 | 18:00 | 3 | 3 |  |
| 35 | lun 11 10:30 | 15:30 | 3 | 3 |  |
| 36 | lun 11 07:30 | 13:30 | 3 | 3 |  |
| 37 | mar 12 13:00 | 22:00 | 4 | 3 |  |
| 38 | mar 12 07:00 | 12:00 | 2 | 3 |  |
| 39 | mar 12 06:30 | 15:30 | 3 | 3 |  |
| 40 | mar 12 06:00 | 14:00 | 3 | 3 |  |
| 41 | mar 12 13:00 | 21:30 | 3 | 3 |  |
| 42 | mar 12 07:30 | 12:30 | 3 | 3 |  |
| 43 | mié 13 05:00 | 13:30 | 3 | 3 |  |
| 44 | mié 13 08:00 | 11:30 | 3 | 3 |  |
| 45 | mié 13 10:30 | 17:00 | 4 | 3 |  |
| 46 | mié 13 11:30 | 16:00 | 2 | 3 |  |
| 47 | mié 13 10:00 | 15:30 | 3 | 3 |  |
| 48 | mié 13 10:00 | 18:30 | 2 | 3 |  |
| 49 | jue 14 11:00 | 14:00 | 4 | 3 |  |
| 50 | jue 14 08:30 | 13:30 | 4 | 3 |  |
| 51 | jue 14 11:30 | 16:00 | 3 | 3 |  |
| 52 | jue 14 09:30 | 16:00 | 2 | 3 |  |
| 53 | jue 14 08:00 | 14:30 | 4 | 3 |  |
| 54 | jue 14 12:00 | 15:30 | 4 | 3 |  |
| 55 | vie 15 09:30 | 15:00 | 4 | 3 |  |
| 56 | vie 15 07:00 | 12:30 | 4 | 3 |  |
| 57 | vie 15 09:30 | 18:30 | 4 | 3 |  |
| 58 | vie 15 11:00 | 17:30 | 4 | 3 |  |
| 59 | vie 15 08:00 | 17:00 | 2 | 3 |  |
| 60 | vie 15 12:30 | 17:30 | 2 | 3 |  |

</details>

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 33 |
| 5. Repartir lo que queda | asignaciones hechas: 27 |
| 6. Reacomodar | cambios probados: 1 173; cambios aceptados: 54 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 31 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 8 066; mejoras aplicadas: 2 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 35; combinaciones completas puntuadas: 9 997; ramas descartadas porque rompen una regla: 37 514; ramas descartadas porque dejarían giras sin atender: 47 217; revisiones cortadas por tope de esfuerzo: 35; repartos probados con un movimiento: 7; mejoras aplicadas: 7 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...] > C2 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...] > C3 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...] > C4 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...] > C5 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...] > C6 lleva 0 h, le sirven [G2,G11,G12,G13,G14,G15,G17,G24,...]
pone G2 a C1
pone G11 a C2
pone G12 a C3
pone G13 a C4
pone G14 a C5
... y 34 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G4: en orden de preferencia [C4 (día libre, extras 0 h, descanso 43 h, acumulado 8 h) > C6 (día libre, extras 0 h, descanso 42 h, acumulado 14,5 h) > C5 (día libre, extras 0 h, descanso 41 h, acumulado 11,5 h) > C2 (día libre, extras 0 h, descanso 20 h, acumulado 11 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C4
pone G4 a C4
G5: en orden de preferencia [C6 (día libre, extras 0 h, descanso 43 h, acumulado 14,5 h) > C5 (día libre, extras 0 h, descanso 42 h, acumulado 11,5 h) > C2 (día libre, extras 0 h, descanso 21 h, acumulado 11 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C6
pone G5 a C6
G8: en orden de preferencia [C6 (día libre, extras 0 h, descanso 17,5 h, acumulado 14,5 h) > C4 (día libre, extras 0 h, descanso 17 h, acumulado 8 h) > C5 (día libre, extras 0 h, descanso 16,5 h, acumulado 11,5 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C6
pone G8 a C6
... y 48 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de C1 a C5, G3 de C5 a C1
rechaza G1 de C2 a C5, G3 de C5 a C2
ACEPTA G3 de C5 a C3, G6 de C3 a C5
rechaza G2 de C1 a C5, G6 de C5 a C1
rechaza G1 de C2 a C5, G6 de C5 a C2
rechaza G3 de C3 a C5, G6 de C5 a C3
... y 1 167 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 11616, mejoras 9, revisó todo: no, llegó al tope: no
quita G51 a C1
quita G60 a C1
quita G16 a C2
quita G48 a C2
quita G54 a C2
... y 58 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G19 de C1 a C3 -> no mejora
prueba G19 de C1 a C3, G28 de C1 a C2 -> no mejora
prueba G19 de C1 a C3, G17 de C1 a nadie -> no mejora
prueba G19 de C1 a C3, G6 de C1 a nadie -> no mejora
prueba G19 de C1 a C3, G39 de C1 a nadie -> no mejora
prueba G19 de C1 a C3, G60 de C1 a C4 -> no mejora
... y 8 060 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 60 (límite para revisar todo: 16)
combinación G6=C1 G2=C3 G1=C6 G3=C5 G4=C2 G5=C4 G10=C5 G7=C1 G8=C3 G12=C2 G9=C4 G11=C6 G17=C1 G18=C5 G14=C3 G16=C2 G15=C4 G13=C6 G19=C1 G24=C5 G23=C2 G21=C3 G20=C4 G22=C6 ... -> no mejora
combinación G6=C1 G2=C3 G1=C6 G3=C5 G4=C2 G5=C4 G10=C5 G7=C1 G8=C3 G12=C2 G9=C4 G11=C6 G17=C1 G18=C5 G14=C3 G16=C2 G15=C4 G13=C6 G19=C1 G24=C5 G23=C2 G21=C3 G20=C4 G22=C6 ... -> no mejora
combinación G6=C1 G2=C3 G1=C6 G3=C5 G4=C2 G5=C4 G10=C5 G7=C1 G8=C3 G12=C2 G9=C4 G11=C6 G17=C1 G18=C5 G14=C3 G16=C2 G15=C4 G13=C6 G19=C1 G24=C5 G23=C2 G21=C3 G20=C4 G22=C6 ... -> no mejora
combinación G6=C1 G2=C3 G1=C6 G3=C5 G4=C2 G5=C4 G10=C5 G7=C1 G8=C3 G12=C2 G9=C4 G11=C6 G17=C1 G18=C5 G14=C3 G16=C2 G15=C4 G13=C6 G19=C1 G24=C5 G23=C2 G21=C3 G20=C4 G22=C6 ... -> no mejora
combinación G6=C1 G2=C3 G1=C6 G3=C5 G4=C2 G5=C4 G10=C5 G7=C1 G8=C3 G12=C2 G9=C4 G11=C6 G17=C1 G18=C5 G14=C3 G16=C2 G15=C4 G13=C6 G19=C1 G24=C5 G23=C2 G21=C3 G20=C4 G22=C6 ... -> no mejora
... y 10 001 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G2: recibe MIC-01 (intentos: 1)
   G4: recibe MIC-02 (intentos: 1)
   G5: recibe MIC-03 (intentos: 1)
   G8: recibe MIC-01 (intentos: 1)
   G10: recibe MIC-02 (intentos: 1)
   G11: recibe MIC-03 (intentos: 1)
   ... 54 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 51 cifras
- Cambios probados al reacomodar: 1 173
- Repartos probados moviendo giras en la búsqueda: 8 073
- Repartos completos puntuados en la revisión de combinaciones: 9 997
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 60 de 60. Con vehículo: 60 de 60.

<details><summary>Ver el resultado gira por gira</summary>

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C6 | MIC-04 |  |
| 2 | C3 | MIC-01 |  |
| 3 | C5 | MIC-05 |  |
| 4 | C2 | MIC-02 |  |
| 5 | C4 | MIC-03 |  |
| 6 | C1 | MIC-06 |  |
| 7 | C1 | MIC-03 |  |
| 8 | C3 | MIC-01 |  |
| 9 | C4 | MIC-05 |  |
| 10 | C5 | MIC-02 |  |
| 11 | C6 | MIC-03 |  |
| 12 | C2 | MIC-04 |  |
| 13 | C6 | MIC-01 |  |
| 14 | C2 | MIC-02 |  |
| 15 | C4 | MIC-03 |  |
| 16 | C3 | MIC-04 |  |
| 17 | C1 | MIC-01 |  |
| 18 | C5 | MIC-05 |  |
| 19 | C1 | MIC-01 |  |
| 20 | C4 | MIC-01 |  |
| 21 | C2 | MIC-03 |  |
| 22 | C6 | MIC-02 |  |
| 23 | C5 | MIC-04 |  |
| 24 | C3 | MIC-02 |  |
| 25 | C2 | MIC-04 |  |
| 26 | C6 | MIC-01 |  |
| 27 | C5 | MIC-02 |  |
| 28 | C1 | MIC-01 |  |
| 29 | C3 | MIC-03 |  |
| 30 | C4 | MIC-05 |  |
| 31 | C3 | MIC-02 |  |
| 32 | C2 | MIC-01 |  |
| 33 | C6 | MIC-02 |  |
| 34 | C5 | MIC-03 |  |
| 35 | C4 | MIC-04 |  |
| 36 | C1 | MIC-05 |  |
| 37 | C6 | MIC-04 |  |
| 38 | C2 | MIC-01 |  |
| 39 | C1 | MIC-02 |  |
| 40 | C3 | MIC-03 |  |
| 41 | C5 | MIC-01 |  |
| 42 | C4 | MIC-04 |  |
| 43 | C2 | MIC-03 |  |
| 44 | C4 | MIC-01 |  |
| 45 | C5 | MIC-05 |  |
| 46 | C6 | MIC-01 |  |
| 47 | C1 | MIC-04 |  |
| 48 | C3 | MIC-02 |  |
| 49 | C6 | MIC-03 |  |
| 50 | C2 | MIC-04 |  |
| 51 | C5 | MIC-02 |  |
| 52 | C1 | MIC-01 |  |
| 53 | C4 | MIC-05 |  |
| 54 | C3 | MIC-06 |  |
| 55 | C4 | MIC-03 |  |
| 56 | C2 | MIC-02 |  |
| 57 | C3 | MIC-04 |  |
| 58 | C1 | MIC-05 |  |
| 59 | C6 | MIC-01 |  |
| 60 | C5 | MIC-02 |  |

</details>

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 6, 7, 17, 19, 28, 36, 39, 47, 52, 58 | 0 | 9,5 h | 0 h | 0 | 17 h |
| C2 | 4, 12, 14, 21, 25, 32, 38, 43, 50, 56 | 0 | 6 h | 0 h | 0 | 14,5 h |
| C3 | 2, 8, 16, 24, 29, 31, 40, 48, 54, 57 | 0 | 7 h | 0 h | 0 | 16,5 h |
| C4 | 5, 9, 15, 20, 30, 35, 42, 44, 53, 55 | 0 | 5,5 h | 0 h | 0 | 15 h |
| C5 | 3, 10, 18, 23, 27, 34, 41, 45, 51, 60 | 0 | 10 h | 0 h | 0 | 13 h |
| C6 | 1, 11, 13, 22, 26, 33, 37, 46, 49, 59 | 0 | 25,5 h | 0 h | 0 | 13,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 367,41 ms, vehículos 2,25 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 60; fijas por regla: 0.
- Búsqueda independiente al azar durante 30 s (359 425 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e10-c"></a>

### E10-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 60 y vehículo a 60 de 60 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 60 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |
| C4 | 07:30 - 16:30 | no maneja microbús |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15), SED-05 (sedán, 4), SED-06 (sedán, 4), MIC-07 (microbús, 15).

<details><summary>Ver las 60 giras</summary>

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 10:30 | 2 | 3 |  |
| 2 | lun 4 12:00 | 18:30 | 4 | 3 |  |
| 3 | lun 4 10:30 | 16:00 | 3 | 3 | ya trae SED-05 |
| 4 | lun 4 06:00 | 09:30 | 4 | 3 | ya trae SED-03 |
| 5 | lun 4 08:30 | 13:30 | 4 | 3 |  |
| 6 | lun 4 07:30 | 16:30 | 2 | 3 |  |
| 7 | mar 5 08:00 | 16:00 | 4 | 3 |  |
| 8 | mar 5 10:30 | 15:00 | 3 | 3 | ya trae SED-05 |
| 9 | mar 5 13:00 | 20:00 | 2 | 3 | ya trae SED-06 |
| 10 | mar 5 07:00 | 14:00 | 3 | 3 |  |
| 11 | mar 5 11:30 | 18:00 | 4 | 3 |  |
| 12 | mar 5 11:00 | 14:00 | 2 | 3 |  |
| 13 | mié 6 13:00 | 21:30 | 3 | 3 | ya trae SED-05 |
| 14 | mié 6 13:00 | 19:30 | 3 | 3 | ya trae MIC-01 |
| 15 | mié 6 05:30 | 11:00 | 3 | 3 |  |
| 16 | mié 6 11:00 | 19:00 | 2 | 3 |  |
| 17 | mié 6 09:00 | 13:30 | 3 | 3 |  |
| 18 | mié 6 12:30 | 18:30 | 2 | 3 | ya trae MIC-04 |
| 19 | jue 7 11:00 | 16:00 | 2 | 3 | ya trae MIC-07 |
| 20 | jue 7 13:00 | 21:30 | 3 | 3 |  |
| 21 | jue 7 06:30 | 12:00 | 2 | 3 |  |
| 22 | jue 7 11:00 | 17:30 | 4 | 3 | ya trae SED-06 |
| 23 | jue 7 11:00 | 18:00 | 4 | 3 |  |
| 24 | jue 7 08:00 | 17:00 | 4 | 3 | ya trae SED-03 |
| 25 | vie 8 11:00 | 18:30 | 2 | 3 |  |
| 26 | vie 8 05:00 | 08:00 | 2 | 3 |  |
| 27 | vie 8 08:00 | 16:30 | 3 | 3 |  |
| 28 | vie 8 08:30 | 12:00 | 2 | 3 |  |
| 29 | vie 8 05:00 | 08:30 | 4 | 3 |  |
| 30 | vie 8 06:30 | 12:30 | 4 | 3 |  |
| 31 | lun 11 06:00 | 10:00 | 3 | 3 |  |
| 32 | lun 11 08:00 | 16:00 | 2 | 3 | ya trae MIC-07 |
| 33 | lun 11 13:00 | 18:30 | 4 | 3 | ya trae MIC-01 |
| 34 | lun 11 05:30 | 14:00 | 4 | 3 | ya trae SED-02 |
| 35 | lun 11 12:30 | 18:00 | 3 | 3 |  |
| 36 | lun 11 11:30 | 19:00 | 3 | 3 |  |
| 37 | mar 12 07:00 | 12:30 | 4 | 3 |  |
| 38 | mar 12 09:00 | 15:30 | 4 | 3 |  |
| 39 | mar 12 05:00 | 11:30 | 4 | 3 |  |
| 40 | mar 12 07:00 | 10:30 | 4 | 3 |  |
| 41 | mar 12 08:00 | 15:30 | 2 | 3 | ya trae SED-03 |
| 42 | mar 12 05:00 | 11:00 | 3 | 3 |  |
| 43 | mié 13 12:30 | 16:30 | 3 | 3 |  |
| 44 | mié 13 06:00 | 13:30 | 2 | 3 |  |
| 45 | mié 13 07:00 | 14:30 | 2 | 3 |  |
| 46 | mié 13 07:00 | 12:00 | 3 | 3 | ya trae SED-02 |
| 47 | mié 13 13:00 | 21:30 | 2 | 3 | ya trae MIC-04 |
| 48 | mié 13 11:30 | 18:30 | 2 | 3 | ya trae MIC-01 |
| 49 | jue 14 07:00 | 14:30 | 4 | 3 |  |
| 50 | jue 14 06:00 | 11:30 | 4 | 3 | ya trae MIC-04 |
| 51 | jue 14 08:30 | 12:00 | 3 | 3 |  |
| 52 | jue 14 07:00 | 16:00 | 3 | 3 | ya trae MIC-07 |
| 53 | jue 14 10:30 | 13:30 | 2 | 3 |  |
| 54 | jue 14 11:00 | 18:30 | 2 | 3 |  |
| 55 | vie 15 07:00 | 12:00 | 2 | 3 |  |
| 56 | vie 15 09:00 | 15:30 | 4 | 3 |  |
| 57 | vie 15 06:00 | 10:00 | 4 | 3 | ya trae SED-05 |
| 58 | vie 15 07:30 | 14:30 | 4 | 3 |  |
| 59 | vie 15 07:00 | 12:30 | 3 | 3 |  |
| 60 | vie 15 09:00 | 17:30 | 3 | 3 |  |

</details>

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 41 |
| 5. Repartir lo que queda | asignaciones hechas: 18 |
| 6. Reacomodar | cambios probados: 968; cambios aceptados: 47 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 3; asignaciones hechas: 48 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 11 299; mejoras aplicadas: 1 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 61; combinaciones completas puntuadas: 9 882; ramas descartadas porque rompen una regla: 55 115; ramas descartadas porque dejarían giras sin atender: 75 553; repartos probados con un movimiento: 11; mejoras aplicadas: 11; revisiones cortadas por tope de esfuerzo: 44 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C2 lleva 0 h, le sirven [G1,G9,G16,G21,G25,G26,G44,G45,...] > C4 lleva 0 h, le sirven [G1,G9,G16,G21,G25,G26,G44,G45,...] > C6 lleva 0 h, le sirven [G1,G9,G16,G21,G25,G26,G44,G45,...] > C3 lleva 0 h, le sirven [G1,G16,G18,G21,G25,G26,G44,G45,...] > C1 lleva 0 h, le sirven [G1,G9,G16,G18,G21,G25,G26,G44,...] > C5 lleva 0 h, le sirven [G1,G9,G16,G18,G21,G25,G26,G44,...]
pone G1 a C2
pone G9 a C4
pone G16 a C6
pone G18 a C3
pone G21 a C1
... y 44 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G6: en orden de preferencia [C5 (día libre, extras 0 h, descanso 44,5 h, acumulado 13 h) > C6 (día libre, extras 0 h, descanso 42,5 h, acumulado 11 h) > C4 (día libre, extras 0 h, descanso 20,5 h, acumulado 14 h)] | descartados [C1: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira] -> elige C5
pone G6 a C5
G12: en orden de preferencia [C1 (día libre, extras 0 h, descanso 23 h, acumulado 11,5 h) > C6 (día libre, extras 0 h, descanso 21 h, acumulado 11 h) > C5 (día libre, extras 0 h, descanso 18,5 h, acumulado 13 h)] | descartados [C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira] -> elige C1
pone G12 a C1
G19: en orden de preferencia [C3 (día libre, extras 0 h, descanso 14,5 h, acumulado 12,5 h)] | descartados [C1: se le cruza con otra gira; C2: no puede manejar ese vehículo; C4: no puede manejar ese vehículo; C5: se le cruza con otra gira; C6: no puede manejar ese vehículo] -> elige C3
pone G19 a C3
... y 32 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G2 de C3 a C1
rechaza G2 de C3 a C2
ACEPTA G1 de C2 a C3, G2 de C3 a C2
rechaza G4 de C1 a C2
rechaza G4 de C1 a C6
rechaza G26 de C2 a C1, G4 de C1 a C2
... y 963 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 10310, mejoras 9, revisó todo: no, llegó al tope: no
quita G22 a C1
quita G27 a C1
quita G44 a C1
quita G40 a C1
quita G49 a C2
... y 93 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G9 de C1 a nadie -> no mejora
prueba G9 de C1 a nadie, G14 de C1 a nadie -> no mejora
prueba G9 de C1 a nadie, G2 de C1 a C3 -> no mejora
prueba G9 de C1 a nadie, G44 de C1 a nadie -> no mejora
prueba G9 de C1 a nadie, G50 de C1 a nadie -> no mejora
prueba G9 de C1 a nadie, G57 de C1 a nadie -> no mejora
... y 11 293 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 60 (límite para revisar todo: 16)
combinación G4=C5 G1=C3 G6=C4 G5=C6 G3=C2 G2=C1 G10=C5 G7=C3 G8=C6 G12=C2 G11=C4 G9=C1 G15=C2 G17=C6 G16=C4 G18=C3 G13=C5 G14=C1 G21=C2 G24=C6 G19=C3 G22=C1 G23=C4 G20=C5 ... -> no mejora
combinación G4=C5 G1=C3 G6=C4 G5=C6 G3=C2 G2=C1 G10=C5 G7=C3 G8=C6 G12=C2 G11=C4 G9=C1 G15=C2 G17=C6 G16=C4 G18=C3 G13=C5 G14=C1 G21=C2 G24=C6 G19=C3 G22=C1 G23=C4 G20=C5 ... -> no mejora
combinación G4=C5 G1=C3 G6=C4 G5=C6 G3=C2 G2=C1 G10=C5 G7=C3 G8=C6 G12=C2 G11=C4 G9=C1 G15=C2 G17=C6 G16=C4 G18=C3 G13=C5 G14=C1 G21=C2 G24=C6 G19=C3 G22=C1 G23=C4 G20=C5 ... -> no mejora
combinación G4=C5 G1=C3 G6=C4 G5=C6 G3=C2 G2=C1 G10=C5 G7=C3 G8=C6 G12=C2 G11=C4 G9=C1 G15=C2 G17=C6 G16=C4 G18=C3 G13=C5 G14=C1 G21=C2 G24=C6 G19=C3 G22=C1 G23=C4 G20=C5 ... -> no mejora
combinación G4=C5 G1=C3 G6=C4 G5=C6 G3=C2 G2=C1 G10=C5 G7=C3 G8=C6 G12=C2 G11=C4 G9=C1 G15=C2 G17=C6 G16=C4 G18=C3 G13=C5 G14=C1 G21=C2 G24=C6 G19=C3 G22=C1 G23=C4 G20=C5 ... -> no mejora
... y 9 893 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G1: recibe MIC-01 (intentos: 1)
   G6: recibe SED-02 (intentos: 1)
   G12: recibe SED-02 (intentos: 1)
   G16: recibe SED-02 (intentos: 1)
   G21: recibe SED-02 (intentos: 1)
   G25: recibe SED-02 (intentos: 1)
   ... 34 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 51 cifras
- Cambios probados al reacomodar: 968
- Repartos probados moviendo giras en la búsqueda: 11 310
- Repartos completos puntuados en la revisión de combinaciones: 9 882
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 60 de 60. Con vehículo: 60 de 60.

<details><summary>Ver el resultado gira por gira</summary>

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C3 | MIC-01 |  |
| 2 | C1 | SED-03 |  |
| 3 | C2 | SED-05 |  |
| 4 | C6 | SED-03 |  |
| 5 | C4 | SED-06 |  |
| 6 | C5 | SED-02 |  |
| 7 | C3 | MIC-01 |  |
| 8 | C4 | SED-05 |  |
| 9 | C1 | SED-06 |  |
| 10 | C6 | SED-03 |  |
| 11 | C5 | MIC-04 |  |
| 12 | C2 | SED-02 |  |
| 13 | C5 | SED-05 |  |
| 14 | C1 | MIC-01 |  |
| 15 | C2 | SED-02 |  |
| 16 | C4 | SED-02 |  |
| 17 | C6 | SED-03 |  |
| 18 | C3 | MIC-04 |  |
| 19 | C1 | MIC-07 |  |
| 20 | C5 | SED-02 |  |
| 21 | C2 | SED-02 |  |
| 22 | C4 | SED-06 |  |
| 23 | C3 | MIC-01 |  |
| 24 | C6 | SED-03 |  |
| 25 | C5 | SED-02 |  |
| 26 | C2 | SED-02 |  |
| 27 | C4 | SED-03 |  |
| 28 | C3 | MIC-01 |  |
| 29 | C1 | SED-05 |  |
| 30 | C6 | SED-06 |  |
| 31 | C6 | SED-03 |  |
| 32 | C1 | MIC-07 |  |
| 33 | C5 | MIC-01 |  |
| 34 | C2 | SED-02 |  |
| 35 | C4 | SED-03 |  |
| 36 | C3 | MIC-04 |  |
| 37 | C1 | MIC-04 |  |
| 38 | C3 | MIC-01 |  |
| 39 | C2 | SED-06 |  |
| 40 | C4 | SED-02 |  |
| 41 | C5 | SED-03 |  |
| 42 | C6 | SED-05 |  |
| 43 | C2 | SED-02 |  |
| 44 | C4 | SED-03 |  |
| 45 | C6 | SED-05 |  |
| 46 | C1 | SED-02 |  |
| 47 | C3 | MIC-04 |  |
| 48 | C5 | MIC-01 |  |
| 49 | C4 | SED-05 |  |
| 50 | C1 | MIC-04 |  |
| 51 | C6 | SED-03 |  |
| 52 | C5 | MIC-07 |  |
| 53 | C2 | SED-02 |  |
| 54 | C3 | MIC-01 |  |
| 55 | C2 | SED-03 |  |
| 56 | C5 | MIC-04 |  |
| 57 | C1 | SED-05 |  |
| 58 | C4 | SED-02 |  |
| 59 | C6 | SED-06 |  |
| 60 | C3 | MIC-01 |  |

</details>

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 2, 9, 14, 19, 29, 32, 37, 46, 50, 57 | 0 | 15 h | 0 h | 0 | 13 h |
| C2 | 3, 12, 15, 21, 26, 34, 39, 43, 53, 55 | 0 | 10,5 h | 0 h | 0 | 15 h |
| C3 | 1, 7, 18, 23, 28, 36, 38, 47, 54, 60 | 0 | 14,5 h | 0 h | 0 | 13,5 h |
| C4 | 5, 8, 16, 22, 27, 35, 40, 44, 49, 58 | 0 | 7,5 h | 0 h | 0 | 13 h |
| C5 | 6, 11, 13, 20, 25, 33, 41, 48, 52, 56 | 0 | 18 h | 0 h | 0 | 12,5 h |
| C6 | 4, 10, 17, 24, 30, 31, 42, 45, 51, 59 | 0 | 8,5 h | 0 h | 0 | 13,5 h |

**Comprobaciones independientes**

- Tiempo: choferes 324,97 ms, vehículos 1,14 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 60; fijas por regla: 0.
- Búsqueda independiente al azar durante 30 s (363 591 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e10-d"></a>

### E10-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 42 y vehículo a 42 de 60 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 60 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

<details><summary>Ver las 60 giras</summary>

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 4 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 5 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 6 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 7 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 8 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 9 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 10 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 11 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 12 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 13 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 14 | mar 5 08:00 | 12:00 | 3 | 3 |  |
| 15 | mar 5 08:00 | 12:00 | 1 | 3 |  |
| 16 | mar 5 08:00 | 12:00 | 1 | 10 |  |
| 17 | mar 5 08:00 | 12:00 | 2 | 3 |  |
| 18 | mar 5 08:00 | 12:00 | 4 | 3 |  |
| 19 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 20 | mié 6 08:00 | 12:00 | 4 | 3 |  |
| 21 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 22 | mié 6 08:00 | 12:00 | 1 | 3 |  |
| 23 | mié 6 08:00 | 12:00 | 1 | 10 |  |
| 24 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 25 | mié 6 08:00 | 12:00 | 1 | 10 |  |
| 26 | mié 6 08:00 | 12:00 | 1 | 3 |  |
| 27 | mié 6 08:00 | 12:00 | 2 | 3 |  |
| 28 | jue 7 08:00 | 12:00 | 3 | 3 |  |
| 29 | jue 7 08:00 | 12:00 | 1 | 3 |  |
| 30 | jue 7 08:00 | 12:00 | 3 | 3 |  |
| 31 | jue 7 08:00 | 12:00 | 3 | 3 |  |
| 32 | jue 7 08:00 | 12:00 | 2 | 3 |  |
| 33 | jue 7 08:00 | 12:00 | 4 | 3 |  |
| 34 | jue 7 08:00 | 12:00 | 4 | 3 |  |
| 35 | jue 7 08:00 | 12:00 | 4 | 3 |  |
| 36 | jue 7 08:00 | 12:00 | 1 | 10 |  |
| 37 | vie 8 08:00 | 12:00 | 1 | 3 |  |
| 38 | vie 8 08:00 | 12:00 | 2 | 3 |  |
| 39 | vie 8 08:00 | 12:00 | 1 | 10 |  |
| 40 | vie 8 08:00 | 12:00 | 4 | 3 |  |
| 41 | vie 8 08:00 | 12:00 | 3 | 3 |  |
| 42 | vie 8 08:00 | 12:00 | 1 | 10 |  |
| 43 | vie 8 08:00 | 12:00 | 3 | 3 |  |
| 44 | vie 8 08:00 | 12:00 | 1 | 3 |  |
| 45 | vie 8 08:00 | 12:00 | 1 | 3 |  |
| 46 | lun 11 08:00 | 12:00 | 4 | 3 |  |
| 47 | lun 11 08:00 | 12:00 | 2 | 3 |  |
| 48 | lun 11 08:00 | 12:00 | 1 | 10 |  |
| 49 | lun 11 08:00 | 12:00 | 4 | 3 |  |
| 50 | lun 11 08:00 | 12:00 | 1 | 10 |  |
| 51 | lun 11 08:00 | 12:00 | 4 | 3 |  |
| 52 | lun 11 08:00 | 12:00 | 3 | 3 |  |
| 53 | lun 11 08:00 | 12:00 | 4 | 3 |  |
| 54 | lun 11 08:00 | 12:00 | 1 | 10 |  |
| 55 | mar 12 08:00 | 12:00 | 2 | 3 |  |
| 56 | mar 12 08:00 | 12:00 | 1 | 10 |  |
| 57 | mar 12 08:00 | 12:00 | 2 | 3 |  |
| 58 | mar 12 08:00 | 12:00 | 3 | 3 |  |
| 59 | mar 12 08:00 | 12:00 | 2 | 3 |  |
| 60 | mar 12 08:00 | 12:00 | 1 | 3 |  |

</details>

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 8 | 8 |
| 2. Prioridad 1 con 5 o más | 13 | 13 |
| 3. Prioridad 2 | 16 | 14 |
| 4. Prioridad 3 | 10 | 6 |
| 5. Prioridad 4 | 13 | 1 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 42 |
| 6. Reacomodar | cambios probados: 246 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 1 474 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 15; ramas descartadas porque rompen una regla: 50 601; combinaciones completas puntuadas: 1 845; ramas descartadas porque dejarían giras sin atender: 10 316; revisiones cortadas por tope de esfuerzo: 12 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G15: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G15 a C1
G22: en orden de preferencia [C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] -> elige C2
pone G22 a C2
G26: en orden de preferencia [C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C1 (día libre, extras 0 h, descanso 20 h, acumulado 0 h)] | descartados [C2: se le cruza con otra gira] -> elige C3
pone G26 a C3
... y 114 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G46 de C5 a nadie, G49 de nadie a C5
rechaza G46 de C5 a C1, G50 de C1 a C5
rechaza G46 de C5 a C2, G52 de C2 a C5
rechaza G46 de C5 a C3, G54 de C3 a C5
rechaza G46 de C5 a C4, G48 de C4 a C5
rechaza G46 de C5 a C6, G47 de C6 a C5
... y 276 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 3319, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G24 de nadie a C1 -> no válido
prueba G24 de nadie a C2 -> no válido
prueba G24 de nadie a C3 -> no válido
prueba G24 de nadie a C4 -> no válido
prueba G24 de nadie a C5 -> no válido
prueba G24 de nadie a C6 -> no válido
... y 1 450 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 60 (límite para revisar todo: 16)
combinación G1=C4 G2=C3 G3=C5 G4=- G5=- G6=- G7=C1 G8=C6 G9=C2 G10=- G11=C3 G12=C5 G13=C4 G14=- G15=C1 G16=C2 G17=C6 G18=- G19=C1 G20=- G21=C4 G22=C2 G23=C5 G24=- ... -> no mejora
combinación G1=C4 G2=C3 G3=C5 G4=- G5=- G6=- G7=C1 G8=C6 G9=C2 G10=- G11=C3 G12=C5 G13=C4 G14=- G15=C1 G16=C2 G17=C6 G18=- G19=- G20=- G21=C4 G22=C2 G23=C5 G24=C1 ... -> no mejora
combinación G1=C4 G2=C3 G3=C5 G4=- G5=- G6=- G7=C1 G8=C6 G9=C2 G10=- G11=C3 G12=C5 G13=C4 G14=- G15=C1 G16=C2 G17=C6 G18=- G19=- G20=- G21=C4 G22=C2 G23=C5 G24=- ... -> no mejora
combinación G1=C4 G2=C3 G3=C5 G4=- G5=- G6=- G7=C2 G8=C6 G9=C1 G10=- G11=C3 G12=C5 G13=C4 G14=- G15=C1 G16=C2 G17=C6 G18=- G19=C1 G20=- G21=C4 G22=C2 G23=C5 G24=- ... -> no mejora
combinación G1=C4 G2=C3 G3=C5 G4=- G5=- G6=- G7=C2 G8=C6 G9=C1 G10=- G11=C3 G12=C5 G13=C4 G14=- G15=C1 G16=C2 G17=C6 G18=- G19=- G20=- G21=C4 G22=C2 G23=C5 G24=C1 ... -> no mejora
... y 1 840 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G15: recibe MIC-01 (intentos: 1)
   G22: recibe MIC-01 (intentos: 1)
   G26: recibe MIC-02 (intentos: 1)
   G29: recibe MIC-01 (intentos: 1)
   G37: recibe MIC-01 (intentos: 1)
   G44: recibe MIC-02 (intentos: 1)
   ... 36 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 51 cifras
- Cambios probados al reacomodar: 246
- Repartos probados moviendo giras en la búsqueda: 1 474
- Repartos completos puntuados en la revisión de combinaciones: 1 845
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 42 de 60. Con vehículo: 42 de 60.

<details><summary>Ver el resultado gira por gira</summary>

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | C4 | MIC-06 |  |
| 2 | C3 | MIC-03 |  |
| 3 | C5 | MIC-01 |  |
| 4 | - | - | El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 5 | - | - | El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 6 | - | - | El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 9 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 7 | C1 | MIC-04 |  |
| 8 | C6 | MIC-02 |  |
| 9 | C2 | MIC-05 |  |
| 10 | - | - | El chofer C1 ya está asignado a la gira 15 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 16 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 11 | C3 | MIC-04 |  |
| 12 | C5 | MIC-05 |  |
| 13 | C4 | MIC-02 |  |
| 14 | - | - | El chofer C1 ya está asignado a la gira 15 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 16 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 15 | C1 | MIC-01 |  |
| 16 | C2 | MIC-03 |  |
| 17 | C6 | MIC-06 |  |
| 18 | - | - | El chofer C1 ya está asignado a la gira 15 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 16 (del 05/05/2026 08:00 al 05/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 19 | C1 | MIC-05 |  |
| 20 | - | - | El chofer C1 ya está asignado a la gira 19 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 22 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 21 | C4 | MIC-06 |  |
| 22 | C2 | MIC-01 |  |
| 23 | C5 | MIC-03 |  |
| 24 | - | - | El chofer C1 ya está asignado a la gira 19 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 22 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 25 | C6 | MIC-04 |  |
| 26 | C3 | MIC-02 |  |
| 27 | - | - | El chofer C1 ya está asignado a la gira 19 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 22 (del 06/05/2026 08:00 al 06/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 28 | C3 | MIC-04 |  |
| 29 | C4 | MIC-01 |  |
| 30 | C5 | MIC-05 |  |
| 31 | C6 | MIC-06 |  |
| 32 | C2 | MIC-03 |  |
| 33 | - | - | El chofer C1 ya está asignado a la gira 36 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 32 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 34 | - | - | El chofer C1 ya está asignado a la gira 36 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 32 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 35 | - | - | El chofer C1 ya está asignado a la gira 36 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 32 (del 07/05/2026 08:00 al 07/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 36 | C1 | MIC-02 |  |
| 37 | C5 | MIC-01 |  |
| 38 | C4 | MIC-06 |  |
| 39 | C2 | MIC-04 |  |
| 40 | - | - | El chofer C1 ya está asignado a la gira 45 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 39 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 41 | - | - | El chofer C1 ya está asignado a la gira 45 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 39 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 42 | C3 | MIC-05 |  |
| 43 | - | - | El chofer C1 ya está asignado a la gira 45 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 39 (del 08/05/2026 08:00 al 08/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 44 | C6 | MIC-02 |  |
| 45 | C1 | MIC-03 |  |
| 46 | C5 | MIC-06 |  |
| 47 | C6 | MIC-04 |  |
| 48 | C4 | MIC-01 |  |
| 49 | - | - | El chofer C1 ya está asignado a la gira 50 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 52 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 50 | C1 | MIC-02 |  |
| 51 | - | - | El chofer C1 ya está asignado a la gira 50 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 52 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 52 | C2 | MIC-05 |  |
| 53 | - | - | El chofer C1 ya está asignado a la gira 50 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 52 (del 11/05/2026 08:00 al 11/05/2026 12:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 54 | C3 | MIC-03 |  |
| 55 | C1 | MIC-03 |  |
| 56 | C5 | MIC-02 |  |
| 57 | C3 | MIC-04 |  |
| 58 | C6 | MIC-06 |  |
| 59 | C4 | MIC-05 |  |
| 60 | C2 | MIC-01 |  |

</details>

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 7, 15, 19, 36, 45, 50, 55 | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 9, 16, 22, 32, 39, 52, 60 | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 2, 11, 26, 28, 42, 54, 57 | 0 | 0 h | 0 h | 0 | 20 h |
| C4 | 1, 13, 21, 29, 38, 48, 59 | 0 | 0 h | 0 h | 0 | 20 h |
| C5 | 3, 12, 23, 30, 37, 46, 56 | 0 | 0 h | 0 h | 0 | 20 h |
| C6 | 8, 17, 25, 31, 44, 47, 58 | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 59,93 ms, vehículos 1,19 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 60; fijas por regla: 0.
- Búsqueda independiente al azar durante 30 s (480 453 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e10-e"></a>

### E10-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 35 y vehículo a 35 de 60 filas. No garantiza haber revisado todo: hay más de 16 giras movibles. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 6 choferes, 60 giras, 7 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15).

<details><summary>Ver las 60 giras</summary>

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | sáb 9 05:30 | 09:30 | 3 | 7 |  |
| 2 | sáb 16 12:30 | 21:00 | 2 | 12 |  |
| 3 | lun 18 13:00 | 19:30 | 3 | 8 |  |
| 4 | mié 13 12:00 | 16:00 | 3 | 2 |  |
| 5 | jue 7 12:00 | 19:00 | 4 | 3 |  |
| 6 | jue 7 10:00 | 17:30 | 4 | 10 |  |
| 7 | lun 18 09:30 | 13:00 | 2 | 3 |  |
| 8 | vie 8 08:30 | 13:30 | 1 | 4 |  |
| 9 | jue 14 08:00 | 15:00 | 4 | 9 |  |
| 10 | lun 11 06:30 | 14:30 | 2 | 11 |  |
| 11 | vie 15 12:30 | 16:00 | 4 | 9 |  |
| 12 | lun 18 09:00 | 14:30 | 1 | 3 |  |
| 13 | lun 11 11:00 | 18:30 | 4 | 11 |  |
| 14 | sáb 16 07:00 | 14:00 | 4 | 4 |  |
| 15 | sáb 16 11:30 | 17:00 | 3 | 6 |  |
| 16 | sáb 16 09:30 | dom 17 15:00 | 4 | 2 |  |
| 17 | lun 11 09:00 | mar 12 14:00 | 2 | 14 |  |
| 18 | mar 12 12:30 | 16:00 | 2 | 4 |  |
| 19 | vie 8 06:30 | dom 10 13:00 | 6 | 12 | Servicios Generales |
| 20 | dom 10 12:30 | 20:30 | 3 | 4 |  |
| 21 | sáb 9 11:00 | 18:00 | 6 | 6 | Servicios Generales |
| 22 | sáb 9 06:30 | 11:30 | 1 | 3 |  |
| 23 | lun 11 08:30 | 17:30 | 2 | 14 |  |
| 24 | mié 13 05:30 | 09:30 | 3 | 12 |  |
| 25 | mié 13 08:00 | 13:00 | 2 | 8 |  |
| 26 | sáb 16 10:00 | 17:30 | 7 | 10 |  |
| 27 | lun 18 07:30 | 16:00 | 3 | 9 |  |
| 28 | sáb 16 10:30 | 19:30 | 1 | 5 |  |
| 29 | mar 12 07:30 | 10:30 | 3 | 2 |  |
| 30 | sáb 16 09:30 | 13:30 | 3 | 6 |  |
| 31 | jue 7 11:00 | 16:00 | 3 | 1 |  |
| 32 | sáb 9 08:30 | 14:00 | 3 | 5 |  |
| 33 | vie 15 05:00 | 12:30 | 1 | 2 |  |
| 34 | vie 15 13:00 | 19:30 | 3 | 2 |  |
| 35 | jue 14 09:00 | 13:00 | 3 | 5 |  |
| 36 | dom 10 09:30 | 14:30 | 3 | 14 |  |
| 37 | dom 10 12:00 | 18:30 | 3 | 4 |  |
| 38 | lun 18 06:30 | 15:30 | 6 | 5 | Servicios Generales |
| 39 | sáb 16 08:00 | 16:30 | 2 | 1 |  |
| 40 | dom 17 05:00 | 08:30 | 3 | 1 |  |
| 41 | lun 18 05:30 | 10:00 | 2 | 6 |  |
| 42 | mar 12 05:00 | 11:30 | 2 | 1 |  |
| 43 | dom 17 07:30 | 14:30 | 3 | 1 |  |
| 44 | sáb 9 08:00 | 11:00 | 3 | 5 |  |
| 45 | lun 11 13:00 | 21:00 | 2 | 7 |  |
| 46 | lun 11 05:00 | 10:30 | 3 | 12 |  |
| 47 | jue 7 12:00 | 18:00 | 3 | 2 |  |
| 48 | sáb 16 12:00 | 21:00 | 2 | 4 |  |
| 49 | lun 18 11:00 | 16:00 | 6 | 1 | Servicios Generales |
| 50 | lun 11 08:30 | 14:00 | 3 | 7 |  |
| 51 | vie 15 08:00 | 12:30 | 3 | 3 |  |
| 52 | dom 17 09:30 | 13:00 | 1 | 13 |  |
| 53 | lun 18 06:00 | 11:00 | 4 | 14 |  |
| 54 | mié 13 10:00 | 13:30 | 1 | 7 |  |
| 55 | mar 12 12:30 | 16:00 | 1 | 14 |  |
| 56 | sáb 16 11:30 | 16:30 | 2 | 4 |  |
| 57 | dom 17 12:30 | 21:00 | 2 | 5 |  |
| 58 | dom 10 08:00 | 12:30 | 1 | 1 |  |
| 59 | sáb 16 09:00 | 16:30 | 2 | 4 |  |
| 60 | dom 17 08:00 | 15:30 | 7 | 3 | Servicios Generales |

</details>

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 32 |
| 4. Llenar el sobresueldo | asignaciones hechas: 11 |
| 5. Repartir lo que queda | asignaciones hechas: 15 |
| 6. Reacomodar | cambios probados: 982; cambios aceptados: 21 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 1 722 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | parejas de choferes revisadas: 15; ramas descartadas porque rompen una regla: 8 010; combinaciones completas puntuadas: 27 224; revisiones cortadas por tope de esfuerzo: 15 |
| 8. Último rescate de prioridad 1 | rescates probados: 12; asignaciones hechas: 12 |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G22: pueden [C1,C2,C3,C4,C5,C6] -> cubre C1
pone G22 a C1
obligatoria G58: pueden [C1,C2,C3,C4,C5,C6] -> cubre C1
pone G58 a C1
pone G33 a C1
pone G38 a C1
... y 61 líneas más del mismo tipo
```

</details>

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 4): C2 lleva 0 h, le sirven [G17,G23,G45,G41] > C3 lleva 0 h, le sirven [G17,G23,G45,G41] > C4 lleva 0 h, le sirven [G17,G23,G45,G41] > C5 lleva 0 h, le sirven [G17,G23,G45,G41] > C6 lleva 0 h, le sirven [G17,G23,G45,G41]
pone G17 a C2
pone G23 a C3
pone G45 a C4
pone G41 a C5
turnos (prioridad interna 5): C6 lleva 0 h, le sirven [G34] > C3 lleva 1 h, le sirven [G34] > C5 lleva 2 h, le sirven [G34] > C2 lleva 4 h, le sirven [G34] > C4 lleva 4,5 h, le sirven [G34]
... y 10 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G8: en orden de preferencia [C4 (día libre, extras 0 h, descanso 71,5 h, acumulado 4,5 h) > C3 (día libre, extras 0 h, descanso 67 h, acumulado 5,5 h) > C5 (día libre, extras 0 h, descanso 63,5 h, acumulado 4,5 h) > C2 (día libre, extras 0 h, descanso 15 h, acumulado 5 h) > C6 (día libre, extras 0 h, descanso 13,5 h, acumulado 7,5 h) > C1 (día libre, extras 9,5 h, descanso 14,5 h, acumulado 20 h)] -> elige C4
pone G8 a C4
G12: en orden de preferencia [C4 (día libre, extras 0 h, descanso 156 h, acumulado 4,5 h) > C2 (día libre, extras 0 h, descanso 139 h, acumulado 5 h) > C6 (día libre, extras 0 h, descanso 61,5 h, acumulado 7,5 h)] | descartados [C1: se le cruza con otra gira; C3: se le cruza con otra gira; C5: se le cruza con otra gira] -> elige C4
pone G12 a C4
G19: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: se le cruza con otra gira; C5: tendría extras sin el 95 % de sobresueldo; C6: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
G21: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C2: tendría extras sin el 95 % de sobresueldo; C3: tendría extras sin el 95 % de sobresueldo; C4: tendría extras sin el 95 % de sobresueldo; C5: tendría extras sin el 95 % de sobresueldo; C6: tendría extras sin el 95 % de sobresueldo] -> queda sin chofer
... y 76 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G6 de C2 a C5
rechaza G6 de C2 a C4
rechaza G47 de C1 a C2, G6 de C2 a C1
rechaza G31 de C3 a C2, G6 de C2 a C3
rechaza G6 de C2 a C4, G8 de C4 a C2
rechaza G4 de C4 a C2, G6 de C2 a C4
... y 1 101 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 28946, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G19 de nadie a C1 -> no válido
prueba G19 de nadie a C2 -> no válido
prueba G19 de nadie a C3 -> no válido
prueba G19 de nadie a C4 -> no válido
prueba G19 de nadie a C5 -> no válido
prueba G19 de nadie a C6 -> no válido
... y 1 691 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 58 (límite para revisar todo: 16)
combinación G6=C6 G31=C3 G47=C1 G5=C4 G19=- G8=C2 G1=- G22=C1 G44=- G32=- G21=C2 G58=C1 G36=- G37=- G20=- G46=C1 G10=C5 G23=C3 G50=C6 G17=C4 G13=- G45=C2 G42=C1 G29=C6 ... -> no válida
combinación G6=C6 G31=C3 G47=C1 G5=C4 G19=- G8=C2 G1=- G22=C1 G44=- G32=- G21=C2 G58=C1 G36=- G37=- G20=- G46=C1 G10=C5 G23=C3 G50=C6 G17=C4 G13=- G45=C2 G42=C1 G29=C6 ... -> no válida
combinación G6=C6 G31=C3 G47=C1 G5=C4 G19=- G8=C2 G1=- G22=C1 G44=- G32=- G21=C2 G58=C1 G36=- G37=- G20=- G46=- G10=C5 G23=C3 G50=C6 G17=C4 G13=- G45=C2 G42=C1 G29=C6 ... -> no válida
combinación G6=C6 G31=C3 G47=C1 G5=C4 G19=- G8=C2 G1=- G22=C1 G44=- G32=- G21=C2 G58=C1 G36=- G37=- G20=- G46=- G10=C5 G23=C3 G50=C6 G17=C4 G13=- G45=C2 G42=C1 G29=C6 ... -> no válida
combinación G6=C6 G31=C3 G47=C1 G5=C4 G19=- G8=C2 G1=- G22=C1 G44=- G32=- G21=C2 G58=C1 G36=- G37=- G20=- G46=C1 G10=C5 G23=C3 G50=C6 G17=C4 G13=- G45=C2 G42=C1 G29=C6 ... -> no válida
... y 27 219 líneas más del mismo tipo
```

</details>

<details><summary>8. Último rescate de prioridad 1: detalle</summary>

```text
prueba rescatar G28 con C1
pone G28 a C1
quita G28 a C1
prueba rescatar G28 con C4
pone G28 a C4
quita G28 a C4
... y 30 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G8: recibe MIC-01 (intentos: 1)
   G22: recibe MIC-01 (intentos: 1)
   G58: recibe MIC-01 (intentos: 1)
   G33: recibe MIC-01 (intentos: 1)
   G12: recibe MIC-01 (intentos: 1)
   G38: recibe MIC-02 (intentos: 1)
   ... 29 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 51 cifras
- Cambios probados al reacomodar: 982
- Repartos probados moviendo giras en la búsqueda: 1 722
- Repartos completos puntuados en la revisión de combinaciones: 27 224
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 35 de 60. Con vehículo: 35 de 60.

<details><summary>Ver el resultado gira por gira</summary>

| Gira | Chofer | Vehículo | Observación |
|---|---|---|---|
| 1 | - | - | El chofer C1 ya está asignado a la gira 22 (del 09/05/2026 06:30 al 09/05/2026 11:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 2 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 3 | C3 | MIC-04 |  |
| 4 | C3 | MIC-03 |  |
| 5 | C4 | MIC-03 |  |
| 6 | C6 | MIC-04 |  |
| 7 | C6 | MIC-04 |  |
| 8 | C2 | MIC-01 |  |
| 9 | C4 | MIC-02 |  |
| 10 | C5 | MIC-01 |  |
| 11 | C3 | MIC-02 |  |
| 12 | C2 | MIC-01 |  |
| 13 | - | - | El chofer C1 ya trabaja 5.5 horas el 11/05/2026 y esta gira le suma 7.5, lo que supera el máximo de 12 horas por día. El chofer C2 ya está asignado a la gira 45 (del 11/05/2026 13:00 al 11/05/2026 21:00), que se cruza con las fechas de esta gira. (+4 motivos) |
| 14 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 15 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 16 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 17 | C4 | MIC-03 |  |
| 18 | C3 | MIC-02 |  |
| 19 | - | - | El chofer C1 ya está asignado a la gira 22 (del 09/05/2026 06:30 al 09/05/2026 11:30), que se cruza con las fechas de esta gira. El chofer C2 ya está asignado a la gira 8 (del 08/05/2026 08:30 al 08/05/2026 13:30), que se cruza con las fechas de esta gira. (+4 motivos) |
| 20 | - | - | El chofer C1 ya trabaja 4.5 horas el 10/05/2026 y esta gira le suma 8, lo que supera el máximo de 12 horas por día. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 21 | - | - | El chofer C1 ya está asignado a la gira 22 (del 09/05/2026 06:30 al 09/05/2026 11:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 22 | C1 | MIC-01 |  |
| 23 | C3 | MIC-02 |  |
| 24 | C1 | MIC-01 |  |
| 25 | C2 | MIC-02 |  |
| 26 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 27 | C4 | MIC-05 |  |
| 28 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 29 | C6 | MIC-02 |  |
| 30 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 31 | C3 | MIC-01 |  |
| 32 | - | - | El chofer C1 ya está asignado a la gira 22 (del 09/05/2026 06:30 al 09/05/2026 11:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 33 | C1 | MIC-01 |  |
| 34 | C6 | MIC-01 |  |
| 35 | C5 | MIC-01 |  |
| 36 | - | - | El chofer C1 ya está asignado a la gira 58 (del 10/05/2026 08:00 al 10/05/2026 12:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 37 | - | - | El chofer C1 ya está asignado a la gira 58 (del 10/05/2026 08:00 al 10/05/2026 12:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 38 | C1 | MIC-02 |  |
| 39 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 40 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 41 | C5 | MIC-03 |  |
| 42 | C1 | MIC-01 |  |
| 43 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 44 | - | - | El chofer C1 ya está asignado a la gira 22 (del 09/05/2026 06:30 al 09/05/2026 11:30), que se cruza con las fechas de esta gira. La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 45 | C2 | MIC-04 |  |
| 46 | C1 | MIC-04 |  |
| 47 | C1 | MIC-02 |  |
| 48 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 49 | C5 | MIC-03 |  |
| 50 | C6 | MIC-05 |  |
| 51 | C2 | MIC-02 |  |
| 52 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 53 | C3 | MIC-06 |  |
| 54 | C6 | MIC-01 |  |
| 55 | C5 | MIC-01 |  |
| 56 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 57 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 58 | C1 | MIC-01 |  |
| 59 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |
| 60 | - | - | La asignación genera horas extra y el chofer C1 aún no alcanza el 95% de su sobresueldo del mes (lleva 12 de 28 horas). La asignación genera horas extra y el chofer C2 aún no alcanza el 95% de su sobresueldo del mes (lleva 4.5 de 28 horas). (+4 motivos) |

</details>

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 47, 22, 58, 46, 42, 24, 33, 38 | 0 | 12 h | 9,5 h | 1 | 16,5 h |
| C2 | 8, 45, 25, 51, 12 | 0 | 4,5 h | 0 h | 0 | 35 h |
| C3 | 31, 23, 18, 4, 11, 53, 3 | 1 | 5,5 h | 0 h | 0 | 2 h |
| C4 | 5, 17, 9, 27 | 0 | 6,5 h | 0 h | 0 | 42 h |
| C5 | 10, 55, 35, 41, 49 | 1 | 3 h | 0 h | 0 | 1 h |
| C6 | 6, 50, 29, 54, 34, 7 | 0 | 4 h | 0 h | 0 | 17,5 h |

Avisos del programa:

- Gira 22: Asignada a C1 con sobresueldo al 42.8% (12 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.
- Gira 58: Asignada a C1 con sobresueldo al 42.8% (12 de 28 horas). Ningún otro chofer pudo cubrirla llegando al 95%.

**Comprobaciones independientes**

- Tiempo: choferes 193,86 ms, vehículos 0,98 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: C1 tiene extras sin el 95 % de sobresueldo (excepción permitida por obligatoria de fin de semana).
- Giras que se pueden mover: 58; fijas por regla: 2.
- Búsqueda independiente al azar durante 30 s (349 392 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

## Escenario 11: 441 giras y 12 choferes

441 giras y 12 choferes, del tamaño de un mes real. La revisión por parejas no actúa: o los movimientos gastan antes los 500 000 repartos (B y E) o cada pareja supera las 30 giras (A, C y D). En B, C y E la búsqueda al azar mejoró detalles: descanso en B y E, y un día de doble gira en C.

| Caso | Qué prueba | Choferes | Giras | Con chofer / con vehículo (de las filas) | ¿Revisó todo? | Repartos completos puntuados | Movimientos probados | Tiempo choferes | Comprobación |
|---|---|---|---|---|---|---|---|---|---|
| [E11-A](#e11-a) | Horarios iguales | 12 | 441 | 441 / 441 de 441 | No (parejas demasiado grandes) | 0 | 94 419 | 22,1 s | No se halló mejor |
| [E11-B](#e11-b) | Horarios y prioridades variados | 12 | 441 | 377 / 377 de 441 | No (tope en los movimientos) | 0 | 500 141 | 25,8 s | Hay uno mejor (descanso) |
| [E11-C](#e11-c) | Restricciones de vehículo | 12 | 441 | 347 / 359 de 441 | No (parejas demasiado grandes) | 0 | 420 194 | 19,6 s | Hay uno mejor (doble gira) |
| [E11-D](#e11-d) | Faltan choferes | 12 | 441 | 252 / 252 de 441 | No (parejas demasiado grandes) | 0 | 40 346 | 3,4 s | No se halló mejor |
| [E11-E](#e11-e) | Mes mezclado | 12 | 441 | 349 / 349 de 441 | No (tope en los movimientos) | 0 | 500 163 | 29,6 s | Hay uno mejor (descanso) |

<a id="e11-a"></a>

### E11-A. Horarios iguales

**Qué se comprueba:** Muchas opciones empatadas.

**Qué pasó:** Dio chofer a 441 y vehículo a 441 de 441 filas. No garantiza haber revisado todo: son más de 16 giras movibles y cada pareja de choferes supera las 30, así que tampoco revisó parejas. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 12 choferes, 441 giras, 13 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |
| C7 | 07:30 - 16:30 | ninguna |
| C8 | 07:30 - 16:30 | ninguna |
| C9 | 07:30 - 16:30 | ninguna |
| C10 | 07:30 - 16:30 | ninguna |
| C11 | 07:30 - 16:30 | ninguna |
| C12 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15), MIC-08 (microbús, 15), MIC-09 (microbús, 15), MIC-10 (microbús, 15), MIC-11 (microbús, 15), MIC-12 (microbús, 15), MIC-13 (microbús, 15).

Primeras 10 giras (las 441 completas están en [datos/E11-A-giras.csv](datos/E11-A-giras.csv)):

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 2 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 4 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 5 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 6 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 7 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 8 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 9 | lun 4 07:00 | 12:00 | 2 | 3 |  |
| 10 | lun 4 07:00 | 12:00 | 2 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 360 |
| 5. Repartir lo que queda | asignaciones hechas: 81 |
| 6. Reacomodar | cambios probados: 7 821 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 94 419 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | nada que hacer |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C10 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C11 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C12 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C2 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C3 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C4 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C5 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C6 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C7 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C8 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...] > C9 lleva 0 h, le sirven [G421,G422,G423,G424,G425,G426,G427,G428,...]
pone G421 a C1
pone G422 a C10
pone G423 a C11
pone G424 a C12
pone G425 a C2
... y 384 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G340: en orden de preferencia [C1 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C10 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C11 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C12 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C2 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C3 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C4 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C5 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C6 (día libre, extras 0 h, descanso 13 h, acumulado 28 h)] | descartados [C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C1
pone G340 a C1
G341: en orden de preferencia [C10 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C11 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C12 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C2 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C3 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C4 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C5 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C6 (día libre, extras 0 h, descanso 13 h, acumulado 28 h)] | descartados [C1: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C10
pone G341 a C10
G342: en orden de preferencia [C11 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C12 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C2 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C3 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C4 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C5 (día libre, extras 0 h, descanso 13 h, acumulado 28 h) > C6 (día libre, extras 0 h, descanso 13 h, acumulado 28 h)] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C11
pone G342 a C11
... y 156 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G421 de C1 a C10, G422 de C10 a C1
rechaza G421 de C1 a C11, G423 de C11 a C1
rechaza G421 de C1 a C12, G424 de C12 a C1
rechaza G421 de C1 a C2, G425 de C2 a C1
rechaza G421 de C1 a C3, G426 de C3 a C1
rechaza G421 de C1 a C4, G427 de C4 a C1
... y 7 815 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 94419, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G433 de C1 a C7 -> no mejora
prueba G433 de C1 a C7, G16 de C1 a C4 -> no mejora
prueba G433 de C1 a C7, G40 de C1 a C12 -> no mejora
prueba G433 de C1 a C7, G76 de C1 a C7 -> no mejora
prueba G433 de C1 a C7, G100 de C1 a C4 -> no mejora
prueba G433 de C1 a C7, G124 de C1 a C12 -> no mejora
... y 94 413 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 441 (límite para revisar todo: 16)
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G421: recibe MIC-01 (intentos: 1)
   G422: recibe MIC-02 (intentos: 1)
   G423: recibe MIC-03 (intentos: 1)
   G424: recibe MIC-04 (intentos: 1)
   G425: recibe MIC-05 (intentos: 1)
   G426: recibe MIC-06 (intentos: 1)
   ... 435 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 492 cifras
- Cambios probados al reacomodar: 7 821
- Repartos probados moviendo giras en la búsqueda: 94 419
- Repartos completos puntuados en la revisión de combinaciones: 0
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 441 de 441. Con vehículo: 441 de 441.

Resultado completo en [datos/E11-A-resultado.csv](datos/E11-A-resultado.csv).

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C2 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C3 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C4 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C5 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C6 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C7 | 36 giras | 15 | 28 h | 5 h | 0 | 1 h |
| C8 | 36 giras | 15 | 28 h | 5 h | 0 | 1 h |
| C9 | 36 giras | 15 | 28 h | 5 h | 0 | 1 h |
| C10 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C11 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |
| C12 | 37 giras | 16 | 28 h | 6,5 h | 0 | 1 h |

**Comprobaciones independientes**

- Tiempo: choferes 22099,82 ms, vehículos 140,41 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 441; fijas por regla: 0.
- Búsqueda independiente al azar durante 150 s (305 656 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e11-b"></a>

### E11-B. Horarios y prioridades variados

**Qué se comprueba:** Cada reparto puntúa distinto: descanso, sobresueldo y prioridades.

**Qué pasó:** Dio chofer a 377 y vehículo a 377 de 441 filas. No garantiza haber revisado todo: gastó su tope moviendo giras, antes de revisar parejas. La comprobación independiente **sí encontró un reparto mejor**.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 12 choferes, 441 giras, 13 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |
| C7 | 07:30 - 16:30 | ninguna |
| C8 | 07:30 - 16:30 | ninguna |
| C9 | 07:30 - 16:30 | ninguna |
| C10 | 07:30 - 16:30 | ninguna |
| C11 | 07:30 - 16:30 | ninguna |
| C12 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15), MIC-08 (microbús, 15), MIC-09 (microbús, 15), MIC-10 (microbús, 15), MIC-11 (microbús, 15), MIC-12 (microbús, 15), MIC-13 (microbús, 15).

Primeras 10 giras (las 441 completas están en [datos/E11-B-giras.csv](datos/E11-B-giras.csv)):

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 06:30 | 11:00 | 3 | 3 |  |
| 2 | lun 4 05:00 | 10:30 | 3 | 3 |  |
| 3 | lun 4 05:00 | 13:30 | 4 | 3 |  |
| 4 | lun 4 07:00 | 13:30 | 4 | 3 |  |
| 5 | lun 4 07:00 | 10:30 | 2 | 3 |  |
| 6 | lun 4 09:30 | 16:00 | 4 | 3 |  |
| 7 | lun 4 08:30 | 13:30 | 2 | 3 |  |
| 8 | lun 4 12:00 | 15:30 | 2 | 3 |  |
| 9 | lun 4 05:30 | 10:30 | 3 | 3 |  |
| 10 | lun 4 11:00 | 14:00 | 4 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 185 |
| 5. Repartir lo que queda | asignaciones hechas: 166 |
| 6. Reacomodar | cambios probados: 10 001; cambios aceptados: 454 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1; asignaciones hechas: 118 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 500 141; mejoras aplicadas: 122 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C1 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C10 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C11 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C12 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C2 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C3 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C4 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C5 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C6 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C7 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C8 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...] > C9 lleva 0 h, le sirven [G422,G429,G431,G432,G433,G438,G441,G5,...]
pone G422 a C1
pone G429 a C10
pone G431 a C11
pone G432 a C12
pone G433 a C2
... y 198 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G423: en orden de preferencia [C9 (día libre, extras 0 h, descanso 61,5 h, acumulado 28 h) > C10 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 27 h)] | descartados [C1: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira] -> elige C9
pone G423 a C9
G425: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> queda sin chofer
G7: en orden de preferencia [C11 (día libre, extras 0 h, descanso 40 h, acumulado 27 h) > C6 (día libre, extras 0 h, descanso 23,5 h, acumulado 27 h) > C8 (día libre, extras 0 h, descanso 20 h, acumulado 28 h)] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C7: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C11
pone G7 a C11
G8: en orden de preferencia [C6 (día libre, extras 0 h, descanso 21,5 h, acumulado 27 h) > C8 (día libre, extras 0 h, descanso 18 h, acumulado 28 h) > C10 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 27 h) > C1 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 28 h) > C5 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 28 h) > C9 (ya trabaja ese día, extras 0 h, descanso 1,5 h, acumulado 28 h) > C4 (ya trabaja ese día, extras 0 h, descanso 1 h, acumulado 27 h)] | descartados [C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C7: se le cruza con otra gira] -> elige C6
... y 506 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G426 de C10 a C4, G434 de nadie a C10
ACEPTA G435 de C3 a C8
ACEPTA G440 de C7 a C2
ACEPTA G10 de C4 a C1
rechaza G13 de C3 a C12
rechaza G13 de C3 a C7
... y 10 472 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500141, mejoras 122, revisó todo: no, llegó al tope: sí
quita G422 a C1
quita G154 a C1
quita G29 a C1
quita G32 a C1
quita G51 a C1
... y 293 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G72 de nadie a C1 -> no válido
prueba G72 de nadie a C10 -> no válido
prueba G72 de nadie a C11 -> no válido
prueba G72 de nadie a C12 -> no válido
prueba G72 de nadie a C2 -> no válido
prueba G72 de nadie a C3 -> no válido
... y 499 688 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G422: recibe MIC-01 (intentos: 1)
   G423: recibe MIC-02 (intentos: 1)
   G425: recibe MIC-03 (intentos: 1)
   G429: recibe MIC-02 (intentos: 1)
   G431: recibe MIC-01 (intentos: 1)
   G432: recibe MIC-04 (intentos: 1)
   ... 371 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 492 cifras
- Cambios probados al reacomodar: 10 001
- Repartos probados moviendo giras en la búsqueda: 500 141
- Repartos completos puntuados en la revisión de combinaciones: 0
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 377 de 441. Con vehículo: 377 de 441.

Resultado completo en [datos/E11-B-resultado.csv](datos/E11-B-resultado.csv).

Ejemplos de giras sin chofer:

- Gira 3: El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:30 al 04/05/2026 13:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 16 (del 04/05/2026 10:00 al 04/05/2026 15:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 4: El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:30 al 04/05/2026 13:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 16 (del 04/05/2026 10:00 al 04/05/2026 15:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 6: El chofer C1 ya está asignado a la gira 7 (del 04/05/2026 08:30 al 04/05/2026 13:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 16 (del 04/05/2026 10:00 al 04/05/2026 15:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 24: El chofer C1 ya está asignado a la gira 31 (del 05/05/2026 05:00 al 05/05/2026 13:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 34 (del 05/05/2026 11:30 al 05/05/2026 15:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 29: El chofer C1 ya está asignado a la gira 31 (del 05/05/2026 05:00 al 05/05/2026 13:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 34 (del 05/05/2026 11:30 al 05/05/2026 15:00), que se cruza con las fechas de esta gira. (+10 motivos)

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 30 giras | 9 | 28 h | 7,5 h | 0 | 0 h |
| C2 | 30 giras | 9 | 28 h | 7 h | 0 | 0 h |
| C3 | 31 giras | 10 | 28 h | 7 h | 0 | 0 h |
| C4 | 33 giras | 11 | 28 h | 7,5 h | 0 | 0 h |
| C5 | 31 giras | 9 | 28 h | 7,5 h | 0 | 0 h |
| C6 | 31 giras | 10 | 28 h | 7 h | 0 | 0 h |
| C7 | 30 giras | 9 | 28 h | 7,5 h | 0 | 0 h |
| C8 | 31 giras | 10 | 28 h | 7,5 h | 0 | 0 h |
| C9 | 32 giras | 10 | 28 h | 7,5 h | 0 | 0 h |
| C10 | 37 giras | 15 | 28 h | 7,5 h | 0 | 0 h |
| C11 | 30 giras | 9 | 28 h | 7 h | 0 | 0 h |
| C12 | 31 giras | 9 | 28 h | 7 h | 0 | 0 h |

**Comprobaciones independientes**

- Tiempo: choferes 25792,22 ms, vehículos 65,41 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 441; fijas por regla: 0.
- Búsqueda independiente al azar durante 150 s (301 674 intentos) partiendo del resultado del programa: **encontró repartos mejores** (3 mejoras encadenadas). Solo cambia el espacio entre giras (índice 91,4558 a 91,4364, menor es más descanso).

  | Criterio | Programa | Mejor hallado |
  |---|---|---|
  | Giras movibles atendidas | 377 | 377 |
  | Horas que faltan para el 95 % | 0 | 0 |
  | Días con doble gira | 120 | 120 |
  | Desigualdad de extras (menor es mejor) | 638,75 | 638,75 |
  | Cercanía entre giras (menor es mejor) | 91,46 | 91,44 |

<a id="e11-c"></a>

### E11-C. Restricciones de vehículo

**Qué se comprueba:** Algunos choferes no manejan ciertos vehículos y varias giras ya traen vehículo.

**Qué pasó:** Dio chofer a 347 y vehículo a 359 de 441 filas. No garantiza haber revisado todo: son más de 16 giras movibles y cada pareja de choferes supera las 30, así que tampoco revisó parejas. La comprobación independiente **sí encontró un reparto mejor**.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 12 choferes, 441 giras, 13 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | no maneja microbús |
| C3 | 07:30 - 16:30 | no maneja sedán |
| C4 | 07:30 - 16:30 | no maneja microbús |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | no maneja microbús |
| C7 | 07:30 - 16:30 | ninguna |
| C8 | 07:30 - 16:30 | no maneja microbús |
| C9 | 07:30 - 16:30 | no maneja sedán |
| C10 | 07:30 - 16:30 | no maneja microbús |
| C11 | 07:30 - 16:30 | ninguna |
| C12 | 07:30 - 16:30 | no maneja microbús |

Vehículos: MIC-01 (microbús, 15), SED-02 (sedán, 4), SED-03 (sedán, 4), MIC-04 (microbús, 15), SED-05 (sedán, 4), SED-06 (sedán, 4), MIC-07 (microbús, 15), SED-08 (sedán, 4), SED-09 (sedán, 4), MIC-10 (microbús, 15), SED-11 (sedán, 4), SED-12 (sedán, 4), MIC-13 (microbús, 15).

Primeras 10 giras (las 441 completas están en [datos/E11-C-giras.csv](datos/E11-C-giras.csv)):

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 05:30 | 12:00 | 2 | 3 |  |
| 2 | lun 4 08:00 | 15:30 | 4 | 3 | ya trae MIC-04 |
| 3 | lun 4 11:30 | 16:30 | 3 | 3 |  |
| 4 | lun 4 05:00 | 12:30 | 3 | 3 | ya trae SED-09 |
| 5 | lun 4 10:00 | 16:30 | 2 | 3 | ya trae MIC-01 |
| 6 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 7 | lun 4 07:00 | 15:00 | 4 | 3 | ya trae SED-08 |
| 8 | lun 4 05:30 | 09:00 | 4 | 3 | ya trae SED-05 |
| 9 | lun 4 06:00 | 15:00 | 3 | 3 |  |
| 10 | lun 4 10:30 | 17:00 | 4 | 3 |  |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | asignaciones hechas: 188 |
| 5. Repartir lo que queda | asignaciones hechas: 139 |
| 6. Reacomodar | cambios probados: 8 788; cambios aceptados: 347 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 2; asignaciones hechas: 120 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 420 194; mejoras aplicadas: 139 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | nada que hacer |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 3): C3 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G19,G22,...] > C9 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G19,G22,...] > C10 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C12 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C2 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C4 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C6 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C8 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C1 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C11 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C5 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...] > C7 lleva 0 h, le sirven [G424,G432,G434,G1,G11,G12,G14,G19,...]
pone G424 a C3
pone G432 a C9
pone G434 a C10
pone G1 a C12
pone G11 a C2
... y 201 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G423: en orden de preferencia [C7 (día libre, extras 0 h, descanso 66,5 h, acumulado 27 h)] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C7
pone G423 a C7
G428: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> queda sin chofer
G431: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> queda sin chofer
G438: en orden de preferencia [] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira; C11: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> queda sin chofer
G5: en orden de preferencia [C3 (día libre, extras 0 h, descanso 12,5 h, acumulado 28 h) > C11 (ya trabaja ese día, extras 0 h, descanso 1 h, acumulado 27 h)] | descartados [C1: se le cruza con otra gira; C10: no puede manejar ese vehículo; C12: no puede manejar ese vehículo; C2: no puede manejar ese vehículo; C4: no puede manejar ese vehículo; C5: se le cruza con otra gira; C6: no puede manejar ese vehículo; C7: se le cruza con otra gira; C8: no puede manejar ese vehículo; C9: se le cruza con otra gira] -> elige C3
... y 500 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
ACEPTA G425 de C1 a nadie, G428 de nadie a C1
ACEPTA G433 de C9 a C4
ACEPTA G433 de C4 a C12, G436 de C12 a C4
ACEPTA G431 de nadie a C8, G439 de C8 a nadie
ACEPTA G15 de nadie a C5, G7 de C5 a nadie
ACEPTA G21 de nadie a C11, G8 de C11 a C10
... y 9 457 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 360129, mejoras 139, revisó todo: no, llegó al tope: no
quita G337 a C1
quita G353 a C1
quita G35 a C1
quita G279 a C1
quita G236 a C1
... y 328 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G437 de nadie a C1 -> no válido
prueba G437 de nadie a C10 -> no válido
prueba G437 de nadie a C11 -> no válido
prueba G437 de nadie a C12 -> no válido
prueba G437 de nadie a C2 -> no válido
prueba G437 de nadie a C4 -> no válido
... y 419 530 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 441 (límite para revisar todo: 16)
giras que se pueden mover en este momento: 441 (límite para revisar todo: 16)
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (3 pasadas)</summary>

```text
-- pasada de vehículos
   G423: recibe SED-02 (intentos: 1)
   G424: recibe MIC-01 (intentos: 1)
   G428: recibe SED-05 (intentos: 1)
   G431: recibe SED-08 (intentos: 1)
   G432: recibe MIC-04 (intentos: 1)
   G434: recibe SED-11 (intentos: 1)
   ... 239 líneas más
-- pasada de vehículos
   G273: sin vehículo (intentos: 1)
   G50: sin vehículo (intentos: 1)
   G63: sin vehículo (intentos: 1)
   G153: sin vehículo (intentos: 1)
   G163: sin vehículo (intentos: 1)
   G272: sin vehículo (intentos: 1)
   ... 13 líneas más
-- pasada de choferes
   [4. Llenar el sobresueldo]
   gira 273 con varios viajes: no se logra completar (intentos: 1)
   gira 50 con varios viajes: no se logra completar (intentos: 1)
   gira 63 con varios viajes: no se logra completar (intentos: 1)
   gira 153 con varios viajes: no se logra completar (intentos: 1)
   ... 15 líneas más
   [5. Repartir lo que queda]
   gira 273 con varios viajes: no se logra completar (intentos: 1)
   gira 50 con varios viajes: no se logra completar (intentos: 1)
   gira 63 con varios viajes: no se logra completar (intentos: 1)
   gira 153 con varios viajes: no se logra completar (intentos: 1)
   ... 15 líneas más
   [6. Reacomodar]
   gira 273 con varios viajes: no se logra completar (intentos: 1)
   gira 50 con varios viajes: no se logra completar (intentos: 1)
   gira 63 con varios viajes: no se logra completar (intentos: 1)
   gira 153 con varios viajes: no se logra completar (intentos: 1)
   ... 34 líneas más
   [7. Búsqueda del mejor reparto]
   fin de la vuelta: repartos puntuados 1, mejoras 0, revisó todo: sí, llegó al tope: no
   [7b. Búsqueda: revisión de TODAS las combinaciones]
   giras que se pueden mover en este momento: 0 (límite para revisar todo: 16)
   combinación G424=C9 G433=C10 G436=C4 G437=C12 G423=C1 G428=C2 G434=C8 G431=C5 G440=C11 G432=C3 G438=C6 G422=C7 G427=C10 G435=C4 G4=C10 G1=C7 G8=C5 G9=C12 G14=C6 G17=C11 G13=C4 G2=C9 G6=C2 G15=C3 ... -> no mejora
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 492 cifras
- Cambios probados al reacomodar: 8 788
- Repartos probados moviendo giras en la búsqueda: 420 194
- Repartos completos puntuados en la revisión de combinaciones: 0
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 347 de 441. Con vehículo: 359 de 441.

Resultado completo en [datos/E11-C-resultado.csv](datos/E11-C-resultado.csv).

Ejemplos de giras sin chofer:

- Gira 7: El chofer C1 ya está asignado a la gira 18 (del 04/05/2026 09:30 al 04/05/2026 18:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 4 (del 04/05/2026 05:00 al 04/05/2026 12:30), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 10: El chofer C1 ya está asignado a la gira 18 (del 04/05/2026 09:30 al 04/05/2026 18:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 4 (del 04/05/2026 05:00 al 04/05/2026 12:30), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 20: El chofer C1 ya está asignado a la gira 18 (del 04/05/2026 09:30 al 04/05/2026 18:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 4 (del 04/05/2026 05:00 al 04/05/2026 12:30), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 21: El chofer C1 ya está asignado a la gira 18 (del 04/05/2026 09:30 al 04/05/2026 18:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 4 (del 04/05/2026 05:00 al 04/05/2026 12:30), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 33: El chofer C1 ya está asignado a la gira 22 (del 05/05/2026 05:30 al 05/05/2026 11:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 26 (del 05/05/2026 06:00 al 05/05/2026 14:30), que se cruza con las fechas de esta gira. (+10 motivos)

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 31 giras | 10 | 28 h | 0 h | 0 | 0 h |
| C2 | 29 giras | 8 | 28 h | 0 h | 0 | 0 h |
| C3 | 25 giras | 4 | 28 h | 0 h | 0 | 0 h |
| C4 | 30 giras | 8 | 28 h | 0 h | 0 | 0 h |
| C5 | 30 giras | 9 | 28 h | 0,5 h | 0 | 0 h |
| C6 | 32 giras | 9 | 28 h | 0,5 h | 0 | 0 h |
| C7 | 26 giras | 5 | 28 h | 0 h | 0 | 0,5 h |
| C8 | 30 giras | 9 | 28 h | 0 h | 0 | 0 h |
| C9 | 28 giras | 7 | 28 h | 0,5 h | 0 | 0 h |
| C10 | 29 giras | 8 | 28 h | 1 h | 0 | 0 h |
| C11 | 28 giras | 7 | 28 h | 1 h | 0 | 0 h |
| C12 | 29 giras | 7 | 28 h | 0,5 h | 0 | 0 h |

**Comprobaciones independientes**

- Tiempo: choferes 19582,98 ms, vehículos 902,41 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 441; fijas por regla: 0.
- Búsqueda independiente al azar durante 150 s (336 436 intentos) partiendo del resultado del programa: **encontró repartos mejores** (21 mejoras encadenadas). Mismas giras atendidas, pero con menos días de doble gira (91 a 90).

  | Criterio | Programa | Mejor hallado |
  |---|---|---|
  | Giras movibles atendidas | 347 | 347 |
  | Horas que faltan para el 95 % | 0 | 0 |
  | Días con doble gira | 91 | 90 |
  | Desigualdad de extras (menor es mejor) | 3 | 2 |
  | Cercanía entre giras (menor es mejor) | 76,89 | 77,05 |

<a id="e11-d"></a>

### E11-D. Faltan choferes

**Qué se comprueba:** Más giras simultáneas que choferes: obliga a decidir por prioridad.

**Qué pasó:** Dio chofer a 252 y vehículo a 252 de 441 filas. No garantiza haber revisado todo: son más de 16 giras movibles y cada pareja de choferes supera las 30, así que tampoco revisó parejas. La comprobación independiente no encontró nada mejor, sin poder demostrar que sea el óptimo.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 12 choferes, 441 giras, 22 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |
| C7 | 07:30 - 16:30 | ninguna |
| C8 | 07:30 - 16:30 | ninguna |
| C9 | 07:30 - 16:30 | ninguna |
| C10 | 07:30 - 16:30 | ninguna |
| C11 | 07:30 - 16:30 | ninguna |
| C12 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15), MIC-08 (microbús, 15), MIC-09 (microbús, 15), MIC-10 (microbús, 15), MIC-11 (microbús, 15), MIC-12 (microbús, 15), MIC-13 (microbús, 15), MIC-14 (microbús, 15), MIC-15 (microbús, 15), MIC-16 (microbús, 15), MIC-17 (microbús, 15), MIC-18 (microbús, 15), MIC-19 (microbús, 15), MIC-20 (microbús, 15), MIC-21 (microbús, 15), MIC-22 (microbús, 15).

Primeras 10 giras (las 441 completas están en [datos/E11-D-giras.csv](datos/E11-D-giras.csv)):

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 2 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 3 | lun 4 08:00 | 12:00 | 4 | 3 |  |
| 4 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 5 | lun 4 08:00 | 12:00 | 2 | 3 |  |
| 6 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 7 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 8 | lun 4 08:00 | 12:00 | 1 | 10 |  |
| 9 | lun 4 08:00 | 12:00 | 3 | 3 |  |
| 10 | lun 4 08:00 | 12:00 | 1 | 10 |  |

**Quién quedó atendido según la prioridad** (cada gira compite con las de su mismo día)

| Orden | Giras | Atendidas |
|---|---|---|
| 1. Prioridad 1 con menos de 5 pasajeros | 87 | 87 |
| 2. Prioridad 1 con 5 o más | 94 | 94 |
| 3. Prioridad 2 | 98 | 67 |
| 4. Prioridad 3 | 85 | 4 |
| 5. Prioridad 4 | 77 | 0 |

Comprobado día por día: ninguna gira libre tiene más prioridad que una atendida.

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | nada que hacer |
| 4. Llenar el sobresueldo | nada que hacer |
| 5. Repartir lo que queda | asignaciones hechas: 252 |
| 6. Reacomodar | cambios probados: 3 024 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 40 346 |
| 7b. Búsqueda: revisión por parejas de choferes (NO es completa) | nada que hacer |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G426: en orden de preferencia [C1 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C10 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C11 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C12 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C7 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C8 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C9 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] -> elige C1
pone G426 a C1
G433: en orden de preferencia [C10 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C11 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C12 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C7 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C8 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C9 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira] -> elige C10
pone G433 a C10
G439: en orden de preferencia [C11 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C12 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C2 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C3 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C4 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C5 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C6 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C7 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C8 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h) > C9 (día libre, extras 0 h, descanso sin otras giras, acumulado 0 h)] | descartados [C1: se le cruza con otra gira; C10: se le cruza con otra gira] -> elige C11
pone G439 a C11
... y 876 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G46 de C3 a nadie, G50 de nadie a C3
rechaza G46 de C3 a C1, G58 de C1 a C3
rechaza G44 de C10 a C3, G46 de C3 a C10
rechaza G46 de C3 a C11, G48 de C11 a C3
rechaza G46 de C3 a C12, G60 de C12 a C3
rechaza G46 de C3 a C2, G61 de C2 a C3
... y 3 396 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 40346, mejoras 0, revisó todo: no, llegó al tope: no
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G440 de nadie a C1 -> no válido
prueba G440 de nadie a C10 -> no válido
prueba G440 de nadie a C11 -> no válido
prueba G440 de nadie a C12 -> no válido
prueba G440 de nadie a C2 -> no válido
prueba G440 de nadie a C3 -> no válido
... y 40 151 líneas más del mismo tipo
```

</details>

<details><summary>7b. Búsqueda: revisión por parejas de choferes (NO es completa): detalle</summary>

```text
giras que se pueden mover en este momento: 441 (límite para revisar todo: 16)
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G426: recibe MIC-01 (intentos: 1)
   G433: recibe MIC-02 (intentos: 1)
   G439: recibe MIC-03 (intentos: 1)
   G17: recibe MIC-01 (intentos: 1)
   G21: recibe MIC-02 (intentos: 1)
   G29: recibe MIC-01 (intentos: 1)
   ... 246 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 492 cifras
- Cambios probados al reacomodar: 3 024
- Repartos probados moviendo giras en la búsqueda: 40 346
- Repartos completos puntuados en la revisión de combinaciones: 0
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: no

**Resultado final**

Con chofer: 252 de 441. Con vehículo: 252 de 441.

Resultado completo en [datos/E11-D-resultado.csv](datos/E11-D-resultado.csv).

Ejemplos de giras sin chofer:

- Gira 1: El chofer C1 ya está asignado a la gira 8 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 10 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 3: El chofer C1 ya está asignado a la gira 8 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 10 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 4: El chofer C1 ya está asignado a la gira 8 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 10 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 6: El chofer C1 ya está asignado a la gira 8 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 10 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 7: El chofer C1 ya está asignado a la gira 8 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 10 (del 04/05/2026 08:00 al 04/05/2026 12:00), que se cruza con las fechas de esta gira. (+10 motivos)

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C2 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C3 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C4 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C5 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C6 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C7 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C8 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C9 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C10 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C11 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |
| C12 | 21 giras | 0 | 0 h | 0 h | 0 | 20 h |

**Comprobaciones independientes**

- Tiempo: choferes 3389,67 ms, vehículos 71,16 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 441; fijas por regla: 0.
- Búsqueda independiente al azar durante 150 s (566 034 intentos) partiendo del resultado del programa: **no encontró nada mejor** (esto no demuestra que sea el óptimo).

<a id="e11-e"></a>

### E11-E. Mes mezclado

**Qué se comprueba:** Entre semana, fines de semana, varios días, prioridades y grupos distintos.

**Qué pasó:** Dio chofer a 349 y vehículo a 349 de 441 filas. No garantiza haber revisado todo: gastó su tope moviendo giras, antes de revisar parejas. La comprobación independiente **sí encontró un reparto mejor**.

**Datos** - mayo 2026, 21 días hábiles (tope de sobresueldo 28 h; 95 % = 26,6 h). 12 choferes, 441 giras, 13 vehículos.

| Chofer | Horario | Condiciones |
|---|---|---|
| C1 | 07:30 - 16:30 | ninguna |
| C2 | 07:30 - 16:30 | ninguna |
| C3 | 07:30 - 16:30 | ninguna |
| C4 | 07:30 - 16:30 | ninguna |
| C5 | 07:30 - 16:30 | ninguna |
| C6 | 07:30 - 16:30 | ninguna |
| C7 | 07:30 - 16:30 | ninguna |
| C8 | 07:30 - 16:30 | ninguna |
| C9 | 07:30 - 16:30 | ninguna |
| C10 | 07:30 - 16:30 | ninguna |
| C11 | 07:30 - 16:30 | ninguna |
| C12 | 07:30 - 16:30 | ninguna |

Vehículos: MIC-01 (microbús, 15), MIC-02 (microbús, 15), MIC-03 (microbús, 15), MIC-04 (microbús, 15), MIC-05 (microbús, 15), MIC-06 (microbús, 15), MIC-07 (microbús, 15), MIC-08 (microbús, 15), MIC-09 (microbús, 15), MIC-10 (microbús, 15), MIC-11 (microbús, 15), MIC-12 (microbús, 15), MIC-13 (microbús, 15).

Primeras 10 giras (las 441 completas están en [datos/E11-E-giras.csv](datos/E11-E-giras.csv)):

| Gira | Salida | Regreso | Prio. | Pas. | Notas |
|---|---|---|---|---|---|
| 1 | dom 24 09:30 | 14:00 | 3 | 1 |  |
| 2 | lun 18 10:30 | 19:30 | 3 | 9 |  |
| 3 | mié 6 08:30 | 14:30 | 1 | 14 |  |
| 4 | dom 24 06:30 | 13:00 | 6 | 2 | Servicios Generales |
| 5 | dom 24 10:30 | 18:30 | 3 | 11 |  |
| 6 | mié 27 08:00 | 11:00 | 6 | 10 |  |
| 7 | jue 21 10:00 | 14:00 | 1 | 11 |  |
| 8 | mar 5 09:30 | 16:30 | 3 | 8 |  |
| 9 | sáb 23 05:00 | 10:00 | 2 | 2 |  |
| 10 | lun 11 06:30 | 13:00 | 6 | 9 | Servicios Generales |

**Pasos del programa (choferes)**

| Etapa | Qué hizo |
|---|---|
| 1. El responsable maneja su gira | nada que hacer |
| 2. Periféricas | nada que hacer |
| 3. Obligatorias de fin de semana | asignaciones hechas: 51 |
| 4. Llenar el sobresueldo | asignaciones hechas: 104 |
| 5. Repartir lo que queda | asignaciones hechas: 182 |
| 6. Reacomodar | cambios probados: 9 425; cambios aceptados: 355 |
| 7. Búsqueda del mejor reparto | vueltas de búsqueda: 1; asignaciones hechas: 220 |
| 7a. Búsqueda: movimientos (mover, intercambiar, encadenar) | repartos probados con un movimiento: 500 163; mejoras aplicadas: 314 |
| 8. Último rescate de prioridad 1 | nada que hacer |

<details><summary>3. Obligatorias de fin de semana: detalle</summary>

```text
obligatoria G265: pueden [C1,C10,C11,C12,C2,C3,C4,C5,C6,C7,C8,C9] -> cubre C1
pone G265 a C1
obligatoria G58: pueden [C1,C10,C11,C12,C2,C3,C4,C5,C6,C7,C8,C9] -> cubre C1
pone G58 a C1
obligatoria G60: pueden [C10,C11,C12,C2,C3,C4,C5,C6,C7,C8,C9] -> cubre C10
pone G60 a C10
... y 53 líneas más del mismo tipo
```

</details>

<details><summary>4. Llenar el sobresueldo: detalle</summary>

```text
turnos (prioridad interna 1): C2 lleva 0 h, le sirven [G92] > C3 lleva 0 h, le sirven [G92] > C4 lleva 0 h, le sirven [G92] > C5 lleva 0 h, le sirven [G92] > C6 lleva 0 h, le sirven [G92] > C7 lleva 0 h, le sirven [G92] > C8 lleva 0 h, le sirven [G92] > C9 lleva 0 h, le sirven [G92]
pone G92 a C2
turnos (prioridad interna 2): C3 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C4 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C5 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C6 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C7 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C8 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C9 lleva 0 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194] > C2 lleva 2,5 h, le sirven [G20,G264,G403,G290,G361,G133,G233,G194]
pone G20 a C3
pone G264 a C4
pone G403 a C5
... y 116 líneas más del mismo tipo
```

</details>

<details><summary>5. Repartir lo que queda: detalle</summary>

```text
G11: en orden de preferencia [C10 (día libre, extras 12 h, descanso 47,5 h, acumulado 39 h)] | descartados [C1: se le cruza con otra gira; C11: pasaría de 12 h ese día; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C10
pone G11 a C10
G315: en orden de preferencia [C12 (día libre, extras 4 h, descanso 15 h, acumulado 31 h) > C11 (día libre, extras 7,5 h, descanso 15 h, acumulado 35 h) > C1 (día libre, extras 28 h, descanso 19 h, acumulado 55 h)] | descartados [C10: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C4: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira; C9: se le cruza con otra gira] -> elige C12
pone G315 a C12
G426: en orden de preferencia [C11 (día libre, extras 7,5 h, descanso 16,5 h, acumulado 35 h) > C1 (día libre, extras 28 h, descanso 19 h, acumulado 55 h) > C9 (ya trabaja ese día, extras 0 h, descanso 0,5 h, acumulado 27 h) > C4 (ya trabaja ese día, extras 0 h, descanso 0 h, acumulado 28 h)] | descartados [C10: se le cruza con otra gira; C12: se le cruza con otra gira; C2: se le cruza con otra gira; C3: se le cruza con otra gira; C5: se le cruza con otra gira; C6: se le cruza con otra gira; C7: se le cruza con otra gira; C8: se le cruza con otra gira] -> elige C11
pone G426 a C11
... y 566 líneas más del mismo tipo
```

</details>

<details><summary>6. Reacomodar: detalle</summary>

```text
rechaza G299 de C5 a C1
rechaza G126 de C4 a C5, G299 de C5 a C4
ACEPTA G311 de C1 a C4, G345 de C4 a C1
rechaza G226 de C10 a C8
ACEPTA G226 de C10 a C1, G355 de C1 a C10
ACEPTA G120 de C1 a C5, G35 de C5 a C1
... y 9 953 líneas más del mismo tipo
```

</details>

<details><summary>7. Búsqueda del mejor reparto: detalle</summary>

```text
fin de la vuelta: repartos puntuados 500163, mejoras 314, revisó todo: no, llegó al tope: sí
quita G250 a C1
quita G130 a C1
quita G208 a C1
quita G439 a C1
quita G236 a C1
... y 530 líneas más del mismo tipo
```

</details>

<details><summary>7a. Búsqueda: movimientos (mover, intercambiar, encadenar): detalle</summary>

```text
prueba G71 de nadie a C1 -> no válido
prueba G71 de nadie a C10 -> no válido
prueba G71 de nadie a C11 -> no válido
prueba G71 de nadie a C12 -> no válido
prueba G71 de nadie a C2 -> no válido
prueba G71 de nadie a C3 -> no válido
... y 499 442 líneas más del mismo tipo
```

</details>

**Pasos del programa (vehículos)**

<details><summary>Detalle de la parte de vehículos (1 pasada)</summary>

```text
-- pasada de vehículos
   G265: recibe MIC-01 (intentos: 1)
   G11: recibe MIC-01 (intentos: 1)
   G250: recibe MIC-01 (intentos: 1)
   G108: recibe MIC-01 (intentos: 1)
   G315: recibe MIC-02 (intentos: 1)
   G426: recibe MIC-03 (intentos: 1)
   ... 343 líneas más
```

</details>

**Combinaciones**

- Posibles en teoría (cada gira puede ir a cualquier chofer o quedar libre): un número de 492 cifras
- Cambios probados al reacomodar: 9 425
- Repartos probados moviendo giras en la búsqueda: 500 163
- Repartos completos puntuados en la revisión de combinaciones: 0
- ¿Garantiza haber revisado todo?: **No**
- ¿Llegó a algún tope de esfuerzo?: sí

**Resultado final**

Con chofer: 349 de 441. Con vehículo: 349 de 441.

Resultado completo en [datos/E11-E-resultado.csv](datos/E11-E-resultado.csv).

Ejemplos de giras sin chofer:

- Gira 1: Con esta gira el chofer C1 trabajaría 4 fines de semana del mes, por encima del máximo de 3 por chofer. El chofer C10 ya está asignado a la gira 282 (del 24/05/2026 05:30 al 26/05/2026 14:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 5: Con esta gira el chofer C1 trabajaría 4 fines de semana del mes, por encima del máximo de 3 por chofer. El chofer C10 ya está asignado a la gira 282 (del 24/05/2026 05:30 al 26/05/2026 14:00), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 21: El chofer C1 ya está asignado a la gira 265 (del 02/05/2026 13:00 al 02/05/2026 17:00), que se cruza con las fechas de esta gira. Con esta gira el chofer C10 trabajaría 4 fines de semana del mes, por encima del máximo de 3 por chofer. (+10 motivos)
- Gira 24: El chofer C1 ya está asignado a la gira 278 (del 29/05/2026 10:30 al 29/05/2026 19:30), que se cruza con las fechas de esta gira. El chofer C10 ya está asignado a la gira 234 (del 27/05/2026 06:30 al 29/05/2026 15:30), que se cruza con las fechas de esta gira. (+10 motivos)
- Gira 25: Con esta gira el chofer C1 trabajaría 4 fines de semana del mes, por encima del máximo de 3 por chofer. El chofer C10 ya está asignado a la gira 413 (del 31/05/2026 08:00 al 31/05/2026 16:00), que se cruza con las fechas de esta gira. (+10 motivos)

| Chofer | Giras | Días con 2 o más | Sobresueldo | Extras | Fines de semana | Descanso más corto |
|---|---|---|---|---|---|---|
| C1 | 27 giras | 5 | 28 h | 55,5 h | 3 | 0 h |
| C2 | 33 giras | 6 | 28 h | 55 h | 3 | 0 h |
| C3 | 29 giras | 7 | 28 h | 55 h | 3 | 0,5 h |
| C4 | 26 giras | 3 | 28 h | 55,5 h | 3 | 0 h |
| C5 | 28 giras | 5 | 28 h | 55,5 h | 3 | 0 h |
| C6 | 31 giras | 6 | 28 h | 55 h | 3 | 0 h |
| C7 | 29 giras | 6 | 28 h | 55,5 h | 3 | 0 h |
| C8 | 31 giras | 7 | 28 h | 55,5 h | 3 | 0 h |
| C9 | 33 giras | 7 | 28 h | 55 h | 3 | 0 h |
| C10 | 22 giras | 2 | 28 h | 55,5 h | 3 | 1,5 h |
| C11 | 32 giras | 7 | 28 h | 55 h | 3 | 0 h |
| C12 | 28 giras | 4 | 28 h | 55,5 h | 3 | 0 h |

**Comprobaciones independientes**

- Tiempo: choferes 29648,97 ms, vehículos 57,07 ms.
- Repetido con los mismos datos: mismo resultado.
- Reglas en el resultado final: ninguna incumplida.
- Giras que se pueden mover: 433; fijas por regla: 8.
- Búsqueda independiente al azar durante 150 s (279 292 intentos) partiendo del resultado del programa: **encontró repartos mejores** (7 mejoras encadenadas). Solo cambia el espacio entre giras (índice 55,0720 a 54,7079, menor es más descanso).

  | Criterio | Programa | Mejor hallado |
  |---|---|---|
  | Giras movibles atendidas | 341 | 341 |
  | Horas que faltan para el 95 % | 0 | 0 |
  | Días con doble gira | 65 | 65 |
  | Desigualdad de extras (menor es mejor) | 36686,75 | 36686,75 |
  | Cercanía entre giras (menor es mejor) | 55,07 | 54,71 |

## Hallazgos que conviene revisar

| # | Hallazgo | Dónde se ve |
|---|---|---|
| 1 | Cuando una obligatoria de fin de semana no se atiende por el tope de 60 horas extra, el motivo mostrado habla del 95 % de sobresueldo, regla que a esas giras no se les aplica | [E1-C18](#e1-c18) |
| 2 | En un mes grande la revisión por parejas no llega a ocurrir: o los movimientos gastan antes los 500 000 repartos, o cada pareja supera las 30 giras | [E11-A](#e11-a), [E11-B](#e11-b), [E11-C](#e11-c) |
| 3 | En meses medianos la revisión por parejas se corta por su tope de esfuerzo en las parejas revisadas | [E10-B](#e10-b) |
| 4 | El chofer se elige antes que el vehículo: una gira puede quedar con chofer y sin vehículo, y el programa no prueba cambiar de chofer | [E1-C04](#e1-c04) |
| 5 | El descanso pesa antes que repartir parejo el sobresueldo: un chofer puede quedar con 5 horas y otro con 0 | [E1-C12](#e1-c12) |
| 6 | A una fila repetida se le copia el chofer y el vehículo de la original, aunque no cuente | [E1-C21](#e1-c21) |
| 7 | Cuando faltan vehículos para muchas giras simultáneas, el motivo informado es el límite de búsqueda | Límite de la búsqueda de vehículos |

Los puntos 1 y 7 son mensajes que confunden. Los demás describen cómo funciona hoy, y cambiarlos es una decisión tuya.

## Cómo se hicieron las pruebas y qué no cubren

**Cómo**

- Se ejecutó el mismo proceso de "Autoasignar choferes y vehículos": primero choferes y después vehículos, con una base de datos simulada.
- Para registrar los pasos se usó una copia del programa con anotaciones, fuera del proyecto. En los 78 casos dio el mismo resultado que el programa sin anotaciones.
- La búsqueda independiente usa las mismas reglas y el mismo criterio de comparación del programa. Comprueba **qué tan bien busca**, no si las reglas son las correctas.
- Con hasta 18 giras movibles se intentó una fuerza bruta propia de 40 segundos. Cuando no terminó o el mes era mayor, se probó mejorar el resultado al azar durante 15, 30 o 150 segundos.
- En los 78 casos, el reparto que se verificó coincide con el del proceso completo en las giras de un solo viaje.

**No se probó**

- La pantalla, el asistente paso a paso y el recálculo después de cambios hechos a mano.
- La base de datos real ni datos reales de un mes.
- Horario ordinario distinto por día, días hábiles distintos por chofer y horas editadas a mano.
- Préstamos de vehículo y contratación externa.
- El tope de intentos de las giras con varios vehículos.

Los tiempos grandes de la tabla de tamaños se midieron llamando solo al reparto de choferes y vehículos, sin la pantalla ni la base de datos.
