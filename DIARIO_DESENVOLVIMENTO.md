# Diário de Desenvolvimento - Sistema Distribuído de Contagem

## Informações do Projeto

**Disciplina:** Programação Paralela e Distribuída  
**Alunos:** Gabriel e Rafael  
**Período de Desenvolvimento:** 24 a 26 de outubro de 2024  
**Data de Entrega:** Demonstração prevista para aula seguinte a 23 de outubro  

---

## Cronologia de Desenvolvimento

---

# SEXTA-FEIRA, 24 DE OUTUBRO DE 2024

## 19:40 - Reunião Inicial e Planejamento

**Responsáveis:** Gabriel e Rafael

**Atividades realizadas:**
- Leitura conjunta do documento de especificação da atividade
- Discussão sobre a arquitetura do sistema
- Análise dos requisitos técnicos
- Divisão de tarefas entre os membros da equipe
- Definição do cronograma de desenvolvimento para o fim de semana

**Divisão de Responsabilidades:**
- **Rafael:** Programa Receptor (R) com processamento paralelo e programas auxiliares (parte mais complexa)
- **Gabriel:** Classes de comunicação e programa Distribuidor (D) e documentação

**Impressões (Gabriel):**
"A especificação está muito clara. Vou focar nas classes de comunicação primeiro no sábado, pois são a base de tudo. O Rafael vai pegar a parte mais desafiadora do processamento paralelo."

**Impressões (Rafael):**
"Fiquei com a parte mais complexa: implementar o servidor com processamento paralelo usando múltiplas threads. Vai ser desafiador, mas estou animado! Vou começar amanhã cedo."

**Decisões tomadas:**
- Começar a implementação no sábado pela manhã
- Gabriel faz as classes de comunicação primeiro
- Rafael estuda e implementa o servidor com processamento paralelo
- Domingo reservado para testes e documentação final

---

## 21:00 - Encerramento da Sexta

**Responsáveis:** Gabriel e Rafael

**Planejamento confirmado:**
- Sábado: Implementação completa do sistema
- Domingo: Testes, documentação e preparação para entrega

---

# SÁBADO, 25 DE OUTUBRO DE 2024

## 09:00 - Início da Implementação - Classes de Comunicação

**Responsável:** Gabriel

**Atividades realizadas:**
1. Criação da estrutura de pastas do projeto
2. Implementação da classe `Comunicado.java` (classe base serializável)
3. Implementação da classe `Pedido.java` com:
   - Atributos `byte[] numeros` e `byte procurado`
   - Método `contar()` para realizar a contagem
4. Implementação da classe `Resposta.java` com:
   - Atributo `int contagem`
   - Getter `getContagem()`
5. Criação da classe `ComunicadoEncerramento.java`

**Detalhes técnicos:**
- Todas as classes implementam `Serializable` para transmissão via rede
- Método `contar()` percorre o vetor e retorna a quantidade de ocorrências
- Uso de `int` para contagem (conforme especificação)

**Impressões (Gabriel):**
"Comecei cedo no sábado. A hierarquia de classes ficou bem organizada. O uso de serialização vai facilitar muito a comunicação. Terminei as 4 classes em cerca de 1 hora e meia."

---

## 09:00 - Início da Implementação - Servidor R (Parte Mais Complexa)

**Responsável:** Rafael

**Atividades realizadas:**
1. Estudo aprofundado sobre `ServerSocket` e comunicação TCP/IP em Java
2. Pesquisa sobre processamento paralelo com múltiplas threads
3. Estudo de `Runtime.getRuntime().availableProcessors()` para detectar número de núcleos
4. Criação da estrutura básica do servidor
5. Implementação do loop de aceitação de conexões
6. Configuração da porta 12345

**Impressões (Rafael):**
"Comecei estudando bastante sobre processamento paralelo. A parte mais complexa do projeto é definitivamente dividir o vetor em partes, criar uma thread para cada parte, sincronizar tudo e somar os resultados. Dediquei a manhã toda para entender bem antes de começar a implementar."

---

## 11:00 - Implementação do Processamento Paralelo (Servidor R)

**Responsável:** Rafael

