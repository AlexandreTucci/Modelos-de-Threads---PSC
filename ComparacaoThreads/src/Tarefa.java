public class Tarefa implements Runnable {
    private final int id;
    private final int iteracoes;

    public Tarefa(int id, int iteracoes) {
        this.id = id;
        this.iteracoes = iteracoes;
    }

    @Override
    public void run() {
        // Simulação de carga de trabalho intensiva em CPU, o loop garante que a tarefa leve um tempo considerável para ser concluída
        double resultado = 0;
        for (int i = 0; i < iteracoes; i++) {
            // Cálculo simples para simular CPU-bound
            resultado += Math.sin(i) * Math.cos(i) / Math.sqrt(i + 1);
        }
    }
}