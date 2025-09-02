package org.example;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.math.BigInteger;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Alice {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("127.0.0.1", 8080);

        ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());
        ObjetoTroca objetoTroca = (ObjetoTroca) entrada.readObject();
        System.out.println("Recebi: Q=" + objetoTroca.getQ() +
                " A=" + objetoTroca.getA() +
                " ChavePubBob=" + objetoTroca.getChavePublica());

        Util util = new Util();
        BigInteger chavePrivada = util.geraNumeroMenorQue(objetoTroca.getQ()).abs();
        BigInteger chavePublicaAlice = objetoTroca.getA().modPow(chavePrivada, objetoTroca.getQ());

        ObjectOutputStream oout = new ObjectOutputStream(socket.getOutputStream());
        oout.writeObject(chavePublicaAlice);

        BigInteger KdoAlice = objetoTroca.getChavePublica().modPow(chavePrivada, objetoTroca.getQ());
        System.out.println("K alice = " + KdoAlice);

        byte[] keyBytes = Arrays.copyOf(KdoAlice.toByteArray(), 16);
        SecretKeySpec aesKey = new SecretKeySpec(keyBytes, "AES");

        byte[] arquivoCriptografado = (byte[]) entrada.readObject();

        Cipher cipherAES = Cipher.getInstance("AES");
        cipherAES.init(Cipher.DECRYPT_MODE, aesKey);
        byte[] textoPlano = cipherAES.doFinal(arquivoCriptografado);
        System.out.println(new String(textoPlano));

        socket.close();
    }
}
