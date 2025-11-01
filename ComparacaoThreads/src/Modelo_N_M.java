import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Modelo_N_M {
    public static long executar(int numTarefas, int iteracoesPorTarefa, int numThreadsSist) throws InterruptedException {
        // M, cria um pool de threads fixo (threads do sistema)
        ExecutorService executor = Executors.newFixedThreadPool(numThreadsSist);

        long inicio = System.currentTimeMillis();

        // N, Envia N tarefas (threads de usuário) para o pool
        for (int i = 0; i < numTarefas; i++) {
            executor.execute(new Tarefa(i, iteracoesPorTarefa));
        }

        executor.shutdown();

        // Espera a conclusão de todas as tarefas
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);

        long fim = System.currentTimeMillis();
        return fim - inicio;
    }
}