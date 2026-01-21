package com.example.socketsinterfaz;

import javafx.application.Platform;
import javafx.scene.control.TextArea;

import java.io.*;
import java.net.Socket;

public class ClienteInterfaz implements Runnable {
    private String host;
    private int puerto;
    private TextArea areaChat; // Referencia para actualizar la UI
    private PrintWriter salida;
    private Socket socket;
    private String nombreUsuario;

    public ClienteInterfaz(String host, int puerto, TextArea areaChat, String nombreUsuario) {
        this.host = host;
        this.puerto = puerto;
        this.areaChat = areaChat;
        this.nombreUsuario = nombreUsuario;
    }

    public void enviarMensaje(String msg) {
        if (salida != null) {
            salida.println(msg);
        }
    }

    @Override
    public void run() {
        try {
            socket = new Socket(host, puerto);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            salida = new PrintWriter(socket.getOutputStream(), true);

            enviarMensaje(nombreUsuario);

            String respuesta;
            while ((respuesta = entrada.readLine()) != null) {
                String finalRespuesta = respuesta;
                Platform.runLater(() -> areaChat.appendText(finalRespuesta + "\n"));
            }
        } catch (IOException e) {
            //Platform.runLater(() -> areaChat.appendText("Error: Desconectado del servidor.\n")); // Desactivado para no interferir con el boton de desconectar
        }
    }

    public void desconexion() throws IOException {
        socket.close();
        Platform.runLater(() -> areaChat.appendText("Te has desconectado.\n"));
    }
}