## Tarefa 3: Solução com Semáforos (Limite N-1)

### Como a Solução Funciona

Um Semaphore de Java é usado para limitar o número de filósofos que podem tentar pegar os garfos simultaneamente. Com 5 filósofos (N=5), o semáforo é inicializado com 4 (N-1) permissões.

Ao limitar o acesso a N-1 filósofos, garantimos que sempre haverá pelo menos um garfo livre no círculo. Se 4 filósofos pegarem 4 garfos (um garfo para cada), o 5º garfo ficará livre, e o 5º filósofo é bloqueado pelo semáforo. Dos 4 filósofos que entraram, um deles certamente conseguirá pegar seu segundo garfo (o livre) e comer, liberando então dois garfos e uma permissão do semáforo.

### Por que previne Deadlock

Esta técnica quebra a condição de Posse e Espera. Não é possível que todos os filósofos possuam um garfo e esperem pelo segundo, pois apenas N-1 podem estar competindo por recursos ao mesmo tempo. Isso impede a condição de espera circular de se formar completamente.

Vantagens e Desvantagens
Aspecto	                    Vantagem	                             Desvantagem
Simplicidade	Fácil de implementar e entender.	Não garante fairness ou evita starvation.
Deadlock	Prevenção garantida.	                Pode ser menos performático que a solução de ordem.
Fairness	Nenhuma garantia.	Filósofos podem sofrer starvation (fome).