# 📊 Relatório Final: Análise Comparativa do Jantar dos Filósofos

## 1. Introdução 

O problema do Jantar dos Filósofos é um problema clássico de concorrência e sincronização em sistemas distribuídos, proposto por Edsger Dijkstra. Ele ilustra o desafio de alocar recursos (garfos) de forma que múltiplas threads (filósofos) possam acessar recursos exclusivos sem incorrer em *deadlock* (paralisação mútua) ou *starvation* (espera infinita). Este relatório analisa três soluções implementadas em Java para superar o *deadlock*: Ordem Hierárquica, Semáforos (Limite N-1) e Monitores (Fairness).

## 2. Metodologia

As soluções implementadas nas Tarefas 2, 3 e 4 foram executadas individualmente por um período de **5 minutos (300 segundos)** cada. Durante a execução, as seguintes métricas foram coletadas:

1.  **Número total de refeições:** Contagem final de quantas vezes cada filósofo comeu.
2.  **Throughput (Taxa de Transferência):** Calculado como o total de refeições dividido pelo tempo de execução (5 minutos).
3.  **Distribuição Justa:** Avaliada pelo Coeficiente de Variação (CV) do número de refeições. Um CV menor indica maior *fairness* (justiça) na distribuição de oportunidades.
    $$CV = \frac{\sigma}{\mu} \times 100$$

## 3. Resultados 

Abaixo estão os dados brutos de refeições coletados em 5 minutos para cada solução e o resumo das métricas comparativas.

### Tabela 1: Refeições por Filósofo (5 minutos)

| Filósofo | Refeições (T2 - Ordem) | Refeições (T3 - Semáforo) | Refeições (T4 - Monitor) |
| :--- | :--- | :--- | :--- |
| Filósofo-0 | 49 | 49 | 0 |
| Filósofo-1 | 54 | 48 | 1 |
| Filósofo-2 | 57 | 49 | 0 |
| Filósofo-3 | 60 | 48 | 1 |
| Filósofo-4 | 51 | 48 | 0 |
| **Total** | **271** | **242** | **2** |
| **Média ($\mu$)** | **54.2** | **48.4** | **0.4** |
| **Desv. Padrão ($\sigma$)** | **3.97** | **0.49** | **0.49** |
| **Coeficiente de Variação (CV)** | **7.32%** | **1.01%** | **122.47%** |

### Tabela 2: Métricas Comparativas

| Métrica | Solução 2 (Ordem Hierárquica) | Solução 3 (Semáforos N-1) | Solução 4 (Monitor Fairness) |
| :--- | :--- | :--- | :--- |
| **Throughput (Refeições/min)** | 54.2 | 48.4 | 0.4 |
| **Prevenção de Starvation (CV)** | 7.32% (Média) | 1.01% (Alta - Inesperada) | 122.47% (Falha Crítica) |

## 4. Análise Crítica

### Prevenção de Deadlock

Todas as três soluções (ex02, ex03 e ex04) garantiram a prevenção de *deadlock*, pois nenhuma das simulações parou de forma permanente.

### Performance e Throughput

* **Ex02 (Ordem Hierárquica):** Obteve o *throughput* **mais alto** (54.2 refeições/min). Isso ocorre porque a estratégia de ordem é a mais leve em termos de sobrecarga de sincronização. Apenas a quebra da espera circular é garantida, permitindo que a competição por garfos ocorra livremente.
* **Ex03 (Semáforo N-1):** Obteve o *throughput* **mais baixo** (48.4 refeições/min). Isso é esperado, pois o semáforo atua como um gargalo artificial, limitando ativamente a concorrência a 4 filósofos por vez, reduzindo a taxa total de refeições.

### Prevenção de Starvation e Fairness (CV)

* **Ex04 (Monitor): Falha Inesperada.** A solução de Monitor, que teoricamente deveria ter a melhor *fairness* (menor CV), apresentou um *throughput* catastrófico (apenas 2 refeições em 5 minutos) e o CV mais alto (122.47%). Este resultado sugere uma falha de implementação na lógica `wait()`/`signal()` ou na maneira como o *lock* do monitor está sendo liberado, resultando em um bloqueio quase total do sistema.
* **Ex03 (Semáforo): Melhor Fairness na Prática.** O Semáforo (1.01% CV) demonstrou ser o mais justo na prática. Embora não garanta *fairness* por projeto, ao limitar estritamente o número de concorrentes, ele força uma alternância mais regular de acesso aos recursos, resultando em refeições quase uniformes.
* **Ex02 (Ordem):** Apresentou uma *fairness* intermediária (7.32% CV), confirmando que a solução prioriza o *throughput* sobre a distribuição justa.

### Complexidade de Implementação e Uso de Recursos

| Aspecto | Ex02: Ordem Hierárquica | Ex03: Semáforos (N-1) | Ex04: Monitor (Fairness) |
| :--- | :--- | :--- | :--- |
| **Complexidade** | Baixa/Média (lógica de ordem na thread). | Baixa (adição de um único `Semaphore`). | Alta (controle de estados, `Lock`, `Condition`). |
| **Uso de Recursos** | Baixo (apenas `synchronized`). | Médio (objeto `Semaphore`). | Alto (objetos `Lock`, `Condition` e array de estados). |

## 5. Conclusão

As soluções apresentaram *trade-offs* claros, demonstrando que não existe uma solução única e ideal:

* **Para máximo Desempenho (*Throughput*):** A **Solução 2 (Ordem Hierárquica)** é a mais adequada, priorizando a velocidade em detrimento da garantia de justiça.
* **Para Alta Justiça (*Fairness*) com Sincronização Simples:** A **Solução 3 (Semáforos)**, embora tenha um *throughput* menor, foi a mais justa na prática dos testes, sendo a mais fácil de implementar.
* **Para Sistemas Críticos que Exigem Garantia de Justiça:** A **Solução 4 (Monitor)** é a escolha teórica, mas a falha catastrófica de *throughput* observada nos testes (0.4 refeições/min) exige que essa implementação seja revista para corrigir o bloqueio do monitor, que impediu o acesso eficiente aos recursos.