# Sistema Distribuído de Contagem em Java

## Descrição

Este projeto implementa um sistema distribuído de contagem de números em Java, desenvolvido como trabalho da disciplina de Programação Paralela e Distribuída. O sistema é composto por um programa **Distribuidor (D)** que gera um grande vetor de números aleatórios e distribui partes deste vetor para múltiplos **Receptores (R)**, que realizam a contagem em paralelo usando múltiplas threads.

## Estrutura do Projeto

```
sistema_distribuido/
├── src/
│   ├── Comunicado.java              # Classe base para comunicação
│   ├── Pedido.java                  # Classe para pedidos de contagem
│   ├── Resposta.java                # Classe para respostas
│   ├── ComunicadoEncerramento.java  # Classe para sinalizar encerramento
│   ├── R.java                       # Programa Receptor (Servidor)
│   ├── D.java                       # Programa Distribuidor (Cliente)
│   ├── ContagemSequencial.java      # Programa sequencial para comparação
│   └── MaiorVetorAproximado.java    # Programa para testar limites de memória
├── iniciar_servidores.sh            # Script para iniciar servidores
└── README.md                        # Este arquivo
```

## Características Implementadas

### Classes de Comunicação

1. **Comunicado**: Classe base serializável para todas as comunicações
2. **Pedido**: Contém vetor de números e número a ser procurado, com método `contar()`
3. **Resposta**: Retorna o resultado da contagem
4. **ComunicadoEncerramento**: Sinaliza o término da comunicação

### Programa R (Receptor/Servidor)

- Aceita conexões TCP/IP na porta 12345
- Mantém conexões persistentes até receber `ComunicadoEncerramento`
- Processa pedidos usando múltiplas threads (uma por processador)
- Utiliza `Runtime.getRuntime().availableProcessors()` para determinar número de threads
- Registra logs detalhados de todas as operações

### Programa D (Distribuidor/Cliente)

- Gera vetor de números aleatórios entre -100 e 100
- Escolhe aleatoriamente um número do vetor para contar
- Divide o vetor em partes iguais para cada servidor
- Cria uma thread para cada servidor R
- Usa `Thread.join()` para sincronizar as threads
- Agrega os resultados e exibe o total
- Envia `ComunicadoEncerramento` ao finalizar

### Funcionalidades Adicionais

- **Opção de exibir o vetor**: Para vetores pequenos, permite visualização
- **Teste com número inexistente**: Permite procurar o número 111 (que não existe no range -100 a 100)
- **Tamanho configurável**: Usuário define o tamanho do vetor
- **Logs informativos**: Timestamps e informações detalhadas em ambos os programas
- **Tratamento de exceções**: Captura e trata adequadamente erros de conexão e I/O

### Programa de Comparação

- **ContagemSequencial.java**: Realiza a mesma contagem sem paralelismo ou distribuição
- Permite comparação de desempenho entre abordagens sequencial e distribuída

### Programa de Teste de Memória

- **MaiorVetorAproximado.java**: Descobre o maior vetor que pode ser alocado
- Útil para determinar limites antes de executar testes

## Como Compilar

```bash
cd sistema_distribuido/src
javac *.java
```

## Como Executar

### 1. Descobrir IPs das Máquinas

**Windows:**
```cmd
ipconfig
```

**Linux/macOS:**
```bash
ifconfig
```

### 2. Configurar IPs no Distribuidor

Edite o arquivo `D.java` e altere o array `IPS_SERVIDORES`:

```java
private static final String[] IPS_SERVIDORES = {
    "192.168.1.10",  // IP da primeira máquina
    "192.168.1.11",  // IP da segunda máquina
    "192.168.1.12"   // IP da terceira máquina
};
```

### 3. Iniciar Servidores R

Em cada máquina servidora, execute:

```bash
cd sistema_distribuido/src
java R
```

O servidor ficará aguardando conexões na porta 12345.

