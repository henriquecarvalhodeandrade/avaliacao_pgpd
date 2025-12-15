package ex01;
import base.Garfo;
import base.Logger;
import java.util.ArrayList;
import java.util.List;

public class DeadlockMain {
    public static void main(String[] args) {
        
        final int NUM_FILOSOFOS = 5;
        Garfo[] garfos = new Garfo[NUM_FILOSOFOS];
        List<FilosofoDeadlock> filosofos = new ArrayList<>();

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            Garfo garfoEsquerdo = garfos[i];
            Garfo garfoDireito = garfos[(i + 1) % NUM_FILOSOFOS];
            
            FilosofoDeadlock f = new FilosofoDeadlock(i, garfoEsquerdo, garfoDireito);
            filosofos.add(f);
        }

        Logger.log("INICIANDO SIMULAÇÃO BÁSICA COM DEADLOCK...");
        filosofos.forEach(Thread::start);

        Logger.sleep(30, 30); 

        filosofos.forEach(Thread::interrupt);
        Logger.log("SIMULAÇÃO ENCERRADA. Verifique o log para o Deadlock.");
    }
}