package ex04;

import base.Garfo;
import base.Logger;
import base.Filosofo;
import java.util.ArrayList;
import java.util.List;

public class MonitorMain {
    public static void main(String[] args) {

        final int NUM_FILOSOFOS = 5;
        MesaMonitor mesa = new MesaMonitor(NUM_FILOSOFOS); 
        Garfo[] garfos = new Garfo[NUM_FILOSOFOS]; 
        List<FilosofoMonitor> filosofos = new ArrayList<>();

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            Garfo garfoEsquerdo = garfos[i];
            Garfo garfoDireito = garfos[(i + 1) % NUM_FILOSOFOS];
            filosofos.add(new FilosofoMonitor(i, garfoEsquerdo, garfoDireito, mesa)); 
        }

        Logger.log("INICIANDO SIMULAÇÃO COM MONITOR (GARANTIA DE FAIRNESS)...");
        filosofos.forEach(Thread::start);

        Logger.sleep(300, 300); 

        filosofos.forEach(Thread::interrupt);
        
        System.out.println("\n--- ESTATÍSTICAS DA TAREFA 4 ---");
        for (Filosofo f : filosofos) {
            System.out.println(f.getName() + " comeu " + f.getRefeicoesComidas() + " vezes.");
        }
        System.out.println("--------------------------------\n");
    }
}