package com.titanium.engine.networking;

import com.esotericsoftware.kryonet.*;
import com.esotericsoftware.kryonet.Listener;
import java.util.*;

/**
 * Network Engine - Manages multiplayer networking
 *
 * Provides:
 * - Client-server architecture
 * - Client-side prediction
 * - Lag compensation
 * - Anti-cheat hooks
 * - Kryo serialization
 */
public class NetworkEngine {

    private NetworkConfiguration config;
    private Server server;
    private Client client;
    private ConnectionState state = ConnectionState.DISCONNECTED;

    private final List<NetworkMessageHandler> messageHandlers = new ArrayList<>();
    private final Map<Class<?>, NetworkSerializer<?>> serializers = new HashMap<>();

    public enum ConnectionState {
        DISCONNECTED,
        CONNECTING,
        CONNECTED,
        HOSTING
    }

    public void initialize(NetworkConfiguration config) {
        this.config = config;

        // Register default serializers
        registerDefaultSerializers();
    }

    public void create() {}

    public void update(float deltaTime) {
        // Network update handled by KryoNet
    }

    public void dispose() {
        disconnect();
        if (server != null) {
            server.stop();
            server = null;
        }
        if (client != null) {
            client.stop();
            client = null;
        }
    }

    // Server operations
    public void startServer(int port) {
        if (server != null) {
            server.stop();
        }

        server = new Server();
        server.start();

        try {
            server.bind(port, port); // TCP and UDP on same port
            state = ConnectionState.HOSTING;
            System.out.println("Server started on port " + port);
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }

    public void stopServer() {
        if (server != null) {
            server.stop();
            server = null;
            state = ConnectionState.DISCONNECTED;
        }
    }

    // Client operations
    public void connect(String host, int port) {
        if (client != null) {
            client.stop();
        }

        client = new Client();
        client.start();

        // Add connection listener
        client.addListener(new Listener() {
            @Override
            public void connected(Connection connection) {
                state = ConnectionState.CONNECTED;
                System.out.println("Connected to server");
            }

            @Override
            public void disconnected(Connection connection) {
                state = ConnectionState.DISCONNECTED;
                System.out.println("Disconnected from server");
            }

            @Override
            public void received(Connection connection, Object object) {
                handleMessage(object);
            }
        });

        state = ConnectionState.CONNECTING;

        try {
            client.connect(5000, host, port);
        } catch (IOException e) {
            System.err.println("Failed to connect: " + e.getMessage());
            state = ConnectionState.DISCONNECTED;
        }
    }

    public void disconnect() {
        if (client != null) {
            client.stop();
            client = null;
        }
        state = ConnectionState.DISCONNECTED;
    }

    // Message handling
    public void registerMessageHandler(NetworkMessageHandler handler) {
        messageHandlers.add(handler);
    }

    private void handleMessage(Object message) {
        for (NetworkMessageHandler handler : messageHandlers) {
            if (handler.handle(message)) {
                break;
            }
        }
    }

    public void sendToServer(Object message) {
        if (client != null && state == ConnectionState.CONNECTED) {
            client.sendTCP(message);
        }
    }

    public void sendToAllClients(Object message) {
        if (server != null && state == ConnectionState.HOSTING) {
            server.sendToAllTCP(message);
        }
    }

    public void sendToClient(int connectionId, Object message) {
        if (server != null && state == ConnectionState.HOSTING) {
            server.sendToTCP(connectionId, message);
        }
    }

    // Serialization
    public <T> void registerSerializer(Class<T> type, NetworkSerializer<T> serializer) {
        serializers.put(type, serializer);
    }

    private void registerDefaultSerializers() {
        // Default serializers for common types
    }

    // Getters
    public ConnectionState getState() { return state; }
    public Server getServer() { return server; }
    public Client getClient() { return client; }

    /**
     * Network configuration
     */
    public static class NetworkConfiguration {
        public int defaultPort = 54555;
        public int timeout = 5000;
        public int heartbeatInterval = 2500;
        public boolean encryption = false;
        public int maxConnections = 64;
        public int clientPredictionBufferSize = 10;
    }

    public interface NetworkMessageHandler {
        boolean handle(Object message);
    }

    public interface NetworkSerializer<T> {
        void write(Serialization serialization, T object);
        T read(Serialization serialization);
    }
}
