import java.io.IOException;
import java.net.Socket;

public class ClientHandler extends Duplexer implements Runnable {
    public ClientHandler(Socket socket) throws IOException {
        super(socket);
    }

    @Override
    public void run() {
        System.out.println("client handled");
    }

    @Override
    public void send(String message) {
        super.send(message);
    }
}
