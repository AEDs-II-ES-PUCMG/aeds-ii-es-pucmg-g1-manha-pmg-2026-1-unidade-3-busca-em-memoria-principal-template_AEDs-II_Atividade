public class Cliente {

	private static int ultimoID = 10_000;

    private String nome;
    private int documento;

    /**
     * Construtor do cliente. Cria um novo cliente a partir do nome informado.
     * TODO: utilize obrigatoriamente o método setNome para atribuir o nome ao cliente.
     * TODO: atribua ao cliente um número de documento gerado sequencialmente a partir
     * do contador estático ultimoID (e incremente o contador).
     */
    public Cliente (String nome) {
        setNome(nome);
        this.documento = ultimoID++;
    }

    /**
     * TODO: retorne o nome do cliente.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Atribui ao cliente o nome informado como parâmetro.
     * TODO: esse nome deve conter, pelo menos, duas palavras; caso contrário,
     * lance a exceção adequada (IllegalArgumentException).
     */
    public void setNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("O nome do cliente não pode ser nulo.");
        }
        String[] palavras = nome.trim().split("\\s+");
        if (palavras.length < 2 || palavras[0].isEmpty()) {
            throw new IllegalArgumentException("O nome do cliente deve conter, pelo menos, duas palavras.");
        }
        this.nome = nome;
    }

    public int getDocumento() {
        return this.documento;
    }

    /**
     * TODO: retorne uma representação textual do cliente, incluindo seu nome e documento.
     */
    @Override
    public String toString() {
        return this.nome + " (Documento: " + this.documento + ")";
    }

    /**
     * TODO: retorne um código hash para o cliente, que corresponde a seu documento.
     */
    @Override
    public int hashCode(){
        return this.documento;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cliente outro = (Cliente) obj;
        return this.documento == outro.documento;
    }
}
