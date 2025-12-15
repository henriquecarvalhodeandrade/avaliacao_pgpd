package ex02;
import base.Filosofo;
import base.Garfo;
import base.Logger;

public class FilosofoOrder extends Filosofo {

    private final Garfo primeiroGarfo;
    private final Garfo segundoGarfo;

    public FilosofoOrder(int id, Garfo garfoEsquerdo, Garfo garfoDireito) {
        super(id, garfoEsquerdo, garfoDireito);

        if (id == 4) {
            this.primeiroGarfo = garfoDireito;
            this.segundoGarfo = garfoEsquerdo;
        } else {
            this.primeiroGarfo = garfoEsquerdo;
            this.segundoGarfo = garfoDireito;
        }
    }

    @Override
    protected void tentarComer() {
        long startTime = System.currentTimeMillis();
        tentativasComer.incrementAndGet();
        Logger.log("tenta pegar o PRIMEIRO Garfo #" + primeiroGarfo.getId() + ".");

        synchronized (primeiroGarfo) {
            Logger.log("tenta pegar o SEGUNDO Garfo #" + segundoGarfo.getId() + ".");

            synchronized (segundoGarfo) {
                totalTempoEspera.addAndGet(System.currentTimeMillis() - startTime);
                comer();

            } 
        } 

        Logger.log("termina de comer e solta ambos os garfos.");
    }
}