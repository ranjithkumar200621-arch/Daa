import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class RmiExample {
    public interface Counter extends Remote {
        String countInput(String value) throws RemoteException;
    }
    public static class Service implements Counter {
        public String countInput(String value) { return "You typed " + value.length() + " characters."; }
    }
    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "server";
        String host = args.length > 1 ? args[1] : "localhost";
        int port = args.length > 2 ? Integer.parseInt(args[2]) : 1099;
        String name = "rmi://" + host + ":" + port + "/counter";
        if (mode.equalsIgnoreCase("server")) {
            LocateRegistry.createRegistry(port);
            Counter stub = (Counter) UnicastRemoteObject.exportObject(new Service(), 0);
            Naming.rebind(name, stub);
            System.out.println("RMI server ready at " + name);
        } else {
            Counter counter = (Counter) Naming.lookup(name);
            try (Scanner input = new Scanner(System.in)) {
                System.out.print("Type something: ");
                System.out.println(counter.countInput(input.nextLine()));
            }
        }
    }
}
