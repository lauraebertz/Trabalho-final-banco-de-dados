package view;

import controller.CientistaController;
import controller.ContribuicaoController;
import dados.ConsultaDAO;
import exception.BancoException;
import java.sql.SQLException;
import model.*;
import util.In;

public class Main {

    private static final CientistaController cientistaController =
        new CientistaController();

private static final ContribuicaoController contribuicaoController =
        new ContribuicaoController();

private static final ConsultaDAO consultaDAO =
        new ConsultaDAO();
7

    public static void main(String[] args) {

        int opcao;

        do {

            menu();
            opcao = In.lerInt();

            try {

                switch (opcao) {

                    case 1:
                        cadastrarCientista();
                        break;

                    case 2:
                        listarCientistas();
                        break;

                    case 3:
                        atualizarCientista();
                        break;

                    case 4:
                        excluirCientista();
                        break;

                    case 5:
                        cadastrarContribuicao();
                        break;

                    case 6:
                        listarContribuicoes();
                        break;

                    case 7:
                        atualizarContribuicao();
                        break;

                    case 8:
                        excluirContribuicao();
                        break;

                    case 9:
                        listarAreas();
                        break;

                    case 10:
                        listarTipos();
                        break;

                    case 11:
                        listarSugestoes();
                        break;

                    case 0:
                        System.out.println("Sistema encerrado!");
                        break;

                    default:
                        System.out.println("Opcao invalida!");

                }

            } catch (BancoException e) {

                System.out.println("Erro: " + e.getMessage());

            } catch (SQLException e) {

                System.out.println("Erro no banco de dados: "
                        + e.getMessage());
            }

        } while (opcao != 0);
    }

    public static void menu() {

        System.out.println();
        System.out.println("       MULHERES NAS CIENCIAS EXATAS");

        System.out.println("\nCIENTISTAS");
        System.out.println("1 - Cadastrar cientista");
        System.out.println("2 - Listar cientistas");
        System.out.println("3 - Atualizar cientista");
        System.out.println("4 - Excluir cientista");

        System.out.println("\nCONTRIBUICOES");
        System.out.println("5 - Cadastrar contribuicao");
        System.out.println("6 - Listar contribuicoes");
        System.out.println("7 - Atualizar contribuicao");
        System.out.println("8 - Excluir contribuicao");

        System.out.println("\nCONSULTAS");
        System.out.println("9 - Listar areas de atuacao");
        System.out.println("10 - Listar tipos de contribuicao");
        System.out.println("11 - Listar sugestoes de cientistas");

        System.out.println("\n0 - Sair");
        System.out.print("Digite uma opcao: ");
    }
    public static void cadastrarCientista()
            throws SQLException {

        System.out.println("\nCADASTRAR CIENTISTA");

        System.out.print("Nome: ");
        String nome = In.lerString();

        listarAreas();

        System.out.print("Codigo da area: ");
        int idArea = In.lerInt();

        System.out.print("Biografia: ");
        String biografia = In.lerString();

        cientistaController.cadastrar(
                idArea, nome, biografia);

        System.out.println("Cientista cadastrada.");
    }

    public static void listarCientistas()
            throws SQLException {

        System.out.println("CIENTISTAS CADASTRADAS");

        for (Cientista c : cientistaController.listar()) {
            System.out.println(c);
        }
    }

    public static void atualizarCientista()
            throws SQLException {

        System.out.println("ATUALIZAR CIENTISTA");

        listarCientistas();

        System.out.print("Codigo da cientista: ");
        int id = In.lerInt();

        System.out.print("Novo nome: ");
        String nome = In.lerString();

        listarAreas();

        System.out.print("Novo codigo da area: ");
        int idArea = In.lerInt();

        System.out.print("Nova biografia: ");
        String biografia = In.lerString();

        boolean resultado = cientistaController.atualizar(
                id, idArea, nome, biografia);

        if (resultado) {
            System.out.println("Cientista atualizada com sucesso");
        } else {
            System.out.println("Cientista nao encontrada");
        }
    }

    public static void excluirCientista()
            throws SQLException {

        System.out.println("\nEXCLUIR CIENTISTA");

        listarCientistas();

        System.out.print("Codigo da cientista: ");
        int id = In.lerInt();

        System.out.print("Confirma a exclusao? (S/N): ");
        String resposta = In.lerString();

        if (resposta.equalsIgnoreCase("S")) {

            if (cientistaController.excluir(id)) {

                System.out.println("Cientista excluida com sucesso!");

            } else {

                System.out.println("Cientista nao encontrada!");
            }

        } else {

            System.out.println("Exclusao cancelada!");
        }
    }

    public static void cadastrarContribuicao()
            throws SQLException {

        System.out.println("\nCADASTRAR CONTRIBUICAO");

        listarTipos();

        System.out.print("Codigo do tipo: ");
        int idTipo = In.lerInt();

        System.out.print("Comentario: ");
        String comentario = In.lerString();

        contribuicaoController.cadastrar(
                idTipo, comentario);

        System.out.println("Contribuicao cadastrada com sucesso");
    }

    public static void listarContribuicoes()
            throws SQLException {

        System.out.println("\nCONTRIBUICOES CADASTRADAS");

        for (Contribuicao c : contribuicaoController.listar()) {

            System.out.println(c);
        }
    }

    public static void atualizarContribuicao()
            throws SQLException {

        System.out.println("\nATUALIZAR CONTRIBUICAO");

        listarContribuicoes();

        System.out.print("Codigo da contribuicao: ");
        int id = In.lerInt();

        listarTipos();

        System.out.print("Novo codigo do tipo: ");
        int idTipo = In.lerInt();

        System.out.print("Novo comentario: ");
        String comentario = In.lerString();

        System.out.println("Status sugeridos:");
        System.out.println("Pendente");
        System.out.println("Aprovada");
        System.out.println("Rejeitada");

        System.out.print("Novo status: ");
        String status = In.lerString();

        boolean resultado = contribuicaoController.atualizar(
                id, idTipo, comentario, status);

        if (resultado) {

            System.out.println("Contribuicao atualizada com sucesso");

        } else {

            System.out.println("Contribuicao nao encontrada");
        }
    }

    public static void excluirContribuicao()
            throws SQLException {

        System.out.println("\nEXCLUIR CONTRIBUICAO");

        listarContribuicoes();

        System.out.print("Codigo da contribuicao: ");
        int id = In.lerInt();

        System.out.print("Confirma a exclusao? (S/N): ");
        String resposta = In.lerString();

        if (resposta.equalsIgnoreCase("S")) {

            if (contribuicaoController.excluir(id)) {

                System.out.println("Contribuicao excluida com sucesso");

            } else {

                System.out.println("Contribuicao nao encontrada");
            }

        } else {

            System.out.println("Exclusao cancelada");
        }
    }

    // CONSULTAS AUXILIARES

    public static void listarAreas()
            throws SQLException {

        System.out.println("\nAREAS DE ATUACAO");

        for (AreaAtuacao a : consultaDAO.listarAreas()) {

            System.out.println(a);
        }
    }

    public static void listarTipos()
            throws SQLException {

        System.out.println("\nTIPOS DE CONTRIBUICAO");

        for (TipoContribuicao t : consultaDAO.listarTipos()) {

            System.out.println(t);
        }
    }

    public static void listarSugestoes()
            throws SQLException {

        System.out.println("\nSUGESTOES DE CIENTISTAS");

        for (SugestaoCientista s : consultaDAO.listarSugestoes()) {

            System.out.println(s);
        }
    }
}