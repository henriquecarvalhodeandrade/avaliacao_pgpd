## Tarefa 2: Solução com Prevenção de Deadlock (Ordem Hierárquica)

### Por que essa solução previne Deadlock

O deadlock é prevenido ao quebrar a condição da Espera Circular. Ao fazer com que o Filósofo 4 (ou qualquer um) pegue os garfos em ordem inversa (Direito -> Esquerdo), ele introduz uma ordenação total dos recursos.

Se o Filósofo 4 pegar o Garfo 0 (seu direito) e o Filósofo 3 pegar o Garfo 3 (seu esquerdo), a cadeia de espera circular é quebrada. Eventualmente, um filósofo (o que inverteu a ordem ou seu vizinho) conseguirá pegar ambos os garfos e liberará o sistema.

### Possibilidade de Starvation (Fome)

Sim, a starvation (fome) ainda é possível.

Embora o deadlock seja resolvido, a ordem de aquisição de garfos ainda é não determinística. É possível que os filósofos vizinhos liberem os garfos em um padrão que beneficie repetidamente um subconjunto de filósofos, enquanto outro filósofo (por exemplo, o que inverteu a ordem) sempre falha em adquirir seu segundo garfo antes que um vizinho o pegue, permanecendo em espera indefinida.