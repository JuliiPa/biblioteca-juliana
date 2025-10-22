# CU01 - Prestar copia de libro

Actores: Usuarios

## Flujo normal de eventos ("El Guión")
1. Actor ingresa codigo de la copia del libro
2. Sistema valida que exista una copia con ese codigo
3. Sistema valida que la copia este disponible
4. Actor ingresa codigo del usuario
5. Sistema valida que exista un usuario con ese codigo
6. Almacena un nuevo prestamo con el codigo de la copia, el codigo del libro y la fecha actual

## Flujos alternos ("Las Escepciones")

### 2. Cuando no existe copi con ese código
2.1. Muestra mensaje de error

2.2. Termina

### 3. Cuando la copia no esta disponible
3.1. Muestra mensaje "La copia no está disponible

3.2. Termina

### 5. Cuando no exista un usuario conese codigo
5.1. Muestra mensaje "No existe usuario con ese codigo"

5.2. Termina