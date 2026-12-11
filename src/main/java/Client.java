import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

public class Client extends Duplexer {
    //private final Socket sock;

//    public Client() throws IOException {
//        sock = new Socket(InetAddress.getLocalHost(), Server.DEFAULT_PORT);
//    }

    public Client(String address, int port) throws IOException {
        super(new Socket(address, port));
        //sock = new Socket();
    }

    public void run() {
        send("hi");
    }
}
