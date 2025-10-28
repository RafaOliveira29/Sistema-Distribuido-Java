# Relatório de Testes - Sistema Distribuído de Contagem

## Resumo Executivo

Este relatório documenta os testes realizados no sistema distribuído de contagem em Java. Todos os testes foram executados com sucesso, validando o correto funcionamento da comunicação TCP/IP, processamento paralelo e agregação de resultados.

---

## Ambiente de Testes

**Sistema Operacional:** Ubuntu 22.04 LTS  
**Java:** OpenJDK 11  
**Processadores Disponíveis:** 6 núcleos  
**Memória RAM:** Suficiente para vetores de até ~985 milhões de elementos  
**Configuração:** Testes locais (localhost) com 3 servidores simulados  

---

## Teste 1: Vetor Pequeno com Visualização

**Objetivo:** Validar funcionamento básico com vetor pequeno e conferir resultados visualmente.

**Parâmetros:**
- Tamanho do vetor: 1.000 elementos
- Exibir vetor: Sim
- Número inexistente: Não
- Número procurado: -2 (escolhido aleatoriamente)

**Resultados:**
- Ocorrências encontradas: 6
- Tempo de distribuição: 265ms
- Tempo total: 323ms
- Servidores utilizados: 3/3

**Divisão do trabalho:**
- Servidor 1: 333 elementos → 3 ocorrências
- Servidor 2: 333 elementos → 2 ocorrências
- Servidor 3: 334 elementos → 1 ocorrência

**Status:** ✅ **APROVADO**

**Observações:** O vetor foi exibido na tela e as ocorrências foram conferidas manualmente. A soma das contagens parciais (3+2+1=6) está correta.

---

## Teste 2: Número Inexistente

**Objetivo:** Validar comportamento quando o número procurado não existe no vetor.

**Parâmetros:**
- Tamanho do vetor: 500 elementos
- Exibir vetor: Não
- Número inexistente: Sim (111)
- Número procurado: 111

**Resultados:**
- Ocorrências encontradas: 0
- Tempo de distribuição: 177ms
- Tempo total: 195ms
- Servidores utilizados: 3/3

**Divisão do trabalho:**
- Servidor 1: 168 elementos → 0 ocorrências
- Servidor 2: 166 elementos → 0 ocorrências
- Servidor 3: 166 elementos → 0 ocorrências

**Status:** ✅ **APROVADO**

**Observações:** Como esperado, o número 111 não existe no range [-100, 100], e o sistema corretamente retornou 0 ocorrências.

---

## Teste 3: Contagem Sequencial (Baseline)

**Objetivo:** Estabelecer baseline de desempenho com contagem sequencial.

**Parâmetros:**
- Tamanho do vetor: 10.000.000 elementos
- Exibir vetor: Não
- Número inexistente: Não
- Número procurado: -80 (escolhido aleatoriamente)

**Resultados:**
- Ocorrências encontradas: 49.841
- Tempo de contagem: 10ms
- Tempo total: 144ms

**Status:** ✅ **APROVADO**

**Observações:** A contagem sequencial é muito rápida para este tamanho de vetor. Este resultado serve como baseline para comparação com a versão distribuída.

---

## Teste 4: Contagem Distribuída (10 Milhões)

**Objetivo:** Validar funcionamento com vetor grande e comparar desempenho.

**Parâmetros:**
- Tamanho do vetor: 10.000.000 elementos
- Exibir vetor: Não
- Número inexistente: Não
- Número procurado: 52 (escolhido aleatoriamente)

**Resultados:**
- Ocorrências encontradas: 49.755
- Tempo de distribuição: 240ms
- Tempo total: 388ms
- Servidores utilizados: 3/3

**Divisão do trabalho:**
- Servidor 1: 3.333.333 elementos → 16.530 ocorrências
- Servidor 2: 3.333.334 elementos → 16.847 ocorrências
- Servidor 3: 3.333.333 elementos → 16.378 ocorrências

**Status:** ✅ **APROVADO**

**Observações:** A soma das contagens parciais (16.530+16.847+16.378=49.755) está correta. Cada servidor processou aproximadamente 1/3 do vetor usando 6 threads em paralelo.

---

## Teste 5: Tamanho Máximo de Vetor

**Objetivo:** Determinar o limite de memória disponível para alocação de vetores.

**Resultados:**
- Maior vetor alocado: 985.261.143 elementos
- Memória estimada: 939,62 MB
- Tempo de teste: 2,29 segundos
- Falhou em: 1.477.891.713 elementos

**Status:** ✅ **APROVADO**

**Observações:** O sistema consegue alocar vetores de quase 1 bilhão de elementos. Para vetores maiores, seria necessário aumentar a memória heap da JVM com `-Xmx`.

---

## Comparação de Desempenho

### Teste com 10.000.000 elementos

