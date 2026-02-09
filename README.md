# SpeedFast - Sistema de Gestión de Entregas Concurrentes

## Descripción del Proyecto
Este proyecto forma parte de la actividad formativa de la **Semana 5** de la asignatura **Programación Orientada a Objetos II**. Consiste en una simulación de un sistema de despachos para la empresa **SpeedFast**, donde se implementan técnicas de programación concurrente para coordinar a múltiples repartidores accediendo a un recurso compartido (Zona de Carga).

El objetivo principal es aplicar mecanismos de **sincronización** en Java para evitar condiciones de carrera, garantizando que cada pedido sea procesado por un único hilo (repartidor).

## Características Técnicas
* **Concurrencia:** Uso de `Thread` y la interfaz `Runnable`.
* **Sincronización:** Implementación de métodos `synchronized` para controlar el acceso al recurso compartido.
* **Estructura Modular:** Organización del código en paquetes (`model`, `service`, `main`) siguiendo los principios de POO.
* **Colecciones:** Uso de `Queue` (LinkedList) para la gestión eficiente de pedidos.

## Estructura del Proyecto (Packages)
- **`com.speedfast.model`**: Contiene la clase `Pedido` y el enum `EstadoPedido`.
- **`com.speedfast.service`**: Contiene `ZonaDeCarga` (recurso compartido sincronizado) y `Repartidor` (lógica del hilo).
- **`com.speedfast.main`**: Contiene la clase `Main` que orquestra la simulación.

## Instrucciones de Ejecución
1. Clone este repositorio o descargue el archivo comprimido.
2. Abra el proyecto en **IntelliJ IDEA**.
3. Asegúrese de tener configurado el **JDK 17** o superior.
4. Ejecute la clase `Main` ubicada en `src/main/java/com/speedfast/main/Main.java`.

## Ejemplo de Salida en Consola
El sistema mostrará en tiempo real cómo los repartidores (Juan, Camila y Pedro) retiran los pedidos, cambian su estado a `EN_REPARTO`, simulan la entrega y finalmente los marcan como `ENTREGADO`. Al finalizar, se notificará que la zona de carga está vacía.

---
**Curso:** Analista Programador  
**Actividad:** Semana 5 - Sincronizando procesos en sistemas concurrentes.