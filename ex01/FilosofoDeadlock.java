package ex01;
import base.Filosofo;
import base.Garfo;
import base.Logger;

public class FilosofoDeadlock extends Filosofo {

    public FilosofoDeadlock(int id, Garfo garfoEsquerdo, Garfo garfoDireito) {
        super(id, garfoEsquerdo, garfoDireito);
    }

    @Override
    protected void tentarComer() {

        long startTime = System.currentTimeMillis();
        tentativasComer.incrementAndGet();
        Logger.log("tenta pegar o Garfo Esquerdo #" + garfoEsquerdo.getId() + "."); 

        synchronized (garfoEsquerdo) {
            Logger.log("tenta pegar o Garfo Direito #" + garfoDireito.getId() + "."); 

            synchronized (garfoDireito) {
                totalTempoEspera.addAndGet(System.currentTimeMillis() - startTime);
                comer();
            } 
        } 
        
        Logger.log("termina de comer e solta ambos os garfos."); // [cite: 32]
    }
}