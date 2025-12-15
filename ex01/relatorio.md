## Tarefa 1: Implementação Básica com Deadlock

### Explicação do Deadlock

Esta implementação resulta em deadlock devido à satisfação de quatro condições de Coffman:

    Exclusão Mútua: Os garfos são recursos não compartilháveis e são protegidos por synchronized.

    Posse e Espera: Cada filósofo segura o Garfo Esquerdo e espera indefinidamente pelo Garfo Direito.

    Não Preempção: Um garfo só pode ser liberado voluntariamente pelo filósofo que o possui.

    Espera Circular: Todos os cinco filósofos tentam pegar o garfo na mesma ordem (Esquerdo -> Direito), levando a um estado onde o Filósofo 0 espera pelo Garfo 1 (preso pelo Filósofo 1), o Filósofo 1 espera pelo Garfo 2, e assim sucessivamente, até que o Filósofo 4 espera pelo Garfo 0 (preso pelo Filósofo 0). O sistema entra em um estado de paralisação perpétua.