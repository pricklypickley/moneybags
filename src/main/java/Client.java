import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    private final Socket sock;

    public Client() throws IOException {
        sock = new Socket(InetAddress.getLocalHost(), Server.DEFAULT_PORT);
    }

    public Client(String address, int port) throws IOException {
        sock = new Socket(InetAddress.getByName(address), port);
    }

    public void run() {// throws IOException {

    }


    public static void main(String[] args) throws IOException {
        try(Socket socket = new Socket(InetAddress.getLocalHost(), 11254)) {
        } catch (Exception ignored) {

        }
    }
}
