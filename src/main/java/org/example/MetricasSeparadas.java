package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe para armazenar métricas separadas de parsing e getValue
 */
public class MetricasSeparadas {
    private final String nomeCenario;
    private final List<Long> temposParsing = new ArrayList<>();
    private final List<Long> temposGetValue = new ArrayList<>();
    private final List<Long> temposTotal = new ArrayList<>();
    private long memoriaInicial;
    private long memoriaFinal;
    private long memoriaMaxima;
    
    public MetricasSeparadas(String nomeCenario) {
        this.nomeCenario = nomeCenario;
    }
    
    public void iniciarMedicao() {
        System.gc();
        memoriaInicial = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    }
    
    public void adicionarTempoParsing(long tempoNanos) {
        temposParsing.add(tempoNanos);
    }
    
    public void adicionarTempoGetValue(long tempoNanos) {
        temposGetValue.add(tempoNanos);
    }
    
    public void adicionarTempoTotal(long tempoNanos) {
        temposTotal.add(tempoNanos);
    }
    
    public void finalizarMedicao() {
        memoriaFinal = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        memoriaMaxima = Runtime.getRuntime().maxMemory();
    }
    
    public void imprimirResultados() {
        System.out.println("\n=== " + nomeCenario + " ===");
        
        if (!temposParsing.isEmpty()) {
            imprimirMetricas("PARSE", temposParsing);
        }
        
        if (!temposGetValue.isEmpty()) {
            imprimirMetricas("GET_VALUE", temposGetValue);
        }
        
        if (!temposTotal.isEmpty()) {
            imprimirMetricas("TOTAL (Parse + GetValue)", temposTotal);
        }
        
        long memoriaUsada = memoriaFinal - memoriaInicial;
        System.out.println("\nMemória inicial: " + formatarMemoria(memoriaInicial));
        System.out.println("Memória final: " + formatarMemoria(memoriaFinal));
        System.out.println("Memória usada: " + formatarMemoria(memoriaUsada));
        System.out.println("Memória máxima disponível: " + formatarMemoria(memoriaMaxima));
    }
    
    private void imprimirMetricas(String tipo, List<Long> tempos) {
        if (tempos.isEmpty()) return;
        
        long soma = tempos.stream().mapToLong(Long::longValue).sum();
        double media = soma / (double) tempos.size();
        long min = tempos.stream().mapToLong(Long::longValue).min().orElse(0);
        long max = tempos.stream().mapToLong(Long::longValue).max().orElse(0);
        
        List<Long> temposOrdenados = new ArrayList<>(tempos);
        temposOrdenados.sort(Long::compareTo);
        long p50 = temposOrdenados.get(temposOrdenados.size() / 2);
        long p95 = temposOrdenados.get((int) (temposOrdenados.size() * 0.95));
        long p99 = temposOrdenados.get((int) (temposOrdenados.size() * 0.99));
        
        System.out.println("\n[" + tipo + "]");
        System.out.println("  Total de execuções: " + tempos.size());
        System.out.println("  Tempo total: " + formatarTempo(soma));
        System.out.println("  Tempo médio: " + formatarTempo((long) media) + " (" + String.format("%.2f", media) + " ns)");
        System.out.println("  Tempo mínimo: " + formatarTempo(min));
        System.out.println("  Tempo máximo: " + formatarTempo(max));
        System.out.println("  P50 (mediana): " + formatarTempo(p50));
        System.out.println("  P95: " + formatarTempo(p95));
        System.out.println("  P99: " + formatarTempo(p99));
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
    
    public double getMediaParsing() {
        if (temposParsing.isEmpty()) return 0;
        return temposParsing.stream().mapToLong(Long::longValue).average().orElse(0);
    }
    
    public double getMediaGetValue() {
        if (temposGetValue.isEmpty()) return 0;
        return temposGetValue.stream().mapToLong(Long::longValue).average().orElse(0);
    }
    
    public double getMediaTotal() {
        if (temposTotal.isEmpty()) return 0;
        return temposTotal.stream().mapToLong(Long::longValue).average().orElse(0);
    }
    
    public long getMemoriaUsada() {
        return memoriaFinal - memoriaInicial;
    }
}
