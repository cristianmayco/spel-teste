# Benchmark de Performance do SpEL (Spring Expression Language)

Projeto Java 21 para validar a performance de parsing do SpEL, demonstrando que Expression em cache é 5x a 20x mais rápido que `parseExpression()` executado a cada vez.

## Importante

**Este benchmark mede APENAS o tempo de PARSING.**

- ✅ O `parseExpression()` PODE ser cacheado
- ❌ O `getValue(ctx)` NÃO é medido (depende do contexto da aplicação)
- ✅ Expression em cache oferece ganho significativo de performance

## Cenários de Teste

O projeto implementa três cenários diferentes:

1. **Sem Cache**: `parser.parseExpression(expr)` executado a cada chamada (mede apenas parsing)
2. **Com Cache**: Expression já parseada, apenas recuperação do cache
3. **Comparação Real**: Alterna entre parseExpression() e Expression cacheada

## Estrutura do Projeto

- `SpELBenchmark.java`: Classe principal que executa os benchmarks
- `Metricas.java`: Classe para coletar e exibir métricas de performance
- `ContextoTeste.java`: Classe que fornece o contexto de variáveis para as expressões SpEL
- `Main.java`: Ponto de entrada da aplicação

## Métricas Coletadas

- **Tempo de execução**: Média, mínimo, máximo, mediana (P50), P95, P99
- **Memória**: Uso inicial, final, usado e máximo disponível
- **Comparação**: Ganho de performance entre os diferentes cenários

## Como Executar

### Pré-requisitos
- Java 21
- Maven 3.6+

### Compilar e Executar

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Ou simplesmente execute a classe `Main` através da sua IDE.

## Configuração

Você pode ajustar os seguintes parâmetros em `SpELBenchmark.java`:

- `NUMERO_ITERACOES`: Número de iterações para cada benchmark (padrão: 100.000)
- `NUMERO_WARMUP`: Número de iterações de warmup (padrão: 10.000)
- `EXPRESSOES`: Array de expressões SpEL para teste

## Exemplo de Saída

O benchmark gera uma saída detalhada mostrando:
- Tempo total e médio de execução
- Percentis (P50, P95, P99)
- Uso de memória
- Comparação entre os cenários com ganho de performance

## Dependências

- Spring Expression Language 6.1.5
- Spring Core 6.1.5
