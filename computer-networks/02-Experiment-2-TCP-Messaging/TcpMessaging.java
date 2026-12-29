import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TcpMessaging {
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "127.0.0.1";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 5000;
        if (mode.equalsIgnoreCase("server")) {
            try (ServerSocket server = new ServerSocket(port);
                 Socket client = server.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
                System.out.println("Client connected");
                String line;
                while ((line = in.readLine()) != null && !line.equalsIgnoreCase("Over"))
                    System.out.println("Client: " + line);
            }
        } else {
            try (Socket socket = new Socket(host, port);
                 Scanner keyboard = new Scanner(System.in);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                System.out.println("Enter messages; Over ends the session.");
                while (keyboard.hasNextLine()) {
                    String line = keyboard.nextLine();
                    out.println(line);
                    if (line.equalsIgnoreCase("Over")) break;
                }
            }
        }
    }
}
