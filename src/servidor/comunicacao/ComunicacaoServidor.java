package servidor.comunicacao;

import modelo.comunicacao.Mensagem;
import modelo.entidade.Aluno;
import modelo.entidade.Classificacao;
import modelo.entidade.Escola;
import modelo.entidade.Nutricionista;
import servidor.fachada.FachadaServidor;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ComunicacaoServidor {

    private ServerSocket serverSocket;
    private FachadaServidor fachada;

    public ComunicacaoServidor(int porta) throws IOException {
        this.serverSocket = new ServerSocket(porta);
        this.fachada = FachadaServidor.getInstancia();
    }

    public void iniciar() {
        System.out.println("Servidor escutando na porta " + serverSocket.getLocalPort());

        while (true) {
            try {
                Socket clienteSocket = serverSocket.accept();

                ObjectOutputStream out = new ObjectOutputStream(clienteSocket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(clienteSocket.getInputStream());

                Mensagem mensagemRecebida = (Mensagem) in.readObject();
                Mensagem mensagemResposta = processarMensagem(mensagemRecebida);

                out.writeObject(mensagemResposta);
                out.flush();

                clienteSocket.close();
            } catch (Exception e) {
                System.out.println("Erro na conexao: " + e.getMessage());
            }
        }
    }

    private Mensagem processarMensagem(Mensagem msg) {

        return switch (msg.getEntidade()) {
            case ALUNO -> tratarAluno(msg);
            case ESCOLA -> tratarEscola(msg);
            case NUTRICIONISTA -> tratarNutricionista(msg);
            default -> new Mensagem(msg.getEntidade(), msg.getOperacao(), "Opção não encontrada");
        };
    }

    private Mensagem tratarAluno(Mensagem msg) {
        ArrayList<Aluno> lista;
        boolean saida;

        switch (msg.getOperacao()) {

            case CADASTRAR -> {
                saida = fachada.cadastrarAluno((Aluno) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case ALTERAR -> {
                saida = fachada.alterarAluno((Aluno) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case EXCLUIR -> {
                saida = fachada.excluirAluno((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case LISTAR -> {
                lista = fachada.listarAluno();
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case LISTAR_CATEGORIA -> {
                lista = fachada.listarAlunoCategoria((Classificacao) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case LISTAR_ESCOLA -> {
                lista = fachada.listarAlunoEscola((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case LISTAR_RISCO -> {
                lista = fachada.listarAlunoRisco();
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case BUSCAR -> {
                Aluno aluno = fachada.buscarAluno((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), aluno);
            }

            default -> {
                return new Mensagem(msg.getEntidade(), msg.getOperacao());
            }
        }
    }

    private Mensagem tratarEscola(Mensagem msg) {
        ArrayList<Escola> lista;

        switch (msg.getOperacao()) {
            case CADASTRAR -> {
                boolean saida = fachada.cadastrarEscola((Escola) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case ALTERAR -> {
                boolean saida = fachada.alterarEscola((Escola) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case EXCLUIR -> {
                boolean saida = fachada.excluirEscola((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case LISTAR -> {
                lista = fachada.listarEscola();
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case BUSCAR -> {
                Escola escola = fachada.buscarEscola((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), escola);
            }

            default -> {
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), "Operacao invalida");
            }
        }
    }

    private Mensagem tratarNutricionista(Mensagem msg) {
        ArrayList<Nutricionista> lista;

        switch (msg.getOperacao()) {
            case CADASTRAR -> {
                boolean saida = fachada.cadastrarNutricionista((Nutricionista) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case ALTERAR -> {
                boolean saida = fachada.alterarNutricionista((Nutricionista) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case EXCLUIR -> {
                boolean saida = fachada.excluirNutricionista((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), saida);
            }

            case LISTAR -> {
                lista = fachada.listarNutricionista();
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), lista);
            }

            case BUSCAR -> {
                Nutricionista nutricionista = fachada.buscarNutricionista((int) msg.getDados());
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), nutricionista);
            }

            default -> {
                return new Mensagem(msg.getEntidade(), msg.getOperacao(), "Operacao invalida");
            }
        }

    }
}