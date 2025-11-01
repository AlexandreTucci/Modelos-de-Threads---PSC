public class Modelo_1_1 {
    public static long executar(int numThreads, int iteracoesPorTarefa) throws InterruptedException {
        Thread[] threads = new Thread[numThreads];

        // N, cria as N threads, cada uma mapeada para 1 thread do SO
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(new Tarefa(i, iteracoesPorTarefa));
        }

        long inicio = System.currentTimeMillis();

        for (int i = 0; i < numThreads; i++) {
            threads[i].start();
        }

        // Aguarda a conclusão de todas as threads
        for (int i = 0; i < numThreads; i++) {
            threads[i].join();
        }

        long fim = System.currentTimeMillis();
        return fim - inicio;
    }
}