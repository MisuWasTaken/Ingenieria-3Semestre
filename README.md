# Sistema de reservas Atacama Domes

Sistema simple que permite registrar domos, mostrar domos disponibles, crear reservas, consultar reservas, cancelar reservas y validar reglas básicas como capacidad, fechas y disponibilidad.  
Todas las rutas pueden ser usadas desde Postman usando el puerto: 8080

## Integrantes

- Francisco Riveros
- Damián Díaz
- Georgina Vargas
- Vicente Perez

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- XAMPP / phpMyAdmin
- Lombok
- Maven
- Postman
- GitHub

## Requisitos

Para ejecutar el proyecto se necesita:

- Java 21
- Maven
- XAMPP
- MySQL
- Visual Studio Code
- Postman

## Ejecucion

1. Abrir XAMPP.
2. Iniciar Apache y MySQL.
3. Abrir el proyecto en Visual Studio Code.
4. Revisar la configuración de la base de datos en `application.properties`.
5. Ejecutar el proyecto Spring Boot.
6. Probar las rutas desde Postman usando: http://localhost:8080

### Domos:

- GET /api/domos
- GET /api/domos/disponibles
- POST /api/domos
- PUT /api/domos/{id}/estado?estado=DISPONIBLE
- PUT /api/domos/{id}/estado?estado=MANTENIMIENTO
- PUT /api/domos/{id}/estado?estado=NO_DISPONIBLE
- DELETE /api/domos/{id}

### Reservas:

- GET /api/reservas
- GET /api/reservas/{id}
- POST /api/reservas
- PUT /api/reservas/{id}/cancelar

# Ejemplos de JSON:

### Crear domo:

```
{
  "nombre": "Domo Estrella",
  "sector": "Norte",
  "capacidad": 2,
  "precioNoche": 120000,
  "descripcion": "Domo con vista panorámica a las montañas, perfecto para una escapada romántica.",
  "estado": "DISPONIBLE"
}
```

### Crear domo en mantenimiento:

```
{
  "nombre": "Domo Serenidad",
  "sector": "Sur",
  "capacidad": 2,
  "precioNoche": 110000,
  "descripcion": "Tranquilo y acogedor, rodeado de bosques naturales.",
  "estado": "MANTENIMIENTO"
}
```

### Crear reserva:

```
{
  "nombreCliente": "Usuario Demo",
  "correoCliente": "usuario@test.cl",
  "fechaInicio": "2026-06-16",
  "fechaFin": "2026-06-20",
  "cantidadHuespedes": 2,
  "domoId": 1
}
```
## Testing

El proyecto fue probado localmente desde Postman.

Pruebas realizadas:

- Crear domos.
- Listar domos.
- Listar domos disponibles.
- Crear reserva válida.
- Listar reservas.
- Buscar reserva por ID.
- Cancelar reserva.
- Validar error por exceso de huéspedes.
- Validar error por fechas incorrectas.
- Validar error por domo inexistente.
- Validar error por domo en mantenimiento.

## Funcionamiento general

1. Se registran los domos del sistema.
2. Se puede consultar la lista completa de domos.
3. Se pueden consultar solamente los domos disponibles.
4. El cliente crea una reserva indicando nombre, correo, fechas, cantidad de huespedes y domo.
5. El sistema valida que el domo exista.
6. El sistema valida que el domo este disponible.
7. El sistema valida que la cantidad de huespedes no supere la capacidad del domo.
8. El sistema valida que la fecha de salida sea posterior a la fecha de entrada.
9. La reserva queda registrada con estado `CONFIRMADA`.
10. Una reserva puede ser cancelada cambiando su estado a `CANCELADA`. Para mantener un historial.
