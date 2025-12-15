package ex03;

import base.Filosofo;
import base.Garfo;
import base.Logger;
import java.util.concurrent.Semaphore;

public class FilosofoSemaphore extends Filosofo {

    private final Semaphore limiteAcesso;

    public FilosofoSemaphore(int id, Garfo garfoEsquerdo, Garfo garfoDireito, Semaphore limiteAcesso) {
        super(id, garfoEsquerdo, garfoDireito);
        this.limiteAcesso = limiteAcesso;
    }

    @Override
    protected void tentarComer() {
        long startTime = System.currentTimeMillis();
        tentativasComer.incrementAndGet();

        try {
            limiteAcesso.acquire();
            Logger.log("adquiriu permissão do semáforo.");
            Logger.log("tenta pegar Garfo Esquerdo #" + garfoEsquerdo.getId() + ".");

            synchronized (garfoEsquerdo) {
                Logger.log("tenta pegar Garfo Direito #" + garfoDireito.getId() + ".");

                synchronized (garfoDireito) {
                    totalTempoEspera.addAndGet(System.currentTimeMillis() - startTime);
                    comer();
                } 
            } 

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            limiteAcesso.release();
            Logger.log("termina de comer, solta garfos e libera permissão do semáforo.");
        }
    }
}