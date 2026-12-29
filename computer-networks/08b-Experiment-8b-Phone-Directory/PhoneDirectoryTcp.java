import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PhoneDirectoryTcp {
    static class Directory {
        final Map<String, String> entries = new HashMap<>();
        Directory(String file) throws IOException {
            try (BufferedReader in = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = in.readLine()) != null) {
                    String[] p = line.trim().split("\\s+", 2);
                    if (p.length == 2) entries.put(p[0], p[1]);
                }
            }
        }
        String handle(String request) {
            String[] p = request.trim().split("\\s+", 3);
            if (p[0].equalsIgnoreCase("get") && p.length == 2) {
                String n = entries.get(p[1]); return n == null ? "2 Not found" : "0 " + n;
            }
            if (p[0].equalsIgnoreCase("add") && p.length == 3)
                return entries.putIfAbsent(p[1], p[2]) == null ? "0 Added" : "3 Name exists";
            if (p[0].equalsIgnoreCase("replace") && p.length == 3)
                return entries.replace(p[1], p[2]) == null ? "4 Name not found" : "0 Replaced";
            return p[0].equalsIgnoreCase("bye") ? "0 Bye" : "1 Invalid request";
        }
    }
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "127.0.0.1";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 4000;
        if (mode.equalsIgnoreCase("server")) {
            String file = args.length > 3 ? args[3] : "contacts.txt";
            Directory d = new Directory(file);
            try (ServerSocket server = new ServerSocket(port)) {
                System.out.println("Phone directory listening on " + port);
                try (Socket s = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        out.println(d.handle(line));
                        if (line.equalsIgnoreCase("bye")) break;
                    }
                }
            }
        } else {
            try (Socket s = new Socket(host, port); Scanner keyboard = new Scanner(System.in);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                System.out.println("Commands: get name | add name number | replace name number | bye");
                while (keyboard.hasNextLine()) {
                    String line = keyboard.nextLine(); out.println(line); System.out.println(in.readLine());
                    if (line.equalsIgnoreCase("bye")) break;
                }
            }
        }
    }
}
