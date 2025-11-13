package serveur;

import service.Calculatrice;
import javax.xml.ws.Endpoint;

public class ServeurJWS {
    public static void main(String[] args) {
        String host = "0.0.0.0";
        String port = "8080";
        String url = "http://" + host + ":" + port + "/calculatrice";
        System.out.println("Publication du service sur : " + url);
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service publié. WSDL disponible sur " + url + "?wsdl");
        // Le processus restera actif tant qu'on ne l'arrête pas.
    }
}
