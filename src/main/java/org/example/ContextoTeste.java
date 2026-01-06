package org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe de contexto para testes do SpEL
 */
public class ContextoTeste {
    private final Map<String, Object> variaveis = new HashMap<>();
    
    public ContextoTeste() {
        // Adicionar algumas variáveis de exemplo
        variaveis.put("nome", "João");
        variaveis.put("idade", 30);
        variaveis.put("salario", 5000.0);
        variaveis.put("ativo", true);
        variaveis.put("pontos", 100);
    }
    
    public Map<String, Object> getVariaveis() {
        return variaveis;
    }
    
    public void adicionarVariavel(String nome, Object valor) {
        variaveis.put(nome, valor);
    }
    
    public Object getVariavel(String nome) {
        return variaveis.get(nome);
    }
}
