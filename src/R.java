import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Programa R - Receptor/Servidor
 * Recebe pedidos de contagem, processa em paralelo e retorna respostas.
 */
public class R {
    private static final int PORTA = 12345;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
    
    /**
     * Thread para processar parte do vetor de forma paralela.
     */
    static class ThreadContagem extends Thread {
        private byte[] numeros;
        private byte procurado;
        private int resultado;
        
        public ThreadContagem(byte[] numeros, byte procurado) {
            this.numeros = numeros;
            this.procurado = procurado;
        }
        
        @Override
        public void run() {
            resultado = 0;
            for (byte numero : numeros) {
                if (numero == procurado) {
                    resultado++;
                }
            }
        }
        
        public int getResultado() {
            return resultado;
        }
    }
    
    /**
     * Realiza a contagem usando múltiplas threads.
     */
    private static int contarParalelo(byte[] numeros, byte procurado) {
        int numProcessadores = Runtime.getRuntime().availableProcessors();
        log("Usando " + numProcessadores + " threads para processamento paralelo");
        
        int tamanhoVetor = numeros.length;
        int tamanhoParte = tamanhoVetor / numProcessadores;
        
        ThreadContagem[] threads = new ThreadContagem[numProcessadores];
        
        // Criar e iniciar threads
        for (int i = 0; i < numProcessadores; i++) {
            int inicio = i * tamanhoParte;
            int fim = (i == numProcessadores - 1) ? tamanhoVetor : (i + 1) * tamanhoParte;
            
            byte[] parte = new byte[fim - inicio];
            System.arraycopy(numeros, inicio, parte, 0, fim - inicio);
            
            threads[i] = new ThreadContagem(parte, procurado);
            threads[i].start();
        }
        
        // Aguardar conclusão e somar resultados
        int contagemTotal = 0;
        try {
            for (ThreadContagem thread : threads) {
                thread.join();
                contagemTotal += thread.getResultado();
            }
        } catch (InterruptedException e) {
            log("ERRO: Thread interrompida - " + e.getMessage());
        }
        
        return contagemTotal;
    }
    
    private static void log(String mensagem) {
        System.out.println("[R " + sdf.format(new Date()) + "] " + mensagem);
    }
    
    public static void main(String[] args) {
        log("Servidor R iniciado na porta " + PORTA);
        log("Processadores disponíveis: " + Runtime.getRuntime().availableProcessors());
        
        try (ServerSocket serverSocket = new ServerSocket(PORTA)) {
            log("Aguardando conexões...");
            
            while (true) {
                try (Socket conexao = serverSocket.accept()) {
                    String ipCliente = conexao.getInetAddress().getHostAddress();
                    log("Conexão aceita de " + ipCliente);
                    
                    ObjectOutputStream transmissor = new ObjectOutputStream(conexao.getOutputStream());
                    transmissor.flush();
                    ObjectInputStream receptor = new ObjectInputStream(conexao.getInputStream());
                    
                    boolean continuar = true;
                    
                    while (continuar) {
                        try {
                            Comunicado comunicado = (Comunicado) receptor.readObject();
                            
                            if (comunicado instanceof Pedido) {
                                Pedido pedido = (Pedido) comunicado;
                                log("Pedido recebido de " + ipCliente + " - Vetor com " + 
                                    pedido.getNumeros().length + " elementos, procurando: " + 
                                    pedido.getProcurado());
                                
                                long inicio = System.currentTimeMillis();
                                int contagem = contarParalelo(pedido.getNumeros(), pedido.getProcurado());
                                long fim = System.currentTimeMillis();
                                
                                log("Contagem concluída: " + contagem + " ocorrências em " + 
                                    (fim - inicio) + "ms");
                                
                                Resposta resposta = new Resposta(contagem);
                                transmissor.writeObject(resposta);
                                transmissor.flush();
                                log("Resposta enviada para " + ipCliente);
                                
                            } else if (comunicado instanceof ComunicadoEncerramento) {
                                log("Comunicado de encerramento recebido de " + ipCliente);
                                continuar = false;
                            }
                            
                        } catch (EOFException e) {
                            log("Conexão encerrada pelo cliente " + ipCliente);
                            continuar = false;
                        } catch (ClassNotFoundException e) {
                            log("ERRO: Classe não encontrada - " + e.getMessage());
                        }
                    }
                    
                    log("Conexão com " + ipCliente + " encerrada. Aguardando novas conexões...");
                    
                } catch (IOException e) {
                    log("ERRO na conexão: " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            log("ERRO FATAL ao criar ServerSocket: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

