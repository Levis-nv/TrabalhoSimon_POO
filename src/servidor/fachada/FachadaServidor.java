package servidor.fachada;

import modelo.entidade.Aluno;
import modelo.entidade.Escola;
import modelo.entidade.Classificacao;
import modelo.entidade.Nutricionista;
import servidor.negocio.ControleNutricionista;

import servidor.negocio.ControleAluno;
import servidor.negocio.ControleEscola;

import java.util.ArrayList;

public class FachadaServidor {
    private ControleAluno controleAluno;
    private ControleEscola controleEscola;
    private static FachadaServidor instancia;
    private ControleNutricionista controleNutricionista;

    private FachadaServidor() {
        this.controleAluno = ControleAluno.getInstance();
        this.controleEscola = ControleEscola.getInstance();
        this.controleNutricionista = ControleNutricionista.getInstance();
    }

    public static FachadaServidor getInstancia() {
        if (instancia == null) {
            instancia = new FachadaServidor();
        }
        return instancia;
    }

    // ALUNO

    public boolean cadastrarAluno(Aluno aluno) {
        return controleAluno.cadastrarAluno(aluno);
    }

    public boolean alterarAluno(Aluno aluno){
        return controleAluno.alterarAluno(aluno);
    }

    public boolean removerAluno(int idAluno) {
        return controleAluno.excluirAluno(idAluno);
    }

    public ArrayList<Aluno> listarAlunos() {
        return controleAluno.listarAlunos();
    }

    public ArrayList<Aluno> listarPorEscola(int idEscola) {
        return controleAluno.listarPorEscola(idEscola);
    }

    public ArrayList<Aluno> listarPorCategoria(Classificacao categoria){
        return controleAluno.listarPorCategoria(categoria);
    }

    public ArrayList<Aluno> listarFaixaDeRisco(){
        return controleAluno.listarFaixaDeRisco();
    }

    public Aluno buscarAluno(int idAluno) {
        return controleAluno.buscarAluno(idAluno);
    }

    // ESCOLA

    public boolean cadastrarEscola(Escola escola){
        return controleEscola.cadastrarEscola(escola);
    }

    public boolean alterarEscola(Escola escola) {
        return controleEscola.alterarEscola(escola);
    }

    public boolean removerEscola(int idEscola){
        return controleEscola.excluirEscola(idEscola);
    }

    public ArrayList<Escola> listarEscola() {
        return controleEscola.listarEscolas();
    }

    public Escola buscarEscola(int idEscola) {
        return controleEscola.buscarEscola(idEscola);
    }

    // NUTRICIONISTA
    public boolean cadastrarNutricionista(Nutricionista nutricionista) {
        return controleNutricionista.cadastrarNutricionista(nutricionista);
    }

    public boolean alterarNutricionista(Nutricionista nutricionista) {
        return controleNutricionista.alterarNutricionista(nutricionista);
    }

    public boolean removerNutricionista(int idNutri) {
        return controleNutricionista.excluirNutricionista(idNutri);
    }

    public Nutricionista buscarNutricionista(int idNutricionista) {
        return controleNutricionista.buscarNutricionista(idNutricionista);
    }

    public ArrayList<Nutricionista> listarNutricionista() {
        return controleNutricionista.listarNutricionista();
    }
}