| Métrica | Sequencial | Distribuído | Diferença |
|---------|-----------|-------------|-----------|
| Tempo de processamento | 10ms | 240ms | +2300% |
| Tempo total | 144ms | 388ms | +169% |
| Threads utilizadas | 1 | 18 (3 servidores × 6 threads) | - |
| Servidores | 1 | 3 | - |

**Análise:**

No ambiente de teste local (todos os servidores na mesma máquina), a versão distribuída foi mais lenta devido ao overhead de:
- Estabelecimento de conexões TCP/IP
- Serialização e transmissão de objetos
- Sincronização de threads
- Divisão e agregação de dados

**Projeção para Ambiente Distribuído Real:**

Em um ambiente com 3 máquinas físicas diferentes:
- Cada máquina processaria 1/3 do vetor independentemente
- Não haveria contenção por recursos (CPU, memória, cache)
- O processamento seria verdadeiramente paralelo
- Espera-se redução significativa no tempo total (próximo a 1/3 do tempo sequencial)

---

## Validação dos Requisitos

### Requisitos Funcionais

| Requisito | Status | Observações |
|-----------|--------|-------------|
| Geração de vetor aleatório [-100, 100] | ✅ | Implementado e testado |
| Escolha aleatória de número | ✅ | Funciona corretamente |
| Divisão do vetor em partes | ✅ | Divisão equitativa implementada |
| Comunicação TCP/IP | ✅ | Porta 12345, conexões estáveis |
| Serialização de objetos | ✅ | Classes implementam Serializable |
| Conexões persistentes | ✅ | Mantidas até ComunicadoEncerramento |
| Processamento paralelo no servidor | ✅ | Usa todas as threads disponíveis |
| Agregação de resultados | ✅ | Soma correta das contagens parciais |

### Requisitos de Interface

| Requisito | Status | Observações |
|-----------|--------|-------------|
| Configurar tamanho do vetor | ✅ | Interface interativa |
| Opção de exibir vetor | ✅ | Funciona para vetores pequenos |
| Teste com número inexistente (111) | ✅ | Retorna 0 corretamente |
| Logs informativos | ✅ | Timestamps e detalhes completos |

### Boas Práticas

| Requisito | Status | Observações |
|-----------|--------|-------------|
| Tratamento de exceções | ✅ | Try-catch adequados |
| Thread.join() para sincronização | ✅ | Implementado corretamente |
| Testes com vetores pequenos | ✅ | Teste 1 e 2 |
| Programa de comparação sequencial | ✅ | ContagemSequencial.java |
| Medição de tempo | ✅ | System.currentTimeMillis() |
| Documentação | ✅ | README e diário completos |

---

## Logs de Exemplo

### Servidor R

```
[R 23:57:11.136] Conexão aceita de 127.0.0.1
[R 23:57:11.218] Pedido recebido de 127.0.0.1 - Vetor com 333 elementos, procurando: -2
[R 23:57:11.221] Usando 6 threads para processamento paralelo
[R 23:57:11.234] Contagem concluída: 3 ocorrências em 6ms
[R 23:57:11.236] Resposta enviada para 127.0.0.1
[R 23:57:11.286] Comunicado de encerramento recebido de 127.0.0.1
[R 23:57:11.289] Conexão com 127.0.0.1 encerrada. Aguardando novas conexões...
```

### Distribuidor D

```
[D 23:57:11.108] Número escolhido aleatoriamente: -2
[D 23:57:11.119] Dividindo vetor em 3 partes de ~333 elementos
[D 23:57:11.120] Iniciando distribuição para servidores...
[D 23:57:11.121] Conectando ao servidor 127.0.0.1:12345
[D 23:57:11.136] Conectado a 127.0.0.1
[D 23:57:11.151] Enviando pedido para 127.0.0.1 - 333 elementos
[D 23:57:11.282] Resposta recebida de 127.0.0.1: 3 ocorrências
[D 23:57:11.284] Comunicado de encerramento enviado para 127.0.0.1
[D 23:57:11.285] Conexão com 127.0.0.1 encerrada
```

---

## Conclusão

Todos os testes foram executados com sucesso, validando:

1. ✅ **Funcionalidade:** O sistema conta corretamente as ocorrências de números no vetor
2. ✅ **Distribuição:** O trabalho é dividido adequadamente entre os servidores
3. ✅ **Paralelização:** Cada servidor usa múltiplas threads para processar sua parte
4. ✅ **Comunicação:** TCP/IP com serialização funciona perfeitamente
5. ✅ **Robustez:** Tratamento adequado de exceções e casos extremos
6. ✅ **Interface:** Sistema interativo e fácil de usar
7. ✅ **Documentação:** Logs claros e informativos

O sistema está pronto para demonstração e pode ser facilmente adaptado para execução em múltiplas máquinas reais.

---

**Elaborado por:** Gabriel  
**Data:** 25 de outubro de 2024  
**Total de testes:** 5  
**Testes aprovados:** 5 (100%)

