# Multi-Threaded Group Chat

Group Chat Sockets es un sistema de comunicación distribuida en tiempo real diseñado bajo la arquitectura Cliente-Servidor. El sistema permite la interacción simultánea de múltiples usuarios mediante el uso de sockets y una gestión eficiente de hilos (multithreading) para garantizar una comunicación fluida y sin bloqueos, integrada con una interfaz moderna en JavaFX.

## Características principales:

  - **Interfaz Multiusuario Interactiva** – Experiencia de usuario intuitiva diseñada con JavaFX y FXML, separando totalmente la lógica de red de la presentación visual para una mayor mantenibilidad.

  - **Gestión de Alias y Conexión** – Sistema de registro inicial que permite a cada usuario elegir un identificador único antes de entrar a la sala, facilitando el reconocimiento entre participantes.

  - **Comunicación en Tiempo Real** – Implementación de Sockets TCP/IP para el intercambio instantáneo de mensajes, asegurando que la información llegue de forma íntegra a todos los clientes conectados.

  - **Servidor Multihilo Avanzado** – Lógica de servidor basada en Thread Pools y Client Handlers individuales, lo que permite gestionar decenas de conexiones simultáneas sin degradar el rendimiento del sistema.

  - **Notificaciones de Estado** – Sistema de eventos que informa automáticamente a la sala cuando un nuevo usuario se une o cuando alguien abandona la conversación, manteniendo el control del quórum.

  - **Arquitectura en Capas (MVC)** – Organización del código siguiendo el patrón Modelo-Vista-Controlador, aislando la gestión de hilos de la actualización de la interfaz de usuario.

  - **Actualización Segura de UI** – Uso de mecanismos asíncronos (Platform.runLater) para actualizar el área de chat, evitando excepciones de concurrencia y bloqueos en la interfaz gráfica.

  - **Gestión de Errores y Robustez** – Control estricto de excepciones de red y desconexiones repentinas, permitiendo que el servidor siga operando aunque un cliente pierda la conexión de forma inesperada.

  - **Historial de Sesión Dinámico** – El sistema mantiene el flujo de la conversación visible para el usuario, diferenciando visualmente entre mensajes propios y ajenos.

## Tecnologías utilizadas:

  - **Lenguaje principal:** Java

  - **Interfaz gráfica:** JavaFX + FXML

  - **Protocolo de red:** Sockets TCP/IP

## Imágenes en ejecución:

### Acceso y Configuración
<img width="495" height="625" alt="imagen" src="https://github.com/user-attachments/assets/7790596b-b305-4575-baab-e18c3c03c833" />

### Entorno de Chat y Concurrencia
<img width="998" height="612" alt="imagen" src="https://github.com/user-attachments/assets/386e4fe7-808c-478a-898d-7d2b39bc4055" />

### Aviso de Desconexión
<img width="493" height="624" alt="imagen" src="https://github.com/user-attachments/assets/d2891736-4290-4ce8-8601-76dd164cdaad" />
