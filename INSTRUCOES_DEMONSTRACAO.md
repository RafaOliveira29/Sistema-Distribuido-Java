# Instruções para Demonstração ao Professor

## Preparação Antes da Aula

### 1. Configuração das Máquinas

**Opção A: Teste Local (1 máquina)**

- Mais simples e rápido

- Bom para demonstrar funcionalidade

- Não demonstra distribuição real

**Opção B: Teste Distribuído (3 máquinas)**

- Demonstra o sistema completo

- Requer configuração de rede

- Mais impressionante

### 2. Checklist de Preparação

- [ ] JDK instalado em todas as máquinas

- [ ] Código compilado (`javac *.java`)

- [ ] IPs das máquinas anotados (se distribuído)

- [ ] Arquivo D.java configurado com IPs corretos

- [ ] Firewall liberado na porta 12345

- [ ] Testes realizados previamente

## Roteiro de Demonstração (15-20 minutos)

### Parte 1: Apresentação do Código (5 min)

**Mostrar a estrutura:**

```
sistema_distribuido/
├── src/
│   ├── Comunicado.java              ← Classe base
│   ├── Pedido.java                  ← Com método contar()
│   ├── Resposta.java                ← Retorna contagem
│   ├── ComunicadoEncerramento.java  ← Sinal de término
│   ├── R.java                       ← Servidor (Receptor)
│   └── D.java                       ← Cliente (Distribuidor)
```

**Destacar pontos importantes:**

1. Hierarquia de classes com `Serializable`

1. Método `contar()` na classe Pedido

1. Processamento paralelo no servidor R (múltiplas threads)

1. Comunicação TCP/IP com ObjectInputStream/ObjectOutputStream

1. Sincronização com `Thread.join()`

### Parte 2: Demonstração Prática (10 min)

#### Demo 1: Vetor Pequeno com Visualização (3 min)

**Terminal 1 - Servidor R:**

```bash
cd sistema_distribuido/src
java R
```

Aguardar mensagem:

```
[R HH:MM:SS] Servidor R iniciado na porta 12345
[R HH:MM:SS] Processadores disponíveis: X
[R HH:MM:SS] Aguardando conexões...
```

**Terminal 2 - Distribuidor D:**

```bash
cd sistema_distribuido/src
java D
```

**Entrada:**

- Tamanho: `100`

- Exibir: `s`

- Número inexistente: `n`

**Pontos a destacar:**

- ✅ Vetor exibido na tela

- ✅ Logs mostrando divisão em 3 partes

- ✅ Conexões estabelecidas

- ✅ Contagem paralela (6 threads por servidor)

- ✅ Agregação correta dos resultados

#### Demo 2: Número Inexistente (2 min)

**Terminal 2 - Distribuidor D:**

```bash
java D
```

**Entrada:**

- Tamanho: `500`

- Exibir: `n`

- Número inexistente: `s`

**Pontos a destacar:**

- ✅ Sistema procura número 111

- ✅ Resultado correto: 0 ocorrências

- ✅ Validação de caso extremo

#### Demo 3: Vetor Grande (5 min)

**Terminal 2 - Distribuidor D:**

```bash
java D
```

**Entrada:**

- Tamanho: `10000000` (10 milhões)

- Exibir: `n`

- Número inexistente: `n`

**Pontos a destacar:**

- ✅ Cada servidor processa ~3,3 milhões de elementos

- ✅ Processamento paralelo em cada servidor

- ✅ Tempo de execução medido

- ✅ Agregação correta (soma das partes)

**Comparar com versão sequencial:**

```bash
java ContagemSequencial
```

**Entrada:** `10000000`

### Parte 3: Análise dos Logs (3 min)

**Mostrar logs do Servidor R:**

- Conexões aceitas

- Pedidos recebidos

- Quantidade de threads usadas

- Tempo de processamento

- Respostas enviadas

- Comunicados de encerramento

**Mostrar logs do Distribuidor D:**

- Geração do vetor

- Divisão em partes

- Conexões estabelecidas

- Pedidos enviados

- Respostas recebidas

- Resultado final agregado

### Parte 4: Perguntas Frequentes (2 min)

