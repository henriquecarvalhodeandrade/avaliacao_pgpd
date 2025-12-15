package ex02;

import base.Garfo;
import base.Logger;
import base.Filosofo;
import java.util.ArrayList;
import java.util.List;

public class OrderMain {
    public static void main(String[] args) {

        final int NUM_FILOSOFOS = 5;
        Garfo[] garfos = new Garfo[NUM_FILOSOFOS];
        List<FilosofoOrder> filosofos = new ArrayList<>();

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            Garfo garfoEsquerdo = garfos[i];
            Garfo garfoDireito = garfos[(i + 1) % NUM_FILOSOFOS];
            filosofos.add(new FilosofoOrder(i, garfoEsquerdo, garfoDireito));
        }

        Logger.log("INICIANDO SIMULAÇÃO COM ORDEM HIERÁRQUICA (PREVENÇÃO DE DEADLOCK)...");
        filosofos.forEach(Thread::start);

        Logger.sleep(300, 300); 

        filosofos.forEach(Thread::interrupt);
        
        System.out.println("\n--- ESTATÍSTICAS DA TAREFA 2 ---");
        for (Filosofo f : filosofos) {
            System.out.println(f.getName() + " comeu " + f.getRefeicoesComidas() + " vezes.");
        }
        System.out.println("--------------------------------\n");
    }
}