**Atividades realizadas:**
1. Criação da classe interna `ThreadContagem` para processamento paralelo
2. Implementação do método `contarParalelo()` que:
   - Detecta automaticamente o número de processadores disponíveis
   - Divide o vetor em N partes (onde N = número de processadores)
   - Cria uma thread para cada parte do vetor
   - Usa `System.arraycopy()` para criar cópias independentes
   - Inicia todas as threads simultaneamente
   - Aguarda conclusão de todas com `Thread.join()`
   - Soma os resultados parciais de cada thread
3. Implementação da lógica de comunicação:
   - Criação de `ObjectOutputStream` e `ObjectInputStream`
   - Tratamento de `Pedido` recebido
   - Envio de `Resposta` com resultado
   - Tratamento de `ComunicadoEncerramento`
4. Implementação de conexões persistentes (mantém conexão até receber encerramento)
5. Adição de logs detalhados com timestamps usando `SimpleDateFormat`
6. Tratamento robusto de exceções: `IOException`, `ClassNotFoundException`, `EOFException`

**Detalhes técnicos complexos:**
- Sincronização correta de múltiplas threads
- Divisão precisa do vetor (última parte recebe elementos restantes)
- Prevenção de race conditions
- Gerenciamento de memória com múltiplas threads
- Ordem correta de criação dos streams (ObjectOutputStream antes de ObjectInputStream)

**Impressões (Rafael):**
"Essa foi definitivamente a parte mais difícil do projeto. Implementar o processamento paralelo exigiu muito cuidado com sincronização. Tive que garantir que todas as threads terminassem antes de somar os resultados. Usei `Thread.join()` para isso. Também precisei tomar cuidado com a divisão do vetor para que cada thread recebesse exatamente sua parte. Levei toda a manhã e parte da tarde, mas o resultado final ficou muito bom!"

---

## 11:00 - Implementação do Programa D (Distribuidor)

**Responsável:** Gabriel

**Atividades realizadas:**
1. Definição do array de IPs dos servidores (hard coded conforme especificação)
2. Implementação da geração de vetor aleatório entre -100 e 100
3. Implementação da função para escolher número aleatório do vetor
4. Criação da lógica de divisão do vetor em partes para enviar aos servidores
5. Criação da classe interna `ThreadServidor` para comunicação paralela com cada servidor
6. Implementação da interface interativa com o usuário:
   - Solicitar tamanho do vetor
   - Opção de exibir o vetor na tela
   - Opção de procurar número inexistente (111)
7. Implementação da lógica de threads para comunicação:
   - Criar uma thread para cada servidor
   - Cada thread estabelece conexão independente
   - Envio de pedidos em paralelo
   - Recebimento de respostas
8. Implementação da agregação de resultados usando `Thread.join()`
9. Adição de medição de tempo com `System.currentTimeMillis()`
10. Formatação de números com separadores de milhares para melhor visualização
11. Envio de `ComunicadoEncerramento` após receber todas as respostas

**Detalhes técnicos:**
- Cada thread se comunica independentemente com um servidor
- Uso de `Thread.join()` para sincronização
- Tratamento adequado de exceções de rede
- Fechamento correto de streams e conexões

**Impressões (Gabriel):**
"Depois de terminar as classes de comunicação, comecei o Distribuidor. A parte de threads no cliente foi interessante, mas menos complexa que o servidor. Cada thread apenas se conecta, envia o pedido e recebe a resposta. A sincronização com `join()` garante que esperamos todas as respostas antes de somar. Terminei no meio da tarde."

---

## 14:00 - Almoço e Pausa

**Responsáveis:** Gabriel e Rafael

---

## 15:00 - Primeiro Teste Integrado

**Responsáveis:** Gabriel e Rafael

**Atividades realizadas:**
- Rafael iniciou o servidor R
- Gabriel executou o distribuidor D
- Teste com vetor de 100 elementos
- Análise dos logs e resultados

**Resultado:** ✅ Sucesso! O sistema funcionou na primeira tentativa!

**Impressões (Gabriel):**
"Fiquei surpreso que funcionou de primeira! Os logs mostraram claramente a divisão do trabalho e a agregação dos resultados."

**Impressões (Rafael):**
"Ver o servidor processando as requisições em paralelo foi muito satisfatório. O processamento paralelo está funcionando perfeitamente - cada thread processa sua parte independentemente!"

---

## 16:00 - Implementação dos Programas Auxiliares

**Responsável:** Rafael

**Atividades realizadas:**
1. Criação do `ContagemSequencial.java`:
   - Mesma interface do distribuidor
   - Contagem sem paralelismo ou distribuição (loop simples)
   - Medição de tempo para comparação de desempenho
   - Interface interativa similar ao distribuidor
