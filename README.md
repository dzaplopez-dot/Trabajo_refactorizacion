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

Los cambios se aplicaron por etapas, con un commit por principio:

- **SRP** (`8073958`): se dividió `ParqueaderoService`, que concentraba todas las responsabilidades, en colaboradores con un único propósito: `CalculadoraTarifa` (cálculo de tarifas), `Caja` (medios de pago y cierre), `ImpresoraTiquetes` (formato de los tiquetes) y `ReporteMensual` (reporte). `ParqueaderoService` quedó como orquestador del registro de entradas y salidas.
- **OCP** (`a752055`): se reemplazaron los `switch` de tipo de vehículo y los `if/else` de medios de pago por polimorfismo. `Vehiculo` expone `getTipo`, `getIdentificador`, `getTarifaPorHora` y `getCupos`; `MedioPago` expone `getNombre`, `getEtiqueta`, `calcularTotal` y `generarReferencia`. Añadir un tipo o un medio nuevo ya no exige modificar la lógica existente.
- **LSP** (`89b1fd7`): se eliminaron los `UnsupportedOperationException`. `Bicicleta` usa `getIdentificador()` en lugar de una placa inexistente, y `ClienteMensualidad` sobrescribe `calcularTarifa`, `pagar` y `formatearValor`, de modo que puede sustituir a `Cliente` sin romper su contrato.
- **ISP** (`776ffd2`): se reemplazó la interfaz única `OperacionesParqueadero` por interfaces por rol (`RegistradorEntrada`, `RegistradorSalida`, `Cajero`, `GeneradorReporte`, `EnviadorPromociones`). Así, `Taquillero` y `Administrador` solo implementan las operaciones que realmente pueden realizar.
- **DIP** (`1b139ec`): `ParqueaderoService` depende de las abstracciones `Repositorio` y `Notificador` (y de los demás colaboradores), las cuales se construyen e inyectan en el punto de armado de la aplicación (`Main`), no con `new` dentro del servicio.

Al terminar la Parte 2, la salida era idéntica carácter por carácter a `salida-esperada.txt`.

## Parte 3. Extensión (Camioneta y Daviplata)

La arquitectura refactorizada permitió incorporar los dos cambios **sin modificar** los métodos existentes ni añadir condicionales sobre el tipo de vehículo o el medio de pago:

- **Camioneta** (`parqueadero.modelo.Camioneta`): nuevo `Vehiculo` identificado por placa, con tarifa de $5.000 por hora o fracción y 1 cupo. Se registró en la lista de tipos del reporte para que aparezca como `Camionetas:`.
- **Daviplata** (`parqueadero.pago.Daviplata`): nuevo `MedioPago` sin recargo, que genera la referencia `DAVIPLATA-<consecutivo>` a partir de 2001. Se registró en la lista de medios de la caja para que aparezca como `Daviplata:`.
- **Escenario**: se agregó la entrada de la camioneta `JKL321` de Jorge Perez a las 13:00 y su salida a las 15:30, pagada con Daviplata.

Con la extensión, el tiquete de la camioneta muestra `Valor: $15.000` y `Ref.: DAVIPLATA-2001`; el cierre de caja muestra `Daviplata: $15.000` con un total de `$30.654`; y el reporte mensual muestra `Camionetas: 1` e ingresos por `$30.654`.

## Cómo ejecutar

```bash
javac -d out $(find src -name "*.java")
java -cp out parqueadero.app.Main
```

La salida de la Parte 2 coincide con `salida-esperada.txt`; la Parte 3 la amplía con la camioneta y el pago por Daviplata.
