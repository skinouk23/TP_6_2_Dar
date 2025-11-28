package rmiClient;

import java.rmi.Naming;
import java.util.Date;
import metier.Compte;
import rmiService.IBanque;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            IBanque banque = (IBanque) Naming.lookup("rmi://localhost:1099/BanqueService");
            
            // Créer un compte
            Compte c = new Compte(123, 1000.0, new Date());
            String result1 = banque.creerCompte(c);
            System.out.println(result1);
            
            // Consulter un compte
            String result2 = banque.getInfoCompte(123);
            System.out.println(result2);
            
            // Tester un code inexistant
            String result3 = banque.getInfoCompte(999);
            System.out.println(result3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

