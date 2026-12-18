package cliente.fachada;

import modelo.contrato.Fachada;
import modelo.entidade.*;
import cliente.comunicacao.ComunicacaoCliente;

import java.io.IOException;
import java.util.ArrayList;

public class FachadaCliente implements Fachada {

    private ComunicacaoCliente comunicacao;
    private static FachadaCliente instancia;

    private FachadaCliente(ComunicacaoCliente comunicacao) {
        this.comunicacao = comunicacao;
    }

    public static FachadaCliente getInstance(ComunicacaoCliente comunicacao) {
        if (instancia == null) {
            instancia = new FachadaCliente(comunicacao);
        }

        return instancia;
    }

    @Override
    public boolean cadastrarAluno(Aluno aluno) throws IOException, ClassNotFoundException {
        return comunicacao.cadastrarAluno(aluno);
    }

    @Override
    public boolean alterarAluno(Aluno aluno) throws IOException, ClassNotFoundException {
        return comunicacao.alterarAluno(aluno);
    }

    @Override
    public boolean excluirAluno(int idAluno) throws IOException, ClassNotFoundException {
        return comunicacao.excluirAluno(idAluno);
    }

    @Override
    public ArrayList<Aluno> listarAluno() throws IOException, ClassNotFoundException {
        return comunicacao.listarAluno();
    }

    @Override
    public ArrayList<Aluno> listarAlunoCategoria(Classificacao categoria) throws IOException, ClassNotFoundException {
        return comunicacao.listarAlunoCategoria(categoria);
    }

    @Override
    public ArrayList<Aluno> listarAlunoEscola(int idEscola) throws IOException, ClassNotFoundException {
        return comunicacao.listarAlunoEscola(idEscola);
    }

    @Override
    public ArrayList<Aluno> listarAlunoRisco() throws IOException, ClassNotFoundException {
        return comunicacao.listarAlunoRisco();
    }

    @Override
    public Aluno buscarAluno(int idAluno) throws IOException, ClassNotFoundException {
        return comunicacao.buscarAluno(idAluno);
    }

    // ESCOLA

    @Override
    public boolean cadastrarEscola(Escola escola) throws IOException, ClassNotFoundException {
        return comunicacao.cadastrarEscola(escola);
    }

    @Override
    public boolean alterarEscola(Escola escola) throws IOException, ClassNotFoundException {
        return comunicacao.alterarEscola(escola);
    }

    @Override
    public boolean excluirEscola(int idEscola) throws IOException, ClassNotFoundException {
        return comunicacao.excluirEscola(idEscola);
    }

    @Override
    public ArrayList<Escola> listarEscola()  throws IOException, ClassNotFoundException {
        return comunicacao.listarEscola();
    }

    @Override
    public Escola buscarEscola(int idEscola) throws IOException, ClassNotFoundException {
        return comunicacao.buscarEscola(idEscola);
    }

    // NUTRICIONISTA

    @Override
    public boolean cadastrarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException {
        return comunicacao.cadastrarNutricionista(nutricionista);
    }

    @Override
    public boolean alterarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException {
        return comunicacao.alterarNutricionista(nutricionista);
    }

    @Override
    public boolean excluirNutricionista(int idNutricionista) throws IOException, ClassNotFoundException {
        return comunicacao.excluirNutricionista(idNutricionista);
    }

    @Override
    public ArrayList<Nutricionista> listarNutricionista() throws IOException, ClassNotFoundException {
        return comunicacao.listarNutricionista();
    }

    @Override
    public Nutricionista buscarNutricionista(int idNutricionsita) throws IOException, ClassNotFoundException {
        return comunicacao.buscarNutricionista(idNutricionsita);
    }
}
