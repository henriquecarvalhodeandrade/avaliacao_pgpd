package ex04;

import base.Filosofo;
import base.Garfo;
import base.Logger;

public class FilosofoMonitor extends Filosofo {

    private final MesaMonitor mesa;

    public FilosofoMonitor(int id, Garfo garfoEsquerdo, Garfo garfoDireito, MesaMonitor mesa) {
        super(id, garfoEsquerdo, garfoDireito);
        this.mesa = mesa;
    }

    @Override
    protected void tentarComer() {
        long startTime = System.currentTimeMillis();
        tentativasComer.incrementAndGet();

        try {
            mesa.pegarGarfos(this.id);
            totalTempoEspera.addAndGet(System.currentTimeMillis() - startTime);
            comer();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            mesa.soltarGarfos(this.id);
            Logger.log("termina de comer e solta garfos via Monitor.");
        }
    }
}