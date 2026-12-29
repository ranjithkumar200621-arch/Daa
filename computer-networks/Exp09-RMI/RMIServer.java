import java.rmi.*;
import java.rmi.server.*;

public class RMIServer extends UnicastRemoteObject implements myinterface {
    public RMIServer() throws RemoteException {
        System.out.println("Remote Server is running Now.!!");
    }

    public static void main(String[] args) {
        try {
            RMIServer p = new RMIServer();
            Naming.rebind("rmiInterface", p);
        } catch (Exception e) {
            System.out.println("Exception occurred : " + e.getMessage());
        }
    }

    public String countInput(String input) throws RemoteException {
        System.out.println("Received your input " + input + " at server!!");
        return "You have typed " + input.length() + " letters!!";
    }
}
