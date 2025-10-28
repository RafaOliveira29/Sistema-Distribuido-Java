import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Programa D - Distribuidor/Cliente
 * Gera vetor de números, divide em partes e distribui para servidores R.
 */
public class D {
    private static final int PORTA = 12345;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
    
    // IPs dos servidores R (hard coded conforme especificação)
    private static final String[] IPS_SERVIDORES = {
        "172.16.12.179",   // PC 1 - Servidor R
        "172.16.13.135",   // PC 2 - Servidor R
        "172.16.13.133"   // PC 3 - Servidor R
    };
    
    /**
     * Thread para comunicação com um servidor R.
     */
    static class ThreadServidor extends Thread {
        private String ip;
        private byte[] parte;
        private byte procurado;
        private int resultado;
        private boolean sucesso;
        
        public ThreadServidor(String ip, byte[] parte, byte procurado) {
            this.ip = ip;
            this.parte = parte;
            this.procurado = procurado;
            this.resultado = 0;
            this.sucesso = false;
        }
        
        @Override
        public void run() {
            try {
                log("Conectando ao servidor " + ip + ":" + PORTA);
                Socket conexao = new Socket(ip, PORTA);
                log("Conectado a " + ip);
                
                ObjectOutputStream transmissor = new ObjectOutputStream(conexao.getOutputStream());
                transmissor.flush();
                ObjectInputStream receptor = new ObjectInputStream(conexao.getInputStream());
                
                // Enviar pedido
                Pedido pedido = new Pedido(parte, procurado);
                log("Enviando pedido para " + ip + " - " + parte.length + " elementos");
                transmissor.writeObject(pedido);
                transmissor.flush();
                
                // Receber resposta
                Resposta resposta = (Resposta) receptor.readObject();
                resultado = resposta.getContagem();
                sucesso = true;
                log("Resposta recebida de " + ip + ": " + resultado + " ocorrências");
                
                // Enviar comunicado de encerramento
                ComunicadoEncerramento encerramento = new ComunicadoEncerramento();
                transmissor.writeObject(encerramento);
                transmissor.flush();
                log("Comunicado de encerramento enviado para " + ip);
                
                // Fechar conexão
                receptor.close();
                transmissor.close();
                conexao.close();
                log("Conexão com " + ip + " encerrada");
                
            } catch (IOException e) {
                log("ERRO ao conectar com " + ip + ": " + e.getMessage());
            } catch (ClassNotFoundException e) {
                log("ERRO: Classe não encontrada - " + e.getMessage());
            }
        }
        
        public int getResultado() {
            return resultado;
        }
        
        public boolean isSucesso() {
            return sucesso;
        }
    }
    
    private static void log(String mensagem) {
        System.out.println("[D " + sdf.format(new Date()) + "] " + mensagem);
    }
    
    /**
     * Gera um vetor de bytes aleatórios entre -100 e 100.
     */
    private static byte[] gerarVetor(int tamanho) {
        byte[] vetor = new byte[tamanho];
        Random random = new Random();
        
        for (int i = 0; i < tamanho; i++) {
            // Gera número entre -100 e 100
            vetor[i] = (byte) (random.nextInt(201) - 100);
        }
        
        return vetor;
    }
    
    /**
     * Escolhe aleatoriamente um número do vetor.
     */
    private static byte escolherNumeroAleatorio(byte[] vetor) {
        Random random = new Random();
        int posicao = random.nextInt(vetor.length);
        return vetor[posicao];
    }
    
    /**
     * Exibe o vetor na tela.
     */
    private static void exibirVetor(byte[] vetor) {
        System.out.println("\n=== VETOR GERADO ===");
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("%4d", vetor[i]);
            if ((i + 1) % 20 == 0) {
                System.out.println();
            }
        }
        System.out.println("\n===================\n");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        log("Distribuidor D iniciado");
        log("Servidores configurados: " + IPS_SERVIDORES.length);
        
        try {
            // Solicitar tamanho do vetor
            System.out.print("\nQuantos elementos deseja no vetor? ");
            int tamanho = scanner.nextInt();
            
            if (tamanho <= 0) {
                System.out.println("Tamanho inválido!");
                return;
            }
            
            // Gerar vetor
            log("Gerando vetor com " + String.format("%,d", tamanho) + " elementos...");
            long inicioGeracao = System.currentTimeMillis();
            byte[] vetor = gerarVetor(tamanho);
            long fimGeracao = System.currentTimeMillis();
            log("Vetor gerado em " + (fimGeracao - inicioGeracao) + "ms");
            
            // Perguntar se deseja exibir o vetor
            System.out.print("\nDeseja exibir o vetor na tela? (s/n): ");
            String resposta = scanner.next();
            if (resposta.equalsIgnoreCase("s")) {
                exibirVetor(vetor);
            }
            
            // Escolher número a procurar
            byte procurado;
            System.out.print("\nDeseja procurar um número que NÃO existe no vetor (111)? (s/n): ");
            resposta = scanner.next();
            if (resposta.equalsIgnoreCase("s")) {
                procurado = 111;
                log("Procurando número inexistente: " + procurado);
            } else {
                procurado = escolherNumeroAleatorio(vetor);
                log("Número escolhido aleatoriamente: " + procurado);
            }
            
            // Dividir vetor em partes
            int numServidores = IPS_SERVIDORES.length;
            int tamanhoParte = tamanho / numServidores;
            
            log("Dividindo vetor em " + numServidores + " partes de ~" + 
                String.format("%,d", tamanhoParte) + " elementos");
            
            byte[][] partes = new byte[numServidores][];
            for (int i = 0; i < numServidores; i++) {
                int inicio = i * tamanhoParte;
                int fim = (i == numServidores - 1) ? tamanho : (i + 1) * tamanhoParte;
                
                partes[i] = new byte[fim - inicio];
                System.arraycopy(vetor, inicio, partes[i], 0, fim - inicio);
                log("Parte " + (i + 1) + ": " + String.format("%,d", partes[i].length) + " elementos");
            }
            
            // Criar e iniciar threads
            log("\nIniciando distribuição para servidores...");
            long inicioDistribuicao = System.currentTimeMillis();
            
            ThreadServidor[] threads = new ThreadServidor[numServidores];
            for (int i = 0; i < numServidores; i++) {
                threads[i] = new ThreadServidor(IPS_SERVIDORES[i], partes[i], procurado);
                threads[i].start();
            }
            
            // Aguardar conclusão de todas as threads
            int contagemTotal = 0;
            int sucessos = 0;
            
            for (ThreadServidor thread : threads) {
                thread.join();
                if (thread.isSucesso()) {
                    contagemTotal += thread.getResultado();
                    sucessos++;
                }
            }
            
            long fimDistribuicao = System.currentTimeMillis();
            
            // Exibir resultado final
            System.out.println("\n" + "=".repeat(60));
            System.out.println("RESULTADO FINAL");
            System.out.println("=".repeat(60));
            System.out.println("Número procurado: " + procurado);
            System.out.println("Tamanho do vetor: " + String.format("%,d", tamanho) + " elementos");
            System.out.println("Servidores utilizados: " + sucessos + "/" + numServidores);
            System.out.println("Ocorrências encontradas: " + contagemTotal);
            System.out.println("Tempo de distribuição: " + (fimDistribuicao - inicioDistribuicao) + "ms");
            System.out.println("Tempo total: " + (fimDistribuicao - inicioGeracao) + "ms");
            System.out.println("=".repeat(60) + "\n");
            
            log("Processamento concluído com sucesso!");
            
        } catch (Exception e) {
            log("ERRO: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

