import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static int clientsHandled;

    public static void handle() {
        clientsHandled++;
    }

    public static void main(String[] args) throws IOException {
        try(ServerSocket serverSocket = new ServerSocket(11254)) {
            System.out.println("started");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("client connected");
                ClientHandler clientHandler = new ClientHandler(clientSocket);
                Thread clientThread = new Thread(clientHandler);

            }
        } catch (Exception ignored) {

        }
    }
}
