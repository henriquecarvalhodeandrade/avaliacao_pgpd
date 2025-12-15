package ex04;

import base.Garfo;
import base.Logger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MesaMonitor {
    
    private final int numFilosofos;
    private final Garfo[] garfos;
    private enum Estado { PENSANDO, FAMINTO, COMENDO }
    private final Estado[] estado;
    private final Lock lock = new ReentrantLock();
    private final Condition[] condicoes;

    public MesaMonitor(int numFilosofos) {
        this.numFilosofos = numFilosofos;
        this.garfos = new Garfo[numFilosofos];
        this.estado = new Estado[numFilosofos];
        this.condicoes = new Condition[numFilosofos];

        for (int i = 0; i < numFilosofos; i++) {
            garfos[i] = new Garfo(i);
            estado[i] = Estado.PENSANDO;
            condicoes[i] = lock.newCondition();
        }
    }

    public void pegarGarfos(int idFilosofo) throws InterruptedException {
        lock.lock();
        try {
            estado[idFilosofo] = Estado.FAMINTO;
            Logger.log("está FAMINTO e verifica garfos na Mesa Monitor.");

            while (!podeComer(idFilosofo)) {
                Logger.log("não pode comer. Esperando na condição...");
                condicoes[idFilosofo].await(); // [cite: 87]
            }

            estado[idFilosofo] = Estado.COMENDO;

        } finally {
            lock.unlock();
        }
    }

    public void soltarGarfos(int idFilosofo) {
        lock.lock();
        try {
            estado[idFilosofo] = Estado.PENSANDO;
            Logger.log("solta garfos e notifica vizinhos na Mesa Monitor.");
            testar(vizinhoEsquerdo(idFilosofo));
            testar(vizinhoDireito(idFilosofo));

        } finally {
            lock.unlock();
        }
    }

    private boolean podeComer(int i) {
        return (estado[i] == Estado.FAMINTO) &&
               (estado[vizinhoEsquerdo(i)] != Estado.COMENDO) &&
               (estado[vizinhoDireito(i)] != Estado.COMENDO);
    }

    private void testar(int i) {
        if (podeComer(i)) {
            estado[i] = Estado.COMENDO;
            condicoes[i].signal(); 
        }
    }

    private int vizinhoEsquerdo(int i) {
        return (i + numFilosofos - 1) % numFilosofos;
    }

    private int vizinhoDireito(int i) {
        return (i + 1) % numFilosofos;
    }
}