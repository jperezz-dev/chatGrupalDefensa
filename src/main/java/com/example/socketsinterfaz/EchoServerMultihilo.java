package com.example.socketsinterfaz;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class EchoServerMultihilo {
    private static final int PUERTO = 8080;
    private static final int MAX_CLIENTES = 10; // Máximo de clientes concurrentes
    private static final AtomicInteger clientesConectados = new AtomicInteger(0);
    public static final ArrayList<PrintWriter> clientes = new ArrayList<>(); // Listado de clientes conectos
    private final HelloController controller;

    public EchoServerMultihilo(HelloController controller) {
        this.controller = controller;
    }

    public void iniciarServidor() {
        ExecutorService pool = Executors.newFixedThreadPool(MAX_CLIENTES); // Pool de clientes teniendo en cuenta el máximo establecido

        // Hilo independiente para la escucha de mensajes
        new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
                while (true) {
                    Socket clienteSocket = serverSocket.accept();
                    pool.execute(new ManejadorClienteMultihilo(clienteSocket , controller));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}