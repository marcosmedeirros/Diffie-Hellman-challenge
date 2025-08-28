package org.example;

import java.io.Serializable;
import java.math.BigInteger;

public class ObjetoTroca implements Serializable {

    BigInteger q;
    BigInteger a;

    BigInteger chavePublica;

    public ObjetoTroca(BigInteger q, BigInteger a, BigInteger chavePublica) {
        this.q = q;
        this.a = a;
        this.chavePublica = chavePublica;
    }

    public BigInteger getQ() {
        return q;
    }

    public void setQ(BigInteger q) {
        this.q = q;
    }

    public BigInteger getA() {
        return a;
    }

    public void setA(BigInteger a) {
        this.a = a;
    }

    public BigInteger getChavePublica() {
        return chavePublica;
    }

    public void setChavePublica(BigInteger chavePublica) {
        this.chavePublica = chavePublica;
    }
}
