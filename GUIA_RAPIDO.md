# Guia Rápido de Uso - Sistema Distribuído de Contagem

## Compilação

```bash
cd sistema_distribuido/src
javac *.java
```

## Execução Rápida (Teste Local)

### 1. Iniciar o Servidor R

Em um terminal:

```bash
cd sistema_distribuido/src
java R
```

Você verá:
```
[R HH:MM:SS.mmm] Servidor R iniciado na porta 12345
[R HH:MM:SS.mmm] Processadores disponíveis: X
[R HH:MM:SS.mmm] Aguardando conexões...
```

### 2. Executar o Distribuidor D

Em outro terminal:

```bash
cd sistema_distribuido/src
java D
```

Responda às perguntas:
- **Tamanho do vetor:** Digite um número (ex: 1000)
- **Exibir vetor:** Digite `s` para sim ou `n` para não
- **Número inexistente:** Digite `s` para procurar 111 ou `n` para escolher aleatório

### 3. Ver o Resultado

O sistema exibirá:
```
============================================================
RESULTADO FINAL
============================================================
Número procurado: X
Tamanho do vetor: Y elementos
Servidores utilizados: 3/3
Ocorrências encontradas: Z
Tempo de distribuição: Wms
Tempo total: Vms
============================================================
```

## Execução em Máquinas Diferentes

### 1. Descobrir IPs

Em cada máquina servidora:

**Windows:**
```cmd
ipconfig
```

**Linux/macOS:**
```bash
ifconfig
```

Anote os endereços IP (ex: 192.168.1.10, 192.168.1.11, 192.168.1.12)

### 2. Configurar o Distribuidor

Edite o arquivo `D.java` na linha ~18:

```java
private static final String[] IPS_SERVIDORES = {
    "192.168.1.10",  // Substitua pelos IPs reais
    "192.168.1.11",
    "192.168.1.12"
};
```

Recompile:
```bash
javac D.java
```

### 3. Iniciar Servidores

Em cada máquina servidora:
```bash
cd sistema_distribuido/src
java R
```

### 4. Executar Distribuidor

Na máquina cliente:
```bash
cd sistema_distribuido/src
java D
```

## Testes Recomendados

### Teste 1: Vetor Pequeno (Verificação Visual)
```
Tamanho: 100
Exibir: s
Número inexistente: n
```

### Teste 2: Número Inexistente
```
Tamanho: 500
Exibir: n
Número inexistente: s
```

### Teste 3: Vetor Grande
```
Tamanho: 10000000
Exibir: n
Número inexistente: n
```

## Comparação de Desempenho

Execute o programa sequencial:
```bash
java ContagemSequencial
```

Use os mesmos parâmetros e compare os tempos.

## Testar Limite de Memória

```bash
java MaiorVetorAproximado
```

Para usar mais memória:
```bash
java -Xmx8G MaiorVetorAproximado
```

## Solução de Problemas

### "Connection refused"
- Verifique se o servidor R está rodando
- Verifique se o IP está correto
- Verifique se a porta 12345 está aberta

### "OutOfMemoryError"
- Reduza o tamanho do vetor
- Aumente a memória heap: `java -Xmx4G D`

### Servidor não responde
- Verifique os logs do servidor
- Reinicie o servidor R
- Verifique a conexão de rede

## Atalhos Úteis

**Parar servidor R:** Ctrl+C

**Ver processos Java:** 
```bash
jps
```

**Matar processo Java:**
```bash
kill <PID>
```

## Estrutura de Arquivos

```
sistema_distribuido/
├── src/
│   ├── Comunicado.java
│   ├── Pedido.java
│   ├── Resposta.java
│   ├── ComunicadoEncerramento.java
│   ├── R.java
│   ├── D.java
│   ├── ContagemSequencial.java
│   └── MaiorVetorAproximado.java
├── capturas/
│   ├── teste1_vetor_pequeno.txt
│   ├── teste2_numero_inexistente.txt
│   └── teste3_4_comparacao_desempenho.txt
├── README.md
├── DIARIO_DESENVOLVIMENTO.md
├── RELATORIO_TESTES.md
└── GUIA_RAPIDO.md
```

## Contato

Para dúvidas ou problemas, consulte:
- README.md (documentação completa)
- RELATORIO_TESTES.md (exemplos de execução)
- DIARIO_DESENVOLVIMENTO.md (detalhes de implementação)

