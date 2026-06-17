import java.util.ArrayList;
import java.util.List;

public class CadastroGenerico<T> {

    private String nomeCadastro;
    private List<T> itens;

    public CadastroGenerico(String nomeCadastro) {
        this.nomeCadastro = nomeCadastro;
        this.itens = new ArrayList<>();
    }

    public String getNomeCadastro() {
        return nomeCadastro;
    }

    public void setNomeCadastro(String nomeCadastro) {
        this.nomeCadastro = nomeCadastro;
    }

    public List<T> getItens() {
        return itens;
    }

    public void setItens(List<T> itens) {
        this.itens = itens;
    }

    // Adicionar item
    public void adicionar(T item) {
        itens.add(item);
    }

    // Listar itens
    public void listar() {
        System.out.println("\n=== " + nomeCadastro + " ===");
        for (T item : itens) {
            System.out.println(item);
        }
    }
}