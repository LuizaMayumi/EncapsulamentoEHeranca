public class Main {
    public static void main(String[] args) {

//        1
        Aluno aluno1 = new Aluno("Luiza Matsuda", "m01");
//        System.out.println("Nome do aluno: " + aluno1.getNome());
//        System.out.println("Matricula: " + aluno1.getMatricula());

//        2
        Produto prod1 = new Produto(49.99, " mouse");
        System.out.println("Preco: " + prod1.getPreco());
        prod1.setPreco(-90);
        System.out.println("Nome do produto:" + prod1.getNome());
        prod1.setPreco(4);
        System.out.println("Preco: " + prod1.getPreco());

    }
}