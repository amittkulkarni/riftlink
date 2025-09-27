package com.riftlink.p2p.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.net.ServerSocketFactory;
import javax.net.SocketFactory;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simplified network service for peer-to-peer communication.
 * For production, implement proper TLS/SSL with certificates.
 */
public class SecurityService {
    private static final Logger logger = LoggerFactory.getLogger(SecurityService.class);

    /**
     * Creates a server socket.
     * @param port The port to bind the socket to.
     * @return An initialized ServerSocket.
     * @throws IOException if an I/O error occurs.
     */
    public ServerSocket createServerSocket(int port) throws IOException {
        ServerSocket serverSocket = ServerSocketFactory.getDefault().createServerSocket(port);
        logger.info("Server socket created on port: {}", port);
        return serverSocket;
    }

    /**
     * Creates a client socket.
     * @param host The host to connect to.
     * @param port The port to connect to.
     * @return An initialized Socket.
     * @throws IOException if an I/O error occurs.
     */
    public Socket createSocket(String host, int port) throws IOException {
        Socket socket = SocketFactory.getDefault().createSocket(host, port);
        logger.debug("Client socket created to {}:{}", host, port);
        return socket;
    }
}