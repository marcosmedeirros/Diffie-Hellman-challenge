package org.example;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.*;
import java.io.*;
import java.math.BigInteger;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.util.Arrays;

public class Bob { // Servidor

    public static void main(String[] args) throws Exception {

        Util util = new Util();
        BigInteger[] QA = util.geraQA(128);

        System.out.println("q = " + QA[0].toString());
        System.out.println("a = " + QA[1].toString());

        BigInteger chavePrivada = util.geraNumeroMenorQue(QA[0]).abs();
        System.out.println("chave privada = " + chavePrivada);

        BigInteger chavePublicaBob = QA[1].modPow(chavePrivada, QA[0]);
        System.out.println("chavePublicaBob = " + chavePublicaBob);

        ServerSocket ss = new ServerSocket(8080);
        System.out.println("Bob aguardando conexão...");
        Socket socket = ss.accept();

        ObjectOutputStream oout = new ObjectOutputStream(socket.getOutputStream());
        ObjetoTroca objetoTroca = new ObjetoTroca(QA[0], QA[1], chavePublicaBob);
        oout.writeObject(objetoTroca);

        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
        BigInteger chavePublicaAlice = (BigInteger) in.readObject();

        BigInteger KdoBob = chavePublicaAlice.modPow(chavePrivada, QA[0]);
        System.out.println("KdoBob = " + KdoBob);

        byte[] keyBytes = Arrays.copyOf(KdoBob.toByteArray(), 16);
        SecretKeySpec aesKey = new SecretKeySpec(keyBytes, "AES");

        JFileChooser jfc = new JFileChooser();
        jfc.setFileSelectionMode(JFileChooser.FILES_ONLY);
        if (jfc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File file = jfc.getSelectedFile();
            byte[] textoPlano = Files.readAllBytes(file.toPath());

            Cipher cipherAES = Cipher.getInstance("AES");
            cipherAES.init(Cipher.ENCRYPT_MODE, aesKey);
            byte[] arquivoCriptografado = cipherAES.doFinal(textoPlano);

            oout.writeObject(arquivoCriptografado);
            System.out.println("Arquivo criptografado enviado para Alice!");
        }

        socket.close();
        ss.close();
    }
}
