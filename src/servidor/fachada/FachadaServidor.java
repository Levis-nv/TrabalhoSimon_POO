package servidor.fachada;

import modelo.contrato.Fachada;
import modelo.entidade.Aluno;
import modelo.entidade.Escola;
import modelo.entidade.Classificacao;
import modelo.entidade.Nutricionista;
import servidor.negocio.ControleNutricionista;

import servidor.negocio.ControleAluno;
import servidor.negocio.ControleEscola;

import java.util.ArrayList;

public class FachadaServidor implements Fachada {
    private final ControleAluno controleAluno;
    private final ControleEscola controleEscola;
    private static FachadaServidor instancia;
    private final ControleNutricionista controleNutricionista;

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

    @Override
    public boolean cadastrarAluno(Aluno aluno) {
        return controleAluno.cadastrarAluno(aluno);
    }

    @Override
    public boolean alterarAluno(Aluno aluno){
        return controleAluno.alterarAluno(aluno);
    }

    @Override
    public boolean excluirAluno(int idAluno) {
        return controleAluno.excluirAluno(idAluno);
    }

    @Override
    public ArrayList<Aluno> listarAluno() {
        return controleAluno.listarAlunos();
    }

    @Override
    public ArrayList<Aluno> listarAlunoEscola(int idEscola) {
        return controleAluno.listarAlunoEscola(idEscola);
    }

    @Override
    public ArrayList<Aluno> listarAlunoCategoria(Classificacao categoria){
        return controleAluno.listarAlunoCategoria(categoria);
    }

    @Override
    public ArrayList<Aluno> listarAlunoRisco(){
        return controleAluno.listarAlunoRisco();
    }

    @Override
    public Aluno buscarAluno(int idAluno) {
        return controleAluno.buscarAluno(idAluno);
    }

    // ESCOLA

    @Override
    public boolean cadastrarEscola(Escola escola){
        return controleEscola.cadastrarEscola(escola);
    }

    @Override
    public boolean alterarEscola(Escola escola) {
        return controleEscola.alterarEscola(escola);
    }

    @Override
    public boolean excluirEscola(int idEscola){
        return controleEscola.excluirEscola(idEscola);
    }

    @Override
    public ArrayList<Escola> listarEscola() {
        return controleEscola.listarEscolas();
    }

    @Override
    public Escola buscarEscola(int idEscola) {
        return controleEscola.buscarEscola(idEscola);
    }

    // NUTRICIONISTA

    @Override
    public boolean cadastrarNutricionista(Nutricionista nutricionista) {
        return controleNutricionista.cadastrarNutricionista(nutricionista);
    }

    @Override
    public boolean alterarNutricionista(Nutricionista nutricionista) {
        return controleNutricionista.alterarNutricionista(nutricionista);
    }

    @Override
    public boolean excluirNutricionista(int idNutri) {
        return controleNutricionista.excluirNutricionista(idNutri);
    }

    @Override
    public Nutricionista buscarNutricionista(int idNutricionista) {
        return controleNutricionista.buscarNutricionista(idNutricionista);
    }

    @Override
    public ArrayList<Nutricionista> listarNutricionista() {
        return controleNutricionista.listarNutricionista();
    }
}