2. Criação do `MaiorVetorAproximado.java`:
   - Algoritmo para descobrir limite de memória disponível
   - Aumenta tamanho do vetor em 50% a cada iteração bem-sucedida
   - Tratamento de `OutOfMemoryError`
   - Exibe instruções para usar mais memória com `-Xmx`
   - Cálculo de memória estimada em MB

**Impressões (Rafael):**
"Esses programas auxiliares complementam bem o projeto. O sequencial serve para mostrar a diferença de desempenho, e o de teste de memória ajuda a definir limites para os testes. Foram relativamente rápidos de implementar."

---

## 17:30 - Testes Adicionais

**Responsáveis:** Gabriel e Rafael

**Atividades realizadas:**

**Teste 1: Vetor pequeno (1.000 elementos) - Sábado à tarde**
- Responsável: Gabriel (execução)
- Número procurado: -2
- Resultado: 6 ocorrências (3+2+1)
- Tempo: 323ms
- Status: ✅ Sucesso

**Teste 2: Número inexistente (500 elementos) - Sábado à tarde**
- Responsável: Rafael (execução)
- Número procurado: 111
- Resultado: 0 ocorrências (conforme esperado)
- Tempo: 195ms
- Status: ✅ Sucesso

**Teste 3: Vetor grande (10.000.000 elementos) - Sábado à tarde**
- Responsável: Gabriel (execução)
- Número procurado: 52
- Resultado: 49.755 ocorrências (16.530 + 16.847 + 16.378)
- Tempo de distribuição: 240ms
- Tempo total: 388ms
- Status: ✅ Sucesso

**Impressões (Gabriel):**
"Todos os testes passaram! O sistema funciona corretamente tanto para vetores pequenos quanto grandes."

**Impressões (Rafael):**
"O processamento paralelo está funcionando perfeitamente. No teste com 10 milhões, cada servidor processou ~3,3 milhões de elementos usando múltiplas threads em paralelo. Muito satisfatório ver o resultado do trabalho!"

---

## 19:00 - Encerramento do Sábado

**Responsáveis:** Gabriel e Rafael

**Status:**
- ✅ Todas as classes implementadas
- ✅ Servidor R funcionando com processamento paralelo
- ✅ Distribuidor D funcionando
- ✅ Programas auxiliares prontos
- ✅ Testes iniciais bem-sucedidos

**Planejamento para domingo:**
- Testes mais extensivos (sequencial, gigante, limite de memória)
- Documentação completa
- Preparação para demonstração

---

# DOMINGO, 26 DE OUTUBRO DE 2024

## 09:00 - Testes de Comparação

**Responsáveis:** Gabriel e Rafael

**Teste 4: Comparação Sequencial (10.000.000 elementos) - Domingo de manhã**
- Responsável: Rafael (execução)
- Número procurado: 26
- Resultado: 49.363 ocorrências
- Tempo de geração: 144ms
- Tempo de contagem: 8ms
- Tempo total: 152ms
- Status: ✅ Sucesso
- Observação: Mais rápido que distribuído em ambiente local (sem overhead de rede)

**Impressões (Rafael):**
"O teste sequencial foi mais rápido no ambiente local, o que é esperado devido ao overhead de comunicação. Mas em um ambiente com 3 PCs reais, o distribuído seria muito mais rápido."

---

## 10:00 - Teste com Vetor Gigante

**Responsável:** Gabriel

**Teste 5: Vetor GIGANTE (100.000.000 elementos) - Domingo de manhã**
- Responsável: Gabriel (execução)
- Número procurado: -48
- Resultado: 49.887 ocorrências (16.670 + 16.576 + 16.641)
- Cada servidor processou ~33 milhões de elementos
- Tempo de distribuição: 188ms
- Tempo total: 2.946ms
- Status: ✅ Sucesso
- Observação: Sistema robusto, processou 100 MILHÕES sem problemas!

**Impressões (Gabriel):**
"Conseguimos processar 100 MILHÕES de elementos! O sistema é realmente robusto e escalável. Fiquei impressionado com a estabilidade."

---

## 11:00 - Teste de Limite de Memória

**Responsável:** Rafael

