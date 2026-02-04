package com.example.socketsinterfaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;

// /kick -> Expulsar miembro - 0.5 puntos - HECHO
// /roll -> Numero al azar - 1.5 puntos HECHO
// /shout -> Grito con texto resalto - 1.5 puntos
// /list -> Mostrar usuarios - 2 puntos - HECHO
// /clear -> Borrar todos los chats - 2.5 puntos - HECHO
// /nick -> Cambiar nombre ( Comprobar nombre esta libre ) - 3 puntos - HECHO
// /dm -> Enviar mensaje privado - 3 puntos - HECHO

import java.io.IOException;

public class HelloController {
   // Vinculación de IDs del FXML
    @FXML private Pane panelChat, panelConexion;
    @FXML private TextArea ventanaChat;
    @FXML private TextField contenedorMensaje, contenedorNombreUsuario;
    @FXML private Button botonEnviar, botonConexion, botonDesconectar;

    // Guardado de nombre de usuario
    String nombreUsuario;

    public void initialize() {
        // Iniciar el servidor al arrancar la app
        EchoServerMultihilo servidor = new EchoServerMultihilo(this);
        servidor.iniciarServidor();
        System.out.println("Servidor iniciado en puerto 8080...\n");

        botonConexion.setOnAction(e -> {
            nombreUsuario = contenedorNombreUsuario.getText();
            // Configurar cliente
            configurarPanelCliente(nombreUsuario, ventanaChat, contenedorMensaje, botonEnviar, botonDesconectar);
            panelConexion.setDisable(true);
            panelConexion.setVisible(false);
            panelChat.setDisable(false);
            panelChat.setVisible(true);
        });
    }

    private void configurarPanelCliente(String nombreUsuario, TextArea ventanaChat, TextField contenedorMensaje, Button botonEnviar, Button botonDesconectar) {
        final ClienteInterfaz[] cliente = {null};
        cliente[0] = new ClienteInterfaz("localhost", 8080, ventanaChat, nombreUsuario);
        new Thread(cliente[0]).start();

        botonEnviar.setOnAction(e -> {
            if (cliente[0] != null) {
                cliente[0].enviarMensaje(contenedorMensaje.getText());
                contenedorMensaje.clear();
            }
        });

        botonDesconectar.setOnAction(e -> {
            try {
                cliente[0].desconexion();
                System.exit(0);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }
}