package org.example;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;


public class Bob { //primeiro usuario A


    public static void main(String[] args) throws IOException, ClassNotFoundException, NoSuchPaddingException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException {

        Util util = new Util();
        BigInteger[] QA = util.geraQA(32);

        System.out.println("q = " + QA[0].toString());
        System.out.println("a = " + QA[1].toString());

        BigInteger chavePrivada = util.geraNumeroMenorQue(QA[0]).abs();
        System.out.println("chave privada = " + chavePrivada);

        BigInteger chavePublicaBob = QA[1].modPow(chavePrivada, QA[0]);

        System.out.println("chavePublica = " + chavePublicaBob);


        //2 Abrir o ServerSocket e aguardar a conexão
        ServerSocket ss = new ServerSocket(8080);
        System.out.println("esperando conexao");
        Socket s = ss.accept();

        //3 Enviar a chave pública
        ObjectOutputStream oout = new ObjectOutputStream(s.getOutputStream());

        ObjetoTroca objetoTroca = new ObjetoTroca(QA[0], QA[1], chavePublicaBob);
        oout.writeObject(objetoTroca);

        ObjectInputStream in = new ObjectInputStream(s.getInputStream()); //to enviando a chave publica do Bob
        BigInteger chavePublicaAlice = (BigInteger) in.readObject();

        BigInteger KdoBob = chavePublicaAlice.modPow(chavePrivada, QA[0]);
        System.out.println("KdoBob = " + KdoBob);
    }

}
