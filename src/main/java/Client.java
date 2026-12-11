import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {
        try(Socket socket = new Socket(InetAddress.getLocalHost(), 11254)) {
            //socket.connect();
        } catch (Exception ignored) {

        }
    }
}
