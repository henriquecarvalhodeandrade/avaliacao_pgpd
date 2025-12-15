package base;
import java.util.concurrent.atomic.AtomicLong;

public abstract class Filosofo extends Thread {

    protected final int id;
    protected final Garfo garfoEsquerdo;
    protected final Garfo garfoDireito;
    
    protected AtomicLong refeicoesComidas = new AtomicLong(0);
    protected AtomicLong totalTempoEspera = new AtomicLong(0);
    protected AtomicLong tentativasComer = new AtomicLong(0);

    public Filosofo(int id, Garfo garfoEsquerdo, Garfo garfoDireito) {
        this.id = id;
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
        this.setName("Filosofo-" + id);
    }

    public long getRefeicoesComidas() {
        return refeicoesComidas.get();
    }
    
    public long getTotalTempoEspera() {
        return totalTempoEspera.get();
    }
    
    public long getTentativasComer() {
        return tentativasComer.get();
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            pensar();
            tentarComer();
        }
    }

    protected void pensar() {
        Logger.log("começa a pensar.");
        Logger.sleep(1, 3); 
    }

    protected abstract void tentarComer();

    protected void comer() {
        Logger.log("conseguiu pegar ambos os garfos e começa a COMER."); 
        refeicoesComidas.incrementAndGet();
        Logger.sleep(1, 3); 
    }

    protected void liberarGarfos() {
    }
}