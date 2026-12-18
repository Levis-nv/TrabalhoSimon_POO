package cliente.comunicacao;

import modelo.comunicacao.Entidade;
import modelo.comunicacao.Mensagem;
import modelo.comunicacao.Operacao;
import modelo.entidade.*;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class ComunicacaoCliente {

    final private Socket socket;
    final private ObjectOutputStream output;
    final private ObjectInputStream input;
    private static ComunicacaoCliente instancia;

    public ComunicacaoCliente(String ip, int porta) throws IOException {
        this.socket = new Socket(ip, porta);

        this.output = new ObjectOutputStream(socket.getOutputStream());
        this.input = new ObjectInputStream(socket.getInputStream());
    }

    public static ComunicacaoCliente getInstance(String ip, int porta) throws IOException {
        if (instancia == null) {
            instancia = new ComunicacaoCliente(ip, porta);
        }

        return instancia;
    }

    // ALUNO

    public boolean cadastrarAluno(Aluno aluno) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.CADASTRAR, aluno);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean alterarAluno(Aluno aluno) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.ALTERAR, aluno);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean excluirAluno(int idAluno) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.EXCLUIR, idAluno);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public ArrayList<Aluno> listarAluno() throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.LISTAR);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Aluno>) resposta.getDados();
    }

    public ArrayList<Aluno> listarAlunoCategoria(Classificacao categoria) throws IOException, ClassNotFoundException {

        if (categoria == null) {
            return null;
        }

        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.LISTAR_CATEGORIA, categoria);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Aluno>) resposta.getDados();
    }

    public ArrayList<Aluno> listarAlunoEscola(int idEscola) throws IOException, ClassNotFoundException {
        if (idEscola < 0) {
            return null;
        }

        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.LISTAR_ESCOLA, idEscola);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Aluno>) resposta.getDados();
    }

    public ArrayList<Aluno> listarAlunoRisco() throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.LISTAR_RISCO);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Aluno>) resposta.getDados();
    }

    public Aluno buscarAluno(int idAluno) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ALUNO, Operacao.BUSCAR, idAluno);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (Aluno) resposta.getDados();
    }

    // ESCOLA

    public boolean cadastrarEscola(Escola escola) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ESCOLA, Operacao.CADASTRAR, escola);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean alterarEscola(Escola escola) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ESCOLA, Operacao.ALTERAR, escola);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean excluirEscola(int idEscola) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ESCOLA, Operacao.EXCLUIR, idEscola);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public ArrayList<Escola> listarEscola() throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ESCOLA, Operacao.LISTAR);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Escola>) resposta.getDados();
    }

    public Escola buscarEscola(int idEscola) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.ESCOLA, Operacao.BUSCAR, idEscola);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (Escola) resposta.getDados();
    }

    //NUTRICIONISTA

    public boolean cadastrarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.NUTRICIONISTA, Operacao.CADASTRAR, nutricionista);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean alterarNutricionista(Nutricionista nutricionista) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.NUTRICIONISTA, Operacao.ALTERAR, nutricionista);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public boolean excluirNutricionista(int idNutricionista) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.NUTRICIONISTA, Operacao.ALTERAR, idNutricionista);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (boolean) resposta.getDados();
    }

    public ArrayList<Nutricionista> listarNutricionista() throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.NUTRICIONISTA, Operacao.LISTAR);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (ArrayList<Nutricionista>) resposta.getDados();
    }

    public Nutricionista buscarNutricionista(int idNutricionista) throws IOException, ClassNotFoundException {
        Mensagem mensagem = new Mensagem(Entidade.NUTRICIONISTA, Operacao.LISTAR, idNutricionista);

        output.writeObject(mensagem);
        output.flush();

        Mensagem resposta = (Mensagem) input.readObject();
        return (Nutricionista) resposta.getDados();
    }

}
