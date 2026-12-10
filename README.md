# Parqueadero El Parque — Trabajo final: refactorización con SOLID

## Parte 1. Análisis de violaciones SOLID

A continuación se registra al menos una violación de cada uno de los cinco principios SOLID encontrada en el código base.

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|-----------|----------------|-----------------------|-------------------------------------|
| **SRP**<br>Single Responsibility Principle | `ParqueaderoService` (toda la clase): `registrarEntrada`, `registrarSalida`, `cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional` | Una sola clase concentra múltiples responsabilidades: registrar entradas/salidas, calcular tarifas, aplicar descuentos, gestionar medios de pago, cerrar caja, generar reporte mensual, enviar correos promocionales, persistir registros y formatear la salida por consola. | Cualquier cambio en una responsabilidad (por ejemplo, cambiar el formato del tiquete o añadir un nuevo reporte) obliga a tocar una clase enorme, aumentando el riesgo de romper lo que ya funciona. |
| **OCP**<br>Open/Closed Principle | `ParqueaderoService.registrarEntrada` y `registrarSalida` | Se usan `switch` sobre `vehiculo.getTipo()` (`"CARRO"`, `"MOTO"`, `"BICICLETA"`) y `if/else` con `instanceof` sobre medio de pago (`"EFECTIVO"`, `"TARJETA"`, `"NEQUI"`). El código no está abierto para extensión sin modificación. | Añadir un nuevo tipo de vehículo (Camioneta) o un nuevo medio de pago (Daviplata) obliga a modificar los `switch`/`if` existentes en `ParqueaderoService`, violando el principio de estar abierto para extensión pero cerrado para modificación. |
| **LSP**<br>Liskov Substitution Principle | `Bicicleta.getPlaca()` y `ClienteMensualidad.pagar()` | `Bicicleta.getPlaca()` lanza `UnsupportedOperationException` ("Las bicicletas no tienen placa"). `ClienteMensualidad.pagar()` lanza `UnsupportedOperationException` ("Los clientes con mensualidad no pagan por evento"). Los subtipos no pueden ser sustituidos por su tipo base sin romper el contrato. | Cualquier código que itere sobre `Vehiculo` o `Cliente` asumiendo que `getPlaca()` o `pagar()` siempre funcionan fallará en runtime al encontrarse con una bicicleta o un cliente de mensualidad. |
| **ISP**<br>Interface Segregation Principle | `OperacionesParqueadero` implementada por `Taquillero` y `Administrador` | La interfaz expone 5 métodos para todos los roles. `Taquillero` no puede cerrar caja, generar reporte ni enviar promocionales (lanza `UnsupportedOperationException`). `Administrador` no puede registrar entradas ni salidas (lanza `UnsupportedOperationException`). | Segregar las responsabilidades por rol obliga a modificar la interfaz y las clases que la implementan cada vez que surja un nuevo rol con capacidades distintas. |
| **DIP**<br>Dependency Inversion Principle | `ParqueaderoService` (campos `repositorio` y `notificador`) | `ParqueaderoService` instancia directamente con `new` sus dependencias: `new RepositorioMemoria()` y `new NotificadorCorreo()`. Depende de implementaciones concretas, no de abstracciones. | No es posible sustituir el repositorio en memoria por una base de datos real, ni el notificador de correo por otro canal (SMS, WhatsApp), sin modificar el código de `ParqueaderoService`. |

## Parte 2. Refactorización

*En desarrollo: ver historial de commits.*

## Parte 3. Extensión (Camioneta y Daviplata)

*En desarrollo: ver historial de commits.*

## Cómo ejecutar

```bash
javac -d out src/parqueadero/**/*.java
java -cp out parqueadero.app.Main
```

La salida debe coincidir carácter por carácter con `salida-esperada.txt`.
