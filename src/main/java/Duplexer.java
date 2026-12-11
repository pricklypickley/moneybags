import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

/**
 * Wraps a {@link Socket} so that line-based text messages can be sent and
 * received over it in both directions. Logging of each message to standard
 * output can be turned on as an option.
 */
public class Duplexer implements AutoCloseable {
    /** The socket that messages are sent and received over. */
    private final Socket socket;
    /** Writes outgoing messages to the socket's output stream. */
    private final PrintWriter printer;
    /** Reads incoming messages from the socket's input stream. */
    private final Scanner scanner;
    /** The address of the remote host, used in log messages. */
    private final InetAddress address;
    /** Whether messages are logged to standard output. */
    private final boolean log;

    /**
     * Creates a new duplexer that sends and receives messages over the given
     * socket.
     *
     * @param socket the connected socket to use
     * @param log {@code true} to log each message to standard output;
     *            {@code false} otherwise
     * @throws IOException if the socket's input or output stream cannot be
     *                     opened
     */
    public Duplexer(Socket socket, boolean log) throws IOException {
        this.socket = socket;
        this.printer = new PrintWriter(socket.getOutputStream());
        this.scanner = new Scanner(socket.getInputStream());
        this.address = socket.getInetAddress();
        this.log = log;

        log("Duplexer created: " + address);
    }

    /**
     * Creates a new duplexer with logging turned off.
     *
     * @param socket the connected socket to use
     * @throws IOException if the socket's input or output stream cannot be
     *                     opened
     */
    public Duplexer(Socket socket) throws IOException {
        this(socket, false);
    }

    /**
     * Sends a message to the remote host as a single line and flushes the
     * output right away.
     *
     * @param message the message to send
     */
    public void send(String message) {
        log(address + " >> " + message);
        printer.println(message);
        printer.flush();
    }

    /**
     * Waits until the next line arrives from the remote host and returns it.
     *
     * @return the message that was received, without its line terminator
     * @throws java.util.NoSuchElementException if the connection is closed
     *         before a line is received
     */
    public String receive() {
        String message = scanner.nextLine();
        log(address + " << " + message);
        return message;
    }

    /**
     * Closes the writer, the reader and the socket. Any {@link IOException}
     * thrown while closing is ignored.
     */
    @Override
    public void close() {
        try {
            printer.close();
            scanner.close();
            socket.close();
        } catch (IOException ioe) {
            // squash
        }
    }

    /**
     * Prints a message to standard output if logging is turned on.
     *
     * @param message the message to log
     */
    private void log(String message) {
        if (log) {
            System.out.println(message);
        }
    }

}