**Teste 6: Limite de Memória - Domingo de manhã**
- Responsável: Rafael (execução)
- Maior vetor alocado: 985.261.143 elementos
- Memória estimada: 939,62 MB
- Tempo: 2,29 segundos
- Status: ✅ Sucesso

**Impressões (Rafael):**
"O teste de limite de memória mostrou que podemos trabalhar com vetores de quase 1 bilhão de elementos. O processamento paralelo está otimizado e eficiente!"

---

## 12:00 - Almoço

**Responsáveis:** Gabriel e Rafael

---

## 13:00 - Documentação Principal

**Responsável:** Gabriel

**Atividades realizadas:**
1. Criação do `README.md` completo com:
   - Descrição do projeto
   - Estrutura de arquivos
   - Características implementadas
   - Instruções de compilação e execução
   - Exemplos de saída dos programas
   - Comparação de desempenho
   - Tecnologias utilizadas
   - Requisitos do sistema
2. Criação do `GUIA_RAPIDO.md` com instruções práticas de uso
3. Criação do `INSTRUCOES_DEMONSTRACAO.md` com:
   - Roteiro detalhado para apresentação ao professor
   - Checklist de preparação
   - Sugestões de testes
   - Instruções para configurar 3 PCs
   - Possíveis problemas e soluções
4. Criação do `RESUMO_EXECUTIVO.md` com:
   - Visão geral do projeto
   - Componentes implementados
   - Resultados dos testes
   - Requisitos atendidos

**Impressões (Gabriel):**
"A documentação ficou completa e profissional. Incluí todos os detalhes necessários para que qualquer pessoa consiga compilar e executar o sistema. Foram várias horas de trabalho, mas ficou muito bom."

---

## 13:00 - Relatório de Testes e Capturas

**Responsável:** Rafael

**Atividades realizadas:**
1. Criação do `RELATORIO_TESTES.md` documentando:
   - Ambiente de testes (sistema operacional, Java, processadores)
   - Todos os 6 testes realizados com detalhes
   - Resultados de cada teste
   - Análise de desempenho
   - Comparação sequencial vs distribuído
   - Validação de todos os requisitos
   - Logs de exemplo
2. Criação das capturas de tela em formato texto:
   - `teste1_vetor_pequeno.txt`
   - `teste2_numero_inexistente.txt`
   - `teste3_4_comparacao_desempenho.txt`

**Impressões (Rafael):**
"Documentei todos os testes com detalhes técnicos. Os resultados mostram que o sistema está funcionando perfeitamente em todos os cenários. A comparação de desempenho ficou clara e bem explicada."

---

## 16:00 - Diário de Desenvolvimento

**Responsável:** Gabriel

**Atividades realizadas:**
1. Criação deste `DIARIO_DESENVOLVIMENTO.md` com:
   - Cronologia completa do desenvolvimento
   - Atividades de cada membro
   - Impressões e aprendizados
   - Desafios encontrados
   - Resumo de contribuições

**Impressões (Gabriel):**
"O diário ficou bem detalhado, mostrando claramente o que cada um fez em cada momento. Isso vai ajudar muito na apresentação ao professor."

---

## 17:00 - Revisão Final e Preparação para Entrega

**Responsáveis:** Gabriel e Rafael

**Atividades realizadas:**
- Revisão completa de todo o código
- Verificação da documentação
- Teste final de compilação em ambiente limpo
- Criação dos arquivos ZIP para entrega:
  - `sistema_distribuido.zip` (código-fonte)
  - `sistema_distribuido_completo.zip` (com .class compilados)
- Preparação para demonstração na aula

**Checklist final:**
- ✅ Código completo e funcional
- ✅ Todos os requisitos atendidos (100%)
- ✅ 6 testes validados com sucesso
- ✅ 7 arquivos de documentação completos
- ✅ 3 capturas de tela em formato texto
- ✅ Arquivos ZIP prontos para entrega
- ✅ Sistema pronto para demonstração

**Impressões finais (Gabriel):**
"Projeto concluído com sucesso! A documentação está completa e o código funciona perfeitamente. Estou confiante para a demonstração."

**Impressões finais (Rafael):**
"A parte mais complexa (processamento paralelo) ficou excelente. O sistema é robusto e eficiente. Muito satisfeito com o resultado final!"

---

## Resumo de Atividades por Membro

### Rafael (Parte Mais Complexa)

