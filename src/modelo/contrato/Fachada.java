package modelo.contrato;

import modelo.entidade.*;

import java.io.IOException;
import java.util.ArrayList;

public interface Fachada {

    // ALUNO

    public boolean cadastrarAluno(Aluno aluno) throws IOException, ClassNotFoundException;

    public boolean alterarAluno(Aluno aluno) throws IOException, ClassNotFoundException;

    public boolean excluirAluno(int idAluno) throws IOException, ClassNotFoundException;

    public ArrayList<Aluno> listarAluno() throws IOException, ClassNotFoundException;

    public ArrayList<Aluno> listarAlunoCategoria(Classificacao categoria) throws IOException, ClassNotFoundException;

    public ArrayList<Aluno> listarAlunoEscola(int idEscola) throws IOException, ClassNotFoundException;

    public ArrayList<Aluno> listarAlunoRisco() throws IOException, ClassNotFoundException;

    public Aluno buscarAluno(int idAluno) throws IOException, ClassNotFoundException;

    // ESCOLA

    public boolean cadastrarEscola(Escola escola) throws IOException, ClassNotFoundException;

    public boolean alterarEscola(Escola escola) throws IOException, ClassNotFoundException;

    public boolean excluirEscola(int idEscola) throws IOException, ClassNotFoundException;

    public ArrayList<Escola> listarEscola()  throws IOException, ClassNotFoundException;

    public Escola buscarEscola(int idEscola) throws IOException, ClassNotFoundException;

    // NUTRICIONISTA

    public boolean cadastrarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException;

    public boolean alterarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException;

    public boolean excluirNutricionista(int idNutricionista) throws IOException, ClassNotFoundException;

    public ArrayList<Nutricionista> listarNutricionista() throws IOException, ClassNotFoundException;

    public Nutricionista buscarNutricionista(int idNutricionsita) throws IOException, ClassNotFoundException;

}