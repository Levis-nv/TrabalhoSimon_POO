package servidor.repositorio;

import modelo.entidade.Nutricionista;
import java.util.ArrayList;

public class RepositorioNutricionista {

    private static RepositorioNutricionista instancia;
    private final ArrayList<Nutricionista> bancoDeNutricionista;
    private int id;

    public RepositorioNutricionista() {
        this.bancoDeNutricionista = new ArrayList<>();
    }

    public static RepositorioNutricionista getInstance() {
        if (instancia == null) {
            instancia = new RepositorioNutricionista();
        }
        return instancia;
    }

    public boolean adicionarNuricionista(Nutricionista nutricionista) {
        if(nutricionista != null) {
            nutricionista.setId(this.id);

            bancoDeNutricionista.add(nutricionista);
            this.id++;

            return true;
        }

        return false;
    }

    public boolean alterarNutricionista(Nutricionista nutricionistaAlterada) {
        int posicao = buscarPosicao(nutricionistaAlterada.getId());

        if(posicao != -1) {
            bancoDeNutricionista.set(posicao, nutricionistaAlterada);
            return true;
        }

        return false;
    }

    public boolean excluirNutricionista(int idNutricionista){
        int posicao = buscarPosicao(idNutricionista);

        if (posicao != -1) {
            bancoDeNutricionista.remove(posicao);
        }

        return false;
    }

    public ArrayList<Nutricionista> listarTodos() {
        return new ArrayList<>(bancoDeNutricionista);
    }

    public int buscarPosicao(int idNutricionista) {
        for (Nutricionista n : bancoDeNutricionista) {
            if (n.getId() == idNutricionista) {
                return bancoDeNutricionista.indexOf(n);
            }
        }

        return -1;
    }

    public Nutricionista buscarNutricionista(int idNutricionista) {
        for (Nutricionista n : bancoDeNutricionista) {
            if (n.getId() == idNutricionista) {
                return n;
            }
        }

        return null;
    }

    public boolean verificarNutricionista(Nutricionista nutricionista){
        for (Nutricionista n: bancoDeNutricionista) {
            if(n.getNomeUsuario().equalsIgnoreCase(nutricionista.getNomeUsuario())){
                return true;
            }
        }

        return false;
    }

}
