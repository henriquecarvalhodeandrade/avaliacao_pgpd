# Prova de Programação Paralela e Distribuída: Jantar dos Filósofos

Este repositório contém as soluções para as 5 tarefas da avaliação de Programação Paralela e Distribuída do IFSP. O projeto explora diferentes técnicas de sincronização em Java (Deadlock, Ordem Hierárquica, Semáforos e Monitores) para resolver o clássico problema do Jantar dos Filósofos.

---

## Estrutura do Projeto

O código-fonte está organizado em pacotes Java dentro do diretório `src/` e segue a seguinte estrutura:

* `README.md`: Instruções gerais, documentação teórica e links.
* `RELATORIO.md`: Relatório comparativo e análise crítica (Tarefa 5).
* `src/shared/`: Contém as classes base (`Filosofo`, `Garfo`, `Logger`) usadas em todas as tarefas.
* `src/tarefa1/`: Implementação com deadlock.
* `src/tarefa2/`: Solução com ordem diferente (prevenção de deadlock).
* `src/tarefa3/`: Solução com semáforos (limite N-1).
* `src/tarefa4/`: Solução com monitores (garantia de fairness).

## 🛠️ Instruções de Compilação e Execução

O projeto é baseado em Java e deve ser compilado e executado usando um ambiente Java (JDK 8+).

### Execução dos Testes

Para executar as tarefas individualmente, execute a classe `Main` de cada pacote.

| Tarefa | Classe Principal | Comando de Execução | Duração |
| :--- | :--- | :--- | :--- |
| **1 (Deadlock)** | `tarefa1.DeadlockMain` | `java tarefa1.DeadlockMain` | 30s |
| **2 (Ordem)** | `tarefa2.OrderMain` | `java tarefa2.OrderMain` | 5 min (300s) |
| **3 (Semáforos)** | `tarefa3.SemaphoreMain` | `java tarefa3.SemaphoreMain` | 5 min (300s) |
| **4 (Monitor)** | `tarefa4.MonitorMain` | `java tarefa4.MonitorMain` | 5 min (300s) |

---

## 📝 Documentação das Soluções

### 1. Tarefa 1: Implementação Básica com Deadlock

#### Explicação do Deadlock

Esta implementação resulta em *deadlock* devido à satisfação de quatro condições de Coffman:

1.  **Exclusão Mútua:** Os garfos são recursos não compartilháveis e são protegidos por `synchronized`.
2.  **Posse e Espera:** Cada filósofo segura o Garfo Esquerdo e espera indefinidamente pelo Garfo Direito.
3.  **Não Preempção:** Um garfo só pode ser liberado voluntariamente pelo filósofo que o possui.
4.  **Espera Circular:** Todos os cinco filósofos tentam pegar o garfo na mesma ordem (Esquerdo -> Direito), levando a um estado de paralisação perpétua.

### 2. Tarefa 2: Solução com Prevenção de Deadlock (Ordem Hierárquica)

#### Por que essa solução previne Deadlock

O *deadlock* é prevenido ao quebrar a condição da **Espera Circular**. Ao fazer com que um dos filósofos (nesta implementação, o Filósofo 4) pegue os garfos em ordem inversa (Direito -> Esquerdo), é introduzida uma ordenação total dos recursos. Isso impede a formação da cadeia circular de espera, garantindo que o sistema não se paralise.

#### Possibilidade de Starvation (Fome)

**Sim, a *starvation* ainda é possível.** Embora o *deadlock* seja resolvido, a ordem de aquisição de garfos ainda é não determinística, o que pode levar a um filósofo falhar repetidamente em adquirir seu segundo garfo e permanecer em espera indefinida.

### 3. Tarefa 3: Solução com Semáforos (Limite N-1)

#### Como a Solução Funciona e Por que Previne Deadlock

Esta solução utiliza um `Semaphore` do Java com **N-1 permissões (4 permissões)**. Ao limitar o acesso à área crítica a N-1 filósofos, garantimos que sempre haverá pelo menos um garfo disponível no círculo. Isso impede que todos os cinco filósofos possuam um garfo e esperem pelo segundo simultaneamente, **quebrando a condição de Posse e Espera** e, consequentemente, a espera circular.

#### Vantagens e Desvantagens 

| Aspecto | Vantagem | Desvantagem |
| :--- | :--- | :--- |
| **Simplicidade** | Fácil de implementar e entender. | Restringe o paralelismo (*throughput* mais baixo). |
| **Deadlock** | Prevenção garantida. | Nenhuma garantia de *fairness* ou prevenção de *starvation*. |

### 4. Tarefa 4: Solução com Monitores (Fairness)

#### Como Garante Fairness e Previne Starvation

A classe `MesaMonitor` atua como Monitor central, gerenciando o acesso aos garfos de forma centralizada.

1.  **Prevenção de Deadlock:** O Monitor só permite que um filósofo entre no estado `COMENDO` se seus vizinhos imediato (Esquerdo e Direito) não estiverem comendo.
2.  **Garantia de Fairness e Prevenção de Starvation:** O Monitor usa um mecanismo de fila ou prioridade (estados e `await()`/`signal()` ou `wait()`/`notifyAll()`). Um filósofo faminto só é liberado para comer quando o Monitor confirma que os garfos estão disponíveis e que todos terão a oportunidade de comer, evitando a espera infinita.

#### Trade-offs entre as Abordagens

A solução com Monitores é a mais robusta em termos de correção (previne *deadlock* e *starvation* garantidamente), mas é a **mais complexa** de implementar e, em alguns cenários (como evidenciado na análise do `RELATORIO.md`), pode ter um *overhead* de sincronização que afeta severamente o *throughput* se a implementação não for otimizada.