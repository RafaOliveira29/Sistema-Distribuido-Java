/**
 * Classe que representa um pedido de contagem enviado pelo Distribuidor.
 * Contém um vetor de números e o número a ser procurado.
 */
public class Pedido extends Comunicado {
    private static final long serialVersionUID = 1L;
    
    private byte[] numeros;
    private byte procurado;
    
    /**
     * Construtor do Pedido.
     * @param numeros Vetor de números onde realizar a busca
     * @param procurado Número a ser contado no vetor
     */
    public Pedido(byte[] numeros, byte procurado) {
        this.numeros = numeros;
        this.procurado = procurado;
    }
    
    /**
     * Realiza a contagem do número procurado no vetor.
     * @return Quantidade de ocorrências do número procurado
     */
    public int contar() {
        int contagem = 0;
        for (byte numero : numeros) {
            if (numero == procurado) {
                contagem++;
            }
        }
        return contagem;
    }
    
    public byte[] getNumeros() {
        return numeros;
    }
    
    public byte getProcurado() {
        return procurado;
    }
}

