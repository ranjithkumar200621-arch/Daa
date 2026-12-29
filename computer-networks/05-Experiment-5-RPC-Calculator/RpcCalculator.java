import java.io.*;
import java.net.*;
import java.util.Scanner;

public class RpcCalculator {
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "127.0.0.1";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 3000;
        if (mode.equalsIgnoreCase("server")) {
            try (ServerSocket server = new ServerSocket(port);
                 Socket socket = server.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                String request;
                while ((request = in.readLine()) != null && !request.equalsIgnoreCase("bye")) {
                    try {
                        String[] p = request.trim().split("\\s+");
                        if (p.length != 3) throw new IllegalArgumentException("Use: add|sub|mul|div number number");
                        double a = Double.parseDouble(p[1]), b = Double.parseDouble(p[2]);
                        double result = switch (p[0].toLowerCase()) {
                            case "add" -> a + b;
                            case "sub" -> a - b;
                            case "mul" -> a * b;
                            case "div" -> { if (b == 0) throw new ArithmeticException("division by zero"); yield a / b; }
                            default -> throw new IllegalArgumentException("unknown operation");
                        };
                        out.println(result);
                    } catch (RuntimeException e) { out.println("ERROR: " + e.getMessage()); }
                }
            }
        } else {
            try (Socket socket = new Socket(host, port);
                 Scanner keyboard = new Scanner(System.in);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                System.out.println("Enter add 4 5, sub 7 2, mul 3 6, div 8 2, or bye.");
                while (keyboard.hasNextLine()) {
                    String request = keyboard.nextLine();
                    out.println(request);
                    if (request.equalsIgnoreCase("bye")) break;
                    System.out.println(in.readLine());
                }
            }
        }
    }
}