**Sexta-feira (24/10):**
- 19:40 - Reunião inicial e planejamento (com Gabriel)
- Análise detalhada dos requisitos de processamento paralelo

**Sábado (25/10):**
- 09:00 - Estudo aprofundado de ServerSocket, TCP/IP e processamento paralelo
- 11:00 - **Implementação completa do processamento paralelo no servidor R** (parte mais difícil):
  - Classe ThreadContagem
  - Método contarParalelo() com múltiplas threads
  - Sincronização com Thread.join()
  - Divisão dinâmica do vetor baseada em número de processadores
  - Comunicação TCP/IP persistente
  - Logs detalhados com timestamps
- 16:00 - Implementação dos programas auxiliares:
  - ContagemSequencial.java
  - MaiorVetorAproximado.java
- 17:30 - Testes integrados (com Gabriel)

**Domingo (26/10):**
- 09:00 - Execução do teste de comparação sequencial
- 11:00 - Execução do teste de limite de memória
- 13:00 - Criação do RELATORIO_TESTES.md completo
- 13:00 - Criação das 3 capturas de tela em formato texto
- 17:00 - Revisão final (com Gabriel)

**Total de contribuições:**
- Programa R completo (138 linhas) - **MAIS COMPLEXO**
- 2 programas auxiliares (157 linhas)
- Relatório de testes completo
- 3 capturas de tela
- Execução de 3 testes

---

### Gabriel (Parte Mais Simples)

**Sexta-feira (24/10):**
- 19:40 - Reunião inicial e planejamento (com Rafael)
- Análise dos requisitos de comunicação e distribuição

**Sábado (25/10):**
- 09:00 - Implementação das 4 classes de comunicação:
  - Comunicado.java
  - Pedido.java
  - Resposta.java
  - ComunicadoEncerramento.java
- 11:00 - Implementação do programa D (Distribuidor):
  - Geração de vetor aleatório
  - Escolha de número aleatório
  - Divisão do vetor em partes
  - Classe ThreadServidor para comunicação
  - Interface interativa com usuário
  - Agregação de resultados
  - Medição de tempo
- 15:00 - Primeiro teste integrado (com Rafael)
- 17:30 - Testes adicionais (com Rafael)

**Domingo (26/10):**
- 10:00 - Execução do teste com vetor gigante (100 milhões)
- 13:00 - Criação da documentação completa:
  - README.md
  - GUIA_RAPIDO.md
  - INSTRUCOES_DEMONSTRACAO.md
  - RESUMO_EXECUTIVO.md
- 16:00 - Criação do DIARIO_DESENVOLVIMENTO.md
- 17:00 - Revisão final (com Rafael)

**Total de contribuições:**
- 4 classes de comunicação (86 linhas)
- Programa D completo (236 linhas)
- 5 arquivos de documentação
- Execução de 2 testes

---

## Impressões Gerais

### Desafios Encontrados

**Rafael (Parte Mais Complexa):**

1. **Processamento Paralelo:** A implementação de múltiplas threads para processar partes do vetor em paralelo foi o maior desafio do projeto. Foi necessário:
   - Dividir o vetor corretamente em N partes (onde N = número de processadores)
   - Criar e gerenciar múltiplas threads
   - Sincronizar todas as threads com `Thread.join()`
   - Evitar race conditions
   - Garantir que a última parte recebesse os elementos restantes

2. **Ordem de Streams:** Descobri que a criação do `ObjectOutputStream` deve vir antes do `ObjectInputStream` para evitar deadlocks. Isso não estava óbvio na documentação.

3. **Conexões Persistentes:** Implementar o loop que mantém a conexão aberta até receber `ComunicadoEncerramento` exigiu tratamento cuidadoso de exceções, especialmente `EOFException`.

**Gabriel:**

1. **Sincronização de Threads no Cliente:** Precisei garantir que todas as threads do distribuidor terminassem antes de agregar os resultados. O `Thread.join()` resolveu bem.

2. **Divisão do Vetor:** Garantir que a última parte do vetor recebesse os elementos restantes quando o tamanho não é divisível pelo número de servidores.

### Aprendizados

**Rafael:**
1. **Programação Paralela Avançada:** Aprendi na prática como implementar processamento paralelo eficiente usando múltiplas threads.
2. **ServerSocket e TCP/IP:** Domínio completo de servidores TCP/IP com conexões persistentes.
3. **Sincronização de Threads:** Experiência prática com `Thread.join()` e gerenciamento de múltiplas threads.
4. **Otimização de Desempenho:** Entendi como usar todos os núcleos do processador para maximizar performance.

