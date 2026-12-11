import java.io.IOException;
/**
 * I wrote all of this by hand, no AI, except the Duplexer class. I got it from a college course, and I don't know who wrote it.
 */

public class Main {

    private static void initializeServer(int port) throws IOException {
        Server server = new Server(port);
        server.run();
    }

    private static void initializeClient(String address, int port) throws IOException {
        Client client = new Client(address, port);
        client.run();
    }

    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            initializeServer(Server.DEFAULT_PORT);
        } else {

            String[] config = args[0].strip().split(":");
            if (config.length > 1) {

                int port = Integer.parseInt(config[1]);
                if (port < 1024 || port > 49151) {
                    System.out.println("Please pick a port 1024-49151");
                } else {
                    if (config[0].isEmpty()) {//server
                        initializeServer(port);
                    } else {
                        initializeClient(config[0], port);
                    }
                }

            } else {
                if (config[0].equals("lh")) {
                    config[0] = "localhost";
                }
                initializeClient(config[0], Server.DEFAULT_PORT);
            }
        }



    }
}
