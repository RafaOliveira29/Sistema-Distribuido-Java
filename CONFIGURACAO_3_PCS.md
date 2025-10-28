# Configuração para 3 PCs - Guia Completo

## 📋 Informações dos Computadores

- **PC 1:** 172.16.12.210 (Servidor R)
- **PC 2:** 172.16.12.179 (Servidor R)
- **PC 3:** 172.16.227.121 (Servidor R)

**Porta:** 12345 (todos os servidores)

---

## 🔧 Configuração do Firewall (IMPORTANTE!)

**Em cada PC (1, 2 e 3), execute como Administrador:**

### Opção 1: Desabilitar Firewall Temporariamente (Mais Fácil)

1. Abra o **Painel de Controle**
2. Vá em **Sistema e Segurança** → **Firewall do Windows Defender**
3. Clique em **Ativar ou desativar o Firewall do Windows Defender**
4. Selecione **Desativar** para redes privadas
5. Clique em **OK**

### Opção 2: Liberar Porta 12345 (Mais Seguro)

1. Abra o **Prompt de Comando como Administrador**
2. Execute:

```cmd
netsh advfirewall firewall add rule name="Java Server Port 12345" dir=in action=allow protocol=TCP localport=12345
```

3. Confirme que a regra foi criada

---

## 📦 Passo 1: Copiar Arquivos para os 3 PCs

### Em TODOS os 3 PCs:

1. Extraia o arquivo `sistema_distribuido_completo.zip`
2. Coloque na pasta: `C:\sistema_distribuido\`
3. Verifique que a pasta `src` existe com todos os arquivos `.java` e `.class`

---

## 🖥️ Passo 2: Iniciar os Servidores R

### No PC 1 (172.16.12.210):

1. Abra o **CMD**
2. Execute:

```cmd
cd C:\sistema_distribuido\src
java R
```

3. Você deve ver:

```
[R 14:30:45.123] Servidor R iniciado na porta 12345
[R 14:30:45.124] Processadores disponíveis: 8
[R 14:30:45.125] Aguardando conexões...
```

4. **DEIXE ESTE TERMINAL ABERTO E RODANDO!**

---

### No PC 2 (172.16.12.179):

1. Abra o **CMD**
2. Execute:

```cmd
cd C:\sistema_distribuido\src
java R
```

3. Você deve ver a mesma mensagem do PC 1
4. **DEIXE ESTE TERMINAL ABERTO E RODANDO!**

---

### No PC 3 (172.16.227.121):

1. Abra o **CMD**
2. Execute:

```cmd
cd C:\sistema_distribuido\src
java R
```

3. Você deve ver a mesma mensagem
4. **DEIXE ESTE TERMINAL ABERTO E RODANDO!**

---

## 🚀 Passo 3: Executar o Distribuidor D

### Em QUALQUER um dos 3 PCs (recomendo PC 3):

1. Abra um **NOVO CMD** (não feche o que está rodando o R!)
2. Execute:

```cmd
cd C:\sistema_distribuido\src
java D
```

3. O programa vai perguntar:

```
Quantos elementos deseja no vetor?
```

4. Digite um número (ex: `1000`)

5. O programa vai perguntar:

```
Deseja exibir o vetor na tela? (s/n):
```

6. Digite `n`

7. O programa vai perguntar:

```
Deseja procurar um número que NÃO existe no vetor (111)? (s/n):
```

8. Digite `n`

9. **OBSERVE OS LOGS!** Você verá as conexões com os 3 servidores!

---

## ✅ Resultado Esperado

Você deve ver algo assim no Distribuidor:

```
[D 14:35:10.123] Gerando vetor com 1.000 elementos...
[D 14:35:10.234] Vetor gerado em 111ms
[D 14:35:10.235] Número escolhido aleatoriamente: 42
[D 14:35:10.236] Dividindo vetor em 3 partes de ~333 elementos

[D 14:35:10.240] Conectando ao servidor 172.16.12.210:12345
[D 14:35:10.241] Conectando ao servidor 172.16.12.179:12345
[D 14:35:10.242] Conectando ao servidor 172.16.227.121:12345

[D 14:35:10.350] Conectado a 172.16.12.210
[D 14:35:10.351] Conectado a 172.16.12.179
[D 14:35:10.352] Conectado a 172.16.227.121

