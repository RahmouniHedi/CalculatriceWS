# CalculatriceWS (Java 8)

Projet Maven minimal pour un service SOAP (JAX-WS) compatible Java 8.

## Comment utiliser

1. Assure-toi d'avoir Java 8 et Maven installés.
2. Depuis la racine du projet :
   ```bash
   mvn clean package
   ```
3. Lance le jar :
   ```bash
   java -jar target/CalculatriceWS-1.0-SNAPSHOT.jar
   ```
4. Ouvre le WSDL dans un navigateur : `http://localhost:8080/calculatrice?wsdl`

## Exemple de requête SOAP (operation `somme`)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ser="http://service.tn/">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:somme>
         <a>5</a>
         <b>3</b>
      </ser:somme>
   </soapenv:Body>
</soapenv:Envelope>
```
