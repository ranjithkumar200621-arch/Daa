import java.io.*;
import java.net.*;

public class TcpFileTransfer {
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "127.0.0.1";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 7777;
        String path = args.length > 3 ? args[3] : (mode.equalsIgnoreCase("server") ? "send.txt" : "received.txt");
        if (mode.equalsIgnoreCase("server")) {
            try (ServerSocket server = new ServerSocket(port)) {
                System.out.println("Waiting on port " + port);
                try (Socket socket = server.accept(); InputStream file = new FileInputStream(path)) {
                    file.transferTo(socket.getOutputStream());
                    socket.shutdownOutput();
                    System.out.println("Sent " + path);
                }
            }
        } else {
            try (Socket socket = new Socket(host, port);
                 InputStream in = socket.getInputStream();
                 OutputStream file = new FileOutputStream(path)) {
                in.transferTo(file);
                System.out.println("Saved " + path);
            }
        }
    }
}
