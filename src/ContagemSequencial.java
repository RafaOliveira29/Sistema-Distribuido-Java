import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Programa de contagem sequencial (sem paralelismo ou distribuição).
 * Usado para comparação de desempenho com o sistema distribuído.
 */
public class ContagemSequencial {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSS");
    
    private static void log(String mensagem) {
        System.out.println("[SEQ " + sdf.format(new Date()) + "] " + mensagem);
    }
    
    /**
     * Gera um vetor de bytes aleatórios entre -100 e 100.
     */
    private static byte[] gerarVetor(int tamanho) {
        byte[] vetor = new byte[tamanho];
        Random random = new Random();
        
        for (int i = 0; i < tamanho; i++) {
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
     * Realiza a contagem de forma sequencial.
     */
    private static int contarSequencial(byte[] vetor, byte procurado) {
        int contagem = 0;
        for (byte numero : vetor) {
            if (numero == procurado) {
                contagem++;
            }
        }
        return contagem;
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
        
        log("Programa de Contagem Sequencial iniciado");
        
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
            
            // Realizar contagem sequencial
            log("Iniciando contagem sequencial...");
            long inicioContagem = System.currentTimeMillis();
            int contagem = contarSequencial(vetor, procurado);
            long fimContagem = System.currentTimeMillis();
            
            // Exibir resultado final
            System.out.println("\n" + "=".repeat(60));
            System.out.println("RESULTADO FINAL - CONTAGEM SEQUENCIAL");
            System.out.println("=".repeat(60));
            System.out.println("Número procurado: " + procurado);
            System.out.println("Tamanho do vetor: " + String.format("%,d", tamanho) + " elementos");
            System.out.println("Ocorrências encontradas: " + contagem);
            System.out.println("Tempo de contagem: " + (fimContagem - inicioContagem) + "ms");
            System.out.println("Tempo total: " + (fimContagem - inicioGeracao) + "ms");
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