**"Por que a versão distribuída foi mais lenta?"**

- Teste local (mesma máquina)

- Overhead de comunicação TCP/IP

- Em ambiente real distribuído, seria mais rápido

**"Quantas threads são usadas?"**

- Servidor: `Runtime.getRuntime().availableProcessors()` threads por servidor

- Cliente: 1 thread por servidor (para comunicação)

**"Como funciona a sincronização?"**

- `Thread.join()` aguarda todas as threads terminarem

- Só então agrega os resultados

**"E se um servidor falhar?"**

- Atualmente, o sistema reporta erro

- Poderia ser implementado fault tolerance

## Checklist Durante a Demonstração

- [ ] Mostrar código das classes de comunicação

- [ ] Mostrar método `contar()` no Pedido

- [ ] Mostrar processamento paralelo no R

- [ ] Mostrar sincronização com `join()` no D

- [ ] Executar teste com vetor pequeno e visualização

- [ ] Executar teste com número inexistente (111)

- [ ] Executar teste com vetor grande (10 milhões)

- [ ] Comparar com versão sequencial

- [ ] Mostrar logs do servidor e cliente

- [ ] Explicar resultados e tempos

## Possíveis Problemas e Soluções

### "Connection refused"

**Causa:** Servidor não está rodando**Solução:** Verificar se `java R` está executando

### "Address already in use"

**Causa:** Porta 12345 já está em uso**Solução:** Matar processo anterior com `kill <PID>`

### "OutOfMemoryError"

**Causa:** Vetor muito grande**Solução:** Usar `-Xmx4G` ou reduzir tamanho

### Servidor não responde

**Causa:** Logs podem estar travados**Solução:** Redirecionar para arquivo: `java R > server.log 2>&1 &`

## Material de Apoio

Ter prontos para mostrar:

- ✅ README.md (documentação completa)

- ✅ DIARIO_DESENVOLVIMENTO.md (cronologia)

- ✅ RELATORIO_TESTES.md (resultados dos testes)

- ✅ Capturas de tela em texto (pasta capturas/)

## Pontos Fortes a Destacar

1. **Todas as especificações atendidas:**
  - ✅ Classes de comunicação serializáveis
  - ✅ Método `contar()` no Pedido
  - ✅ Comunicação TCP/IP
  - ✅ Conexões persistentes
  - ✅ Processamento paralelo
  - ✅ Sincronização com `join()`
  - ✅ Interface interativa
  - ✅ Logs informativos
  - ✅ Tratamento de exceções
  - ✅ Testes com vetores pequenos e grandes
  - ✅ Teste com número inexistente
  - ✅ Programa de comparação sequencial
  - ✅ Documentação completa

1. **Qualidade do código:**
  - Bem estruturado e organizado
  - Comentários claros
  - Tratamento robusto de exceções
  - Logs detalhados com timestamps

1. **Documentação:**
  - README completo
  - Diário de desenvolvimento
  - Relatório de testes
  - Guia rápido
  - Capturas de tela

1. **Testes:**
  - Múltiplos cenários testados
  - Resultados validados
  - Comparação de desempenho

## Tempo Estimado

| Etapa | Tempo |
| --- | --- |
| Apresentação do código | 5 min |
| Demo 1: Vetor pequeno | 3 min |
| Demo 2: Número inexistente | 2 min |
| Demo 3: Vetor grande | 5 min |
| Análise dos logs | 3 min |
| Perguntas e respostas | 2 min |
| **TOTAL** | **20 min** |

## Dicas Finais

1. **Testar tudo antes:** Execute todos os testes 1 hora antes da demonstração

1. **Ter backup:** Levar código em pen drive e na nuvem

1. **Preparar ambiente:** Ter terminais já abertos e posicionados

1. **Praticar:** Ensaiar a demonstração pelo menos uma vez

1. **Ser confiante:** Você implementou tudo corretamente!

## Contato de Emergência

Se houver problemas técnicos durante a demonstração:

1. Mostrar as capturas de tela dos testes (pasta capturas/)

1. Mostrar o relatório de testes (RELATORIO_TESTES.md)

1. Explicar o código e a arquitetura

**Boa sorte na demonstração! 🚀**