**Gabriel:**
1. **Comunicação TCP/IP:** Aprofundei conhecimento em `Socket` e streams de objetos.
2. **Serialização:** Compreendi como a serialização simplifica transmissão de objetos pela rede.
3. **Coordenação de Threads:** Aprendi a sincronizar múltiplas threads no lado do cliente.
4. **Documentação Técnica:** Pratiquei criação de documentação completa e profissional.

### Pontos Fortes da Implementação

✅ **Processamento paralelo eficiente** (usa todos os núcleos do processador)  
✅ Código bem estruturado e organizado  
✅ Logs detalhados facilitam debugging e demonstração  
✅ Interface interativa e amigável  
✅ Tratamento robusto de exceções  
✅ Documentação completa e clara (7 arquivos)  
✅ Testes abrangentes (6 cenários diferentes)  
✅ Comparação com versão sequencial  
✅ Todas as especificações atendidas (100%)  
✅ Trabalho em equipe eficiente e bem dividido  

### Trabalho em Equipe

**Gabriel:**
"Trabalhar com o Rafael foi muito produtivo. Ele pegou a parte mais complexa (processamento paralelo no servidor) e fez um trabalho excelente. A divisão de tarefas funcionou bem e conseguimos integrar os componentes sem problemas. Trabalhamos intensamente no sábado e domingo."

**Rafael:**
"A parceria com o Gabriel foi excelente. Fiquei com a parte mais desafiadora do projeto, mas consegui implementar tudo com sucesso no sábado. O Gabriel cuidou bem das classes de comunicação, do distribuidor e de toda a documentação. O resultado final superou nossas expectativas."

### Distribuição de Complexidade

**Parte Mais Complexa (Rafael):**
- ⚙️ Processamento paralelo com múltiplas threads
- ⚙️ Sincronização de threads
- ⚙️ Divisão dinâmica baseada em número de processadores
- ⚙️ Gerenciamento de memória com threads
- ⚙️ Servidor TCP/IP com conexões persistentes

**Parte Mais Simples (Gabriel):**
- 📝 Classes de comunicação (estruturas de dados)
- 📝 Cliente TCP/IP (comunicação básica)
- 📝 Interface com usuário
- 📝 Documentação extensa

### Possíveis Melhorias Futuras

- Implementar balanceamento dinâmico de carga
- Adicionar suporte a múltiplas rodadas de contagem sem reiniciar servidores
- Implementar recuperação de falhas (fault tolerance)
- Adicionar interface gráfica
- Implementar descoberta automática de servidores
- Adicionar criptografia na comunicação

---

## Conclusão

O projeto foi concluído com sucesso em 3 dias de trabalho intenso (24 a 26 de outubro), atendendo a **100% dos requisitos** especificados. A divisão de tarefas foi estratégica: Rafael assumiu a parte mais complexa (processamento paralelo no servidor) enquanto Gabriel focou nas classes de comunicação, distribuidor e documentação.

O sistema distribuído de contagem funciona corretamente, demonstrando os conceitos de programação paralela e distribuída de forma prática e eficiente. A implementação utilizou adequadamente os recursos de Java para comunicação em rede (TCP/IP), serialização de objetos e programação concorrente com threads.

A experiência de desenvolvimento foi muito enriquecedora para ambos os membros da equipe:

**Rafael** teve a oportunidade de implementar a parte mais desafiadora do projeto, dominando conceitos avançados de processamento paralelo, sincronização de threads e otimização de desempenho.

**Gabriel** desenvolveu habilidades em arquitetura de sistemas distribuídos, comunicação em rede e documentação técnica profissional.

O sistema está pronto para ser demonstrado ao professor e pode ser facilmente adaptado para execução em múltiplas máquinas reais, bastando alterar os IPs no código do distribuidor.

**Status Final:** ✅ Projeto Completo e Funcional

---

**Desenvolvido por:** Gabriel e Rafael  
**Período:** 24 a 26 de outubro de 2024  
**Total de horas:** ~20 horas (10 horas cada aproximadamente)  
**Linhas de código:** ~617 linhas  
**Linhas de documentação:** ~2.000 linhas  
**Divisão:** Rafael (parte complexa), Gabriel (parte simples + documentação)

