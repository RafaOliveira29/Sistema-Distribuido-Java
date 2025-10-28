/**
 * Classe que representa a resposta do Receptor ao Distribuidor.
 * Contém o resultado da contagem realizada.
 */
public class Resposta extends Comunicado {
    private static final long serialVersionUID = 1L;
    
    private int contagem;
    
    /**
     * Construtor da Resposta.
     * @param contagem Resultado da contagem
     */
    public Resposta(int contagem) {
        this.contagem = contagem;
    }
    
    /**
     * Retorna o valor da contagem.
     * @return Quantidade de ocorrências encontradas
     */
    public int getContagem() {
        return contagem;
    }
}

