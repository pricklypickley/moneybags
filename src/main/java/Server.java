import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static final int DEFAULT_PORT = 11254;
    private final ServerSocket serverSocket;

    public Server() throws IOException {
        serverSocket = new ServerSocket(DEFAULT_PORT);
    }

    public Server(int port) throws IOException {
        serverSocket = new ServerSocket(port);
    }


    public void run() throws IOException {
        while (true) {
            Socket clientSocket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(clientSocket);
            Thread clientThread = new Thread(clientHandler);
            clientThread.start();
        }
    }


//    public static void main(String[] args) throws IOException {
//        try(ServerSocket serverSocket = new ServerSocket(11254)) {
//            System.out.println("started");
//            while (true) {
//                Socket clientSocket = serverSocket.accept();
//                System.out.println("client connected");
//                ClientHandler clientHandler = new ClientHandler(clientSocket);
//                Thread clientThread = new Thread(clientHandler);
//                clientThread.start();
//
//            }
//        } catch (Exception ignored) {
//
//        }
//    }
}
