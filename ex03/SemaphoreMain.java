package ex03;

import base.Garfo;
import base.Logger;
import base.Filosofo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class SemaphoreMain {
    public static void main(String[] args) {
        
        final int NUM_FILOSOFOS = 5;
        Semaphore limiteAcesso = new Semaphore(NUM_FILOSOFOS - 1); 
        
        Garfo[] garfos = new Garfo[NUM_FILOSOFOS];
        List<FilosofoSemaphore> filosofos = new ArrayList<>();

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            Garfo garfoEsquerdo = garfos[i];
            Garfo garfoDireito = garfos[(i + 1) % NUM_FILOSOFOS];
            filosofos.add(new FilosofoSemaphore(i, garfoEsquerdo, garfoDireito, limiteAcesso));
        }

        Logger.log("INICIANDO SIMULAÇÃO COM SEMÁFOROS (LIMITE N-1)...");
        filosofos.forEach(Thread::start);

        Logger.sleep(300, 300); 

        filosofos.forEach(Thread::interrupt);
        
        System.out.println("\n--- ESTATÍSTICAS DA TAREFA 3 ---");
        for (Filosofo f : filosofos) {
            System.out.println(f.getName() + " comeu " + f.getRefeicoesComidas() + " vezes.");
        }
        System.out.println("--------------------------------\n");
    }
}