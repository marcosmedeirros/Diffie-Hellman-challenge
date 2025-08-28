package org.example;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.net.Socket;

public class Alice {//B

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Socket socket = new Socket("127.0.0.1", 8080);

        ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
        ObjetoTroca objetoTroca = (ObjetoTroca) entrada.readObject();

        System.out.println("objeto: " + " " + objetoTroca.getA() + " " + objetoTroca.getQ() + " "  + objetoTroca.getChavePublica());

        ObjectOutputStream oout = new ObjectOutputStream(socket.getOutputStream());

        Util util = new Util();

        BigInteger chavePrivada = util.geraNumeroMenorQue(objetoTroca.getQ()).abs();
        System.out.println("chave privada = " + chavePrivada);

        BigInteger chavePublicaAlice = objetoTroca.getA().modPow(chavePrivada, objetoTroca.getQ());
        System.out.println("chavePublica = " + chavePublicaAlice);

        BigInteger chaveSecretaAlice = chavePublicaAlice.modPow(chavePrivada, objetoTroca.getQ());
        System.out.println("chaveSecretaAlice = " + chaveSecretaAlice);

        oout.writeObject(chavePublicaAlice); //enviaei pro bob a publica aqui

        BigInteger KdoAlice = objetoTroca.getChavePublica().modPow(chavePrivada, objetoTroca.getQ());
        System.out.println("KdoAlice = " + KdoAlice);


    }
}
