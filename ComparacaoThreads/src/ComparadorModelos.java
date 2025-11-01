public class ComparadorModelos {
    private static final int ITERACOES_POR_TAREFA = 1_000_000;
    public static void main(String[] args) {
        int[] qtdThreads = {10, 100, 500, 1000};

        // M é número de threads do SO para o modelo N:M
        int numThreadsSist = Runtime.getRuntime().availableProcessors();
        System.out.println("\nRecursos do Sistema: " + numThreadsSist + " núcleos (M no modelo N:M)");
        System.out.println("Carga de Trabalho por Tarefa: " + ITERACOES_POR_TAREFA + " iterações de cálculo.");

        System.out.printf("\n%-20s %-25s %-25s\n",
                "Nº de Threads (N)", "Tempo N:M (ms, M=" + numThreadsSist + ")", "Tempo 1:1 (ms, N:N)");
        System.out.println("-".repeat(70));

        try {
            for (int N : qtdThreads) {
                // N:M, N tarefas são executadas por M threads fixas
                long tempoNM = Modelo_N_M.executar(N, ITERACOES_POR_TAREFA, numThreadsSist);

                // 1:1, N threads do Java, que viram N threads do SO, são criadas
                long tempo11 = Modelo_1_1.executar(N, ITERACOES_POR_TAREFA);

                System.out.printf("%-20d %-25d %-25d\n", N, tempoNM, tempo11);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("A execução foi interrompida.");
        }

        System.out.println("\nProcesso de comparação concluído.");
    }
}