[D 14:35:10.360] Enviando pedido para 172.16.12.210 - 334 elementos
[D 14:35:10.361] Enviando pedido para 172.16.12.179 - 333 elementos
[D 14:35:10.362] Enviando pedido para 172.16.227.121 - 333 elementos

[D 14:35:10.450] Resposta recebida de 172.16.12.210: 2 ocorrências
[D 14:35:10.451] Resposta recebida de 172.16.12.179: 1 ocorrências
[D 14:35:10.452] Resposta recebida de 172.16.227.121: 3 ocorrências

============================================================
RESULTADO FINAL
============================================================
Número procurado: 42
Tamanho do vetor: 1.000 elementos
Servidores utilizados: 3/3
Ocorrências encontradas: 6
Tempo de distribuição: 212ms
Tempo total: 329ms
============================================================
```

---

## 🧪 Testes Recomendados

### Teste 1: Vetor Pequeno (Visualização)
```
Quantos elementos: 100
Exibir vetor: s
Número inexistente: n
```

### Teste 2: Vetor Médio
```
Quantos elementos: 10000000
Exibir vetor: n
Número inexistente: n
```

### Teste 3: Vetor Grande
```
Quantos elementos: 100000000
Exibir vetor: n
Número inexistente: n
```

---

## ⚠️ Problemas Comuns e Soluções

### Problema 1: "Connection refused"

**Causa:** Firewall bloqueando ou servidor R não está rodando

**Solução:**
1. Verifique se o servidor R está rodando no PC
2. Verifique o firewall
3. Teste ping entre os PCs:
   ```cmd
   ping 172.16.12.210
   ping 172.16.12.179
   ping 172.16.227.121
   ```

---

### Problema 2: "No route to host"

**Causa:** PCs não estão na mesma rede

**Solução:**
1. Verifique se todos os PCs estão conectados na mesma rede
2. Verifique os IPs novamente com `ipconfig`

---

### Problema 3: Servidor R não inicia

**Causa:** Porta 12345 já está em uso

**Solução:**
1. Feche outros programas que possam estar usando a porta
2. Ou mude a porta no código (não recomendado)

---

### Problema 4: Java não encontrado

**Causa:** Java não está instalado ou não está no PATH

**Solução:**
1. Instale o JDK ou JRE
2. Ou execute com caminho completo:
   ```cmd
   "C:\Program Files\Java\jdk-25\bin\java.exe" R
   ```

---

## 🎯 Checklist de Verificação

Antes de executar, verifique:

- [ ] Java instalado nos 3 PCs
- [ ] Firewall configurado nos 3 PCs
- [ ] Arquivos copiados para os 3 PCs
- [ ] IPs corretos no código D.java
- [ ] D.java recompilado após mudança de IPs
- [ ] Todos os PCs na mesma rede
- [ ] Servidores R rodando nos 3 PCs
- [ ] Portas não bloqueadas

---

## 📊 Monitoramento

### No PC 1 (Servidor):
Observe os logs do servidor R:
```
[R 14:35:10.450] Pedido recebido de 172.16.227.121
[R 14:35:10.451] Vetor com 334 elementos, procurando: 42
[R 14:35:10.452] Usando 8 threads para processamento paralelo
[R 14:35:10.460] Contagem concluída: 2 ocorrências em 8ms
[R 14:35:10.461] Resposta enviada para 172.16.227.121
```

### No PC 2 (Servidor):
Mesmos logs, mas com contagem diferente

### No PC 3 (Servidor):
Mesmos logs, mas com contagem diferente

---

## 🎓 Para a Demonstração ao Professor

1. **Mostre os 3 PCs** com os servidores R rodando
2. **Execute o Distribuidor D** em um dos PCs
3. **Mostre os logs** em todos os 3 PCs simultaneamente
4. **Explique** como o vetor foi dividido em 3 partes
5. **Mostre** a agregação dos resultados

---

## 💡 Dicas Finais

- Use vetores pequenos (100-1000) para demonstração rápida
- Deixe os terminais dos servidores visíveis para o professor ver os logs
- Se der erro, não entre em pânico! Verifique o firewall primeiro
- Tenha um backup: se não funcionar em rede, use localhost (127.0.0.1)

---

**Boa sorte na demonstração! 🚀**

