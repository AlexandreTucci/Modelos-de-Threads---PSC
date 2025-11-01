# Modelos-de-Threads---PSC
Atividade Prática: Comparação de Desempenho entre Modelos de Threads N:M e 1:1 Performance de Sistemas Ciberfísicos
Autores: Alexandre Andrioli Tucci, Gustavo Delinski Tavares, João Victor Saboya Ribeiro de Carvalho

## Tabela com os tempos de execução para diferentes quantidades de threads
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/58f3d8ef-4725-4a41-9ab6-4d3f451829d6" />

## Relatório com análise crítica dos resultados

O experimento demonstrou o impacto do modelo de mapeamento de threads no desempenho de cargas de trabalho intensivas em CPU.

| Modelo | Cenário Ideal | Explicação do Desempenho |
|:------:|:-------------:|:--------------------------|
| **1:1** | **Baixa Carga (N <= 100)** | Mais rápido em baixa concorrência devido ao mínimo overhead de criação de threads e agendamento direto pelo SO. |
| **N:M** | **Alta Carga (N aproximadamente 500)** | Superior em concorrência moderada (N=500). O ExecutorService fixa o número de threads do SO em M=8, evitando o alto custo de troca de contexto (context switching) que ocorre quando 500 tarefas competem por poucos núcleos. |

Para a maioria das aplicações escaláveis, o Modelo N:M (implementado via FixedThreadPool em Java) é a escolha superior e mais previsível. Ele garante que a concorrência seja gerenciada de forma eficiente, limitando o número de threads do Sistema Operacional ao número ideal de núcleos, prevenindo que o sistema operacional se sobrecarregue com o overhead de gerência e troca de contexto.
