package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import rmiService.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099); // Démarre le registry
            BanqueImpl banque = new BanqueImpl();
            Naming.rebind("rmi://localhost:1099/BanqueService", banque);
            System.out.println("Serveur RMI démarré sur le port 1099.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
