package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe para armazenar métricas de performance
 */
public class Metricas {
    private final String nomeCenario;
    private final List<Long> temposExecucao = new ArrayList<>();
    private long memoriaInicial;
    private long memoriaFinal;
    private long memoriaMaxima;
    
    public Metricas(String nomeCenario) {
        this.nomeCenario = nomeCenario;
    }
    
    public void iniciarMedicao() {
        System.gc();
        memoriaInicial = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }
    
    public void adicionarTempoExecucao(long tempoNanos) {
        temposExecucao.add(tempoNanos);
    }
    
    public void finalizarMedicao() {
        memoriaFinal = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        memoriaMaxima = Runtime.getRuntime().maxMemory();
    }
    
    public void imprimirResultados() {
        if (temposExecucao.isEmpty()) {
            System.out.println("\n=== " + nomeCenario + " ===");
            System.out.println("Nenhuma execução registrada.");
            return;
        }
        
        long soma = temposExecucao.stream().mapToLong(Long::longValue).sum();
        double media = soma / (double) temposExecucao.size();
        long min = temposExecucao.stream().mapToLong(Long::longValue).min().orElse(0);
        long max = temposExecucao.stream().mapToLong(Long::longValue).max().orElse(0);
        
        // Calcular percentis
        List<Long> temposOrdenados = new ArrayList<>(temposExecucao);
        temposOrdenados.sort(Long::compareTo);
        long p50 = temposOrdenados.get(temposOrdenados.size() / 2);
        long p95 = temposOrdenados.get((int) (temposOrdenados.size() * 0.95));
        long p99 = temposOrdenados.get((int) (temposOrdenados.size() * 0.99));
        
        long memoriaUsada = memoriaFinal - memoriaInicial;
        
        System.out.println("\n=== " + nomeCenario + " ===");
        System.out.println("Total de execuções: " + temposExecucao.size());
        System.out.println("Tempo total: " + formatarTempo(soma) + " (" + soma + " ns)");
        System.out.println("Tempo médio: " + formatarTempo((long) media) + " (" + String.format("%.2f", media) + " ns)");
        System.out.println("Tempo mínimo: " + formatarTempo(min) + " (" + min + " ns)");
        System.out.println("Tempo máximo: " + formatarTempo(max) + " (" + max + " ns)");
        System.out.println("P50 (mediana): " + formatarTempo(p50) + " (" + p50 + " ns)");
        System.out.println("P95: " + formatarTempo(p95) + " (" + p95 + " ns)");
        System.out.println("P99: " + formatarTempo(p99) + " (" + p99 + " ns)");
        System.out.println("Memória inicial: " + formatarMemoria(memoriaInicial));
        System.out.println("Memória final: " + formatarMemoria(memoriaFinal));
        System.out.println("Memória usada: " + formatarMemoria(memoriaUsada));
        System.out.println("Memória máxima disponível: " + formatarMemoria(memoriaMaxima));
    }
    
    private String formatarTempo(long nanos) {
        if (nanos < 1_000) {
            return nanos + " ns";
        } else if (nanos < 1_000_000) {
            return String.format("%.2f μs", nanos / 1_000.0);
        } else if (nanos < 1_000_000_000) {
            return String.format("%.2f ms", nanos / 1_000_000.0);
        } else {
            return String.format("%.2f s", nanos / 1_000_000_000.0);
        }
    }
    
    private String formatarMemoria(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else {
            return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        }
    }
    
    public String getNomeCenario() {
        return nomeCenario;
    }
    
    public double getMediaTempo() {
        if (temposExecucao.isEmpty()) return 0;
        return temposExecucao.stream().mapToLong(Long::longValue).average().orElse(0);
    }
    
    public long getMemoriaUsada() {
        return memoriaFinal - memoriaInicial;
    }
}
