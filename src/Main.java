package src;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import src.modelo.entidade.Emprestimo;
import src.modelo.entidade.Item;
import src.modelo.entidade.Pessoa;
import src.modelo.excecao.DataInvalidaException;
import src.modelo.excecao.EmprestimoNaoEncontradoException;
import src.modelo.excecao.FormatoArquivoInvalidoException;
import src.modelo.excecao.ItemJaEmprestadoException;
import src.modelo.excecao.ItemNaoEmprestadoException;
import src.modelo.excecao.ItemNaoEncontradoException;
import src.modelo.excecao.PessoaNaoEncontradaException;
import src.persistencia.RepositorioAcervoArquivo;
import src.persistencia.RepositorioPessoasArquivo;
import src.servico.ServicoEmprestimo;
import src.servico.ServicoItem;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        RepositorioAcervoArquivo repositorioAcervoArquivo = new RepositorioAcervoArquivo("dados/acervo.csv");
        RepositorioPessoasArquivo repositorioPessoasArquivo = new RepositorioPessoasArquivo("dados/pessoas.csv");
        ServicoItem servicoItem = null;
        try {
            servicoItem = new ServicoItem(repositorioAcervoArquivo);
        } catch (FileNotFoundException fileNotFoundException) {
            exibirMensagem(fileNotFoundException.getMessage());
        } catch (IOException iOException) {
            exibirMensagem(iOException.getMessage());
        } catch (FormatoArquivoInvalidoException formatoArquivoInvalidoException){
            exibirMensagem(formatoArquivoInvalidoException.getMessage());
        } catch (Exception e) {
            exibirMensagem(e.getMessage());
        }
        ServicoEmprestimo servicoEmprestimo = new ServicoEmprestimo(servicoItem, repositorioPessoasArquivo);

        exibirMensagem("Exibindo itens carregados do .csv ...");
        exibirItens(servicoItem);

        List<Pessoa> pessoas = null;
        try {
            pessoas = repositorioPessoasArquivo.lerArquivo();
        } catch (FileNotFoundException fileNotFoundException) {
            exibirMensagem(fileNotFoundException.getMessage());
        } catch (IOException iOException) {
            exibirMensagem(iOException.getMessage());
        } catch (FormatoArquivoInvalidoException formatoArquivoInvalidoException){
            exibirMensagem(formatoArquivoInvalidoException.getMessage());
        } catch (Exception e) {
            exibirMensagem(e.getMessage());
        }

        /*
        exibirMensagem("Exibindo pessoas carregadas do .csv ... \n");
        exibirPessoas(pessoas);
         */

        int opcao = 0;
        while (opcao != 5){
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcao = -1;
            }
            switch (opcao){
                case 1:
                    exibirMensagem("Itens recarregados da memória...");
                    exibirItens(servicoItem);
                    break;
                case 2:
                    List<Emprestimo> emprestimos = servicoEmprestimo.getEmprestimos();
                    exibirMensagem("Empréstimos recarregados da memória...");
                    exibirEmprestimos(emprestimos);
                    break;
                case 3:
                    System.out.print("Digite o código do item: ");
                    String codigoEmprestimo = scanner.nextLine().trim();
                    System.out.print("Digite a matrícula da pessoa: ");
                    String matricula = scanner.nextLine().trim();
                    try {
                        servicoEmprestimo.registrarEmprestimo(codigoEmprestimo, matricula);
                        exibirMensagem("Empréstimo efetuado com sucesso!");
                    } catch (ItemNaoEncontradoException itemNaoEncontradoException) {
                        exibirMensagem(itemNaoEncontradoException.getMessage());
                    } catch (FileNotFoundException fileNotFoundException) {
                        exibirMensagem(fileNotFoundException.getMessage());
                    } catch (IOException iOException) {
                        exibirMensagem(iOException.getMessage());
                    } catch (ItemJaEmprestadoException itemJaEmprestadoException) {
                        exibirMensagem(itemJaEmprestadoException.getMessage());
                    } catch (PessoaNaoEncontradaException pessoaNaoEncontradaException) {
                        exibirMensagem(pessoaNaoEncontradaException.getMessage());
                    } catch (FormatoArquivoInvalidoException formatoArquivoInvalidoException){
                        exibirMensagem(formatoArquivoInvalidoException.getMessage());
                    } catch (Exception e) {
                        exibirMensagem(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Digite o código do item: ");
                    String codigoDevolucao = scanner.nextLine().trim();
                    try {
                        servicoEmprestimo.registrarDevolucao(codigoDevolucao);
                        exibirMensagem("Devolução efetuada com sucesso!");
                    } catch (EmprestimoNaoEncontradoException emprestimoNaoEncontradoException) {
                        exibirMensagem(emprestimoNaoEncontradoException.getMessage());
                    } catch (ItemNaoEmprestadoException itemNaoEmprestadoException) {
                        exibirMensagem(itemNaoEmprestadoException.getMessage());
                    } catch (DataInvalidaException dataInvalidaException) {
                        exibirMensagem(dataInvalidaException.getMessage());
                    } catch (Exception e) {
                        exibirMensagem(e.getMessage());
                    }
                    break;
                case 5:
                    exibirMensagem("Encerrando o sistema...");
                    break;
                default:
                    exibirMensagem("Opção inválida! Escolha uma opção entre 1 e 5.");
                    break;
            }
        }
        scanner.close();
    }



    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50) + " MENU " + "=".repeat(50));
        System.out.println("1 - Exibir itens");
        System.out.println("2 - Exibir empréstimos");
        System.out.println("3 - Efetuar empréstimo");
        System.out.println("4 - Efetuar devolução");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void exibirMensagem(String mensagem) {
        System.out.println("\n" + mensagem + "\n");
    }

    public static void exibirItens(ServicoItem servicoItem) {
        System.out.println("=".repeat(50) + " ITENS " + "=".repeat(50));
        List<Item> itens = servicoItem.listarItens();
        for (Item item : itens) {
            System.out.println(item);
        }
    }

    public static void exibirEmprestimos(List<Emprestimo> emprestimos) {
        System.out.println("=".repeat(47) + " EMPRÉSTIMOS " + "=".repeat(47));
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }

    /*
    public static void exibirPessoas(List<Pessoa> pessoas) {
        System.out.println("\n" + "=".repeat(49) + " PESSOAS " + "=".repeat(49));
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }
    }
    */
}
