public class Produto {
    private double preco;
    private String nome;

    public Produto (double preco, String nome) {
        this.preco = preco;
        this.nome = nome;
    }

    public void setPreco(double preco){
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Valor informado e invalido");
        }
    }

    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }
}