### 4. Executar o Distribuidor D

Na máquina cliente, execute:

```bash
cd sistema_distribuido/src
java D
```

O programa solicitará:
- Tamanho do vetor
- Se deseja exibir o vetor
- Se deseja procurar um número inexistente (111)

### 5. Executar Contagem Sequencial (para comparação)

```bash
cd sistema_distribuido/src
java ContagemSequencial
```

### 6. Testar Tamanho Máximo de Vetor

```bash
cd sistema_distribuido/src
java MaiorVetorAproximado
```

Para usar mais memória:

```bash
java -Xmx8G MaiorVetorAproximado
```

## Testes Locais

Para testar localmente (em uma única máquina), você pode:

1. Deixar os IPs configurados como `127.0.0.1`
2. Executar uma instância do servidor R
3. Executar o distribuidor D

O sistema funcionará normalmente, mas sem o benefício da distribuição real entre máquinas.

## Exemplos de Saída

### Servidor R

```
[R 23:56:57.648] Servidor R iniciado na porta 12345
[R 23:56:57.680] Processadores disponíveis: 6
[R 23:56:57.879] Aguardando conexões...
[R 23:57:11.136] Conexão aceita de 127.0.0.1
[R 23:57:11.218] Pedido recebido de 127.0.0.1 - Vetor com 333 elementos, procurando: -2
[R 23:57:11.221] Usando 6 threads para processamento paralelo
[R 23:57:11.234] Contagem concluída: 3 ocorrências em 6ms
[R 23:57:11.236] Resposta enviada para 127.0.0.1
```

### Distribuidor D

```
[D 23:57:11.108] Número escolhido aleatoriamente: -2
[D 23:57:11.119] Dividindo vetor em 3 partes de ~333 elementos
[D 23:57:11.120] 
Iniciando distribuição para servidores...
[D 23:57:11.121] Conectando ao servidor 127.0.0.1:12345
[D 23:57:11.282] Resposta recebida de 127.0.0.1: 3 ocorrências
============================================================
RESULTADO FINAL
============================================================
Número procurado: -2
Tamanho do vetor: 1,000 elementos
Servidores utilizados: 3/3
Ocorrências encontradas: 6
Tempo de distribuição: 265ms
Tempo total: 323ms
============================================================
```

## Comparação de Desempenho

### Teste com 10.000.000 elementos

**Contagem Sequencial:**
- Tempo de contagem: 10ms
- Tempo total: 144ms

**Contagem Distribuída (3 servidores):**
- Tempo de distribuição: 240ms
- Tempo total: 388ms

**Observação:** Para vetores muito grandes e em máquinas realmente distribuídas, o sistema paralelo tende a ser mais eficiente. Em testes locais, o overhead de comunicação pode superar os ganhos de paralelização.

## Tecnologias Utilizadas

- **Java 11**: Linguagem de programação
- **TCP/IP**: Protocolo de comunicação
- **Serialização de Objetos**: Para transmissão de dados
- **Threads**: Para processamento paralelo
- **ServerSocket/Socket**: Para comunicação cliente-servidor

## Requisitos

- Java Development Kit (JDK) 11 ou superior
- Máquinas conectadas na mesma rede (para testes distribuídos)
- Portas de rede abertas (porta 12345)

## Boas Práticas Implementadas

✅ Captura e tratamento de exceções  
✅ Uso de `Thread.join()` para sincronização  
✅ Opção de configurar tamanho do vetor  
✅ Opção de exibir o vetor  
✅ Teste com número inexistente  
✅ Testes com vetores pequenos  
✅ Logs informativos com timestamps  
✅ Programa de comparação sequencial  
✅ Medição de tempo de execução  
✅ Documentação completa  

## Autores

Desenvolvido como trabalho acadêmico da disciplina de Programação Paralela e Distribuída.

## Data de Entrega

Demonstração prevista para a aula seguinte a 23 de outubro de 2024.

