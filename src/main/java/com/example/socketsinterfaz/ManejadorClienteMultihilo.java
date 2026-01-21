package com.example.socketsinterfaz;

import java.io.*;
import java.net.*;

import javafx.application.Platform;

public class ManejadorClienteMultihilo implements Runnable {
    private final Socket socket;
    private String nombreUsuario;
    private final HelloController controller; // Referencia a la UI

    public ManejadorClienteMultihilo(Socket socket, HelloController controller) {
        this.socket = socket;
        this.controller = controller;
    }

    @Override
    public void run() {
        PrintWriter salida = null;
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            salida = new PrintWriter(socket.getOutputStream(), true);

            this.nombreUsuario = entrada.readLine();

            EchoServerMultihilo.clientes.add(salida);

            salida.println("¡Bienvenido! " + nombreUsuario + "!");
            Platform.runLater(() -> System.out.println(nombreUsuario + " conectado!\n"));

            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                final String msgFinal = mensaje;
                // Actualización del log del servidor en la UI
                Platform.runLater(() -> System.out.println("[" + nombreUsuario + "]: " + msgFinal + "\n"));

                for (PrintWriter cliente : EchoServerMultihilo.clientes) {
                    cliente.println("[" + nombreUsuario + "] " + msgFinal);
                }
                // if (mensaje.equalsIgnoreCase("salir")) break; // Innecsario por boton desconectar
            }
        } catch (IOException e) {
            Platform.runLater(() -> System.out.println("Error " + nombreUsuario + "\n"));
        } finally {
            if (salida != null) EchoServerMultihilo.clientes.remove(salida);
            Platform.runLater(() -> System.out.println(nombreUsuario + " se ha desconectado.\n"));

            // Aviso a otros clientes
            for (PrintWriter cliente : EchoServerMultihilo.clientes) {
                cliente.println(nombreUsuario + " ha abandonado el chat.");
            }
            try { socket.close(); } catch (IOException e) { e.printStackTrace(); }
        }
    }
}