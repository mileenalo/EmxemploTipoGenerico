public class Main {

    public static void main(String[] args) {

        // Cadastro de categorias
        CadastroGenerico<Categoria> cadastroCategorias =
                new CadastroGenerico<>("Categorias");

        cadastroCategorias.adicionar(
                new Categoria("Flores"));
        cadastroCategorias.adicionar(
                new Categoria("Presentes"));
        cadastroCategorias.adicionar(
                new Categoria("Cestas"));

        cadastroCategorias.listar();


        // Cadastro de produtos
        CadastroGenerico<Produto> cadastroProdutos =
                new CadastroGenerico<>("Produtos");

        cadastroProdutos.adicionar(
                new Produto("Rosa Vermelha", 19.90));

        cadastroProdutos.adicionar(
                new Produto("Orquídea", 89.90));

        cadastroProdutos.adicionar(
                new Produto("Girassol", 14.50));

        cadastroProdutos.listar();
    }
}