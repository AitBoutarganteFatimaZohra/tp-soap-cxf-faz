package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

public class ClientDemo {
    public static void main(String[] args) throws Exception {
        // On pointe vers le WSDL de HelloService (le premier projet)
        URL wsdl = new URL("http://localhost:8080/services/hello?wsdl");

        // Le QName correspond au targetNamespace et au nom du service définis dans HelloService
        QName qname = new QName("http://api.cxf.acme.com/", "HelloService");

        Service svc = Service.create(wsdl, qname);
        HelloService port = svc.getPort(HelloService.class);

        // Appels des méthodes
        System.out.println(port.sayHello("ClientJava"));
        System.out.println(port.findPersonById("P-777").getName());
    }
}