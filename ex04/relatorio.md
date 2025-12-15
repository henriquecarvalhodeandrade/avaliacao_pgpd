## Tarefa 4: Solução com Monitores (Fairness)

### Como o Monitor Garante Fairness

A classe MesaMonitor centraliza a lógica de controle. Ela usa um vetor de Condition (um para cada filósofo) e um vetor de Estado (PENSANDO, FAMINTO, COMENDO) para gerenciar o acesso.

    Um filósofo entra no estado FAMINTO.

    Ele verifica o método podeComer(), que checa se ambos os vizinhos não estão comendo.

    Se não puder comer, ele chama condicoes[idFilosofo].await(), bloqueando-se na sua fila de espera individual.

    Quando um filósofo termina de comer e libera os garfos, ele chama testar() nos seus dois vizinhos.

    O método testar() verifica a condição novamente e, se for verdade (podeComer), chama condicoes[vizinho].signal().

Este mecanismo, ao usar condições específicas para cada filósofo e notificar individualmente seus vizinhos que podem estar famintos, garante uma forma de fairness e previne o starvation, pois o filósofo só sai do wait quando o monitor determina que é realmente seguro para ele comer.

Prevenção de Deadlock e Starvation

    Deadlock: Prevenido centralmente pelo Monitor (MesaMonitor). O Monitor só permite que um filósofo entre no estado COMENDO se seus vizinhos imediato (Esquerdo e Direito) não estiverem comendo. Isso evita que a condição de posse e espera em círculo se estabeleça.

    Starvation: Prevenida pela lógica de testar() e await(). Um filósofo faminto só é acordado quando o recurso (garfos) está disponível para ele. Ao usar um estado FAMINTO e await(), o sistema garante que todos os filósofos que estão esperando por um recurso têm a chance de comer assim que o recurso fica livre, promovendo fairness em comparação com as soluções 2 e 3.

### Trade-offs entre as Abordagens

A solução com Monitores é a mais robusta em termos de correção (previne deadlock e starvation garantidamente), mas é a mais complexa de implementar, pois requer um controle de estado centralizado (MesaMonitor), enquanto as soluções de Ordem (ex02) e Semáforos (ex03) são mais simples, mas não garantem